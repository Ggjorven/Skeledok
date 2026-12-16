import * as Cesium from "cesium";
import { BACKEND_URL } from "./api";

export class BuildingLayer {
    constructor(viewer, baseUrl = BACKEND_URL, fetchRequest = (...args) => globalThis.fetch(...args)) {
        this.viewer = viewer;
        this.url = `${baseUrl.replace(/\/$/, "")}/api/entity/building/read-buildings`;
        this.fetchRequest = fetchRequest;
        this.entities = [];
        this.requestNumber = 0;
    }

    async refresh() {
        const requestNumber = ++this.requestNumber;
        const response = await this.fetchRequest(this.url);
        if (!response.ok) throw new Error(`HTTP ${response.status}`);
        const buildings = await response.json();
        if (!Array.isArray(buildings)) throw new Error("Invalid buildings response");

        const definitions = buildings.map(building => this.createEntity(building));
        if (requestNumber !== this.requestNumber) return;

        const previousEntities = this.entities;
        const newEntities = [];
        try {
            for (const definition of definitions) {
                newEntities.push(this.viewer.entities.add(definition));
            }
        } catch (error) {
            for (const entity of newEntities) this.viewer.entities.remove(entity);
            throw error;
        }
        for (const entity of previousEntities) this.viewer.entities.remove(entity);
        this.entities = newEntities;
    }

    createEntity(building) {
        const { position, dimension } = building;
        if (!position || !dimension || !Number.isFinite(position.x) || !Number.isFinite(position.y) ||
            !Number.isFinite(position.z) || !Number.isFinite(dimension.height) || dimension.height < 0) {
            throw new Error(`Invalid building data for ${building.id}`);
        }

        const entity = { name: building.name };
        if (building.modelPath) {
            entity.position = Cesium.Cartesian3.fromDegrees(position.x, position.y, position.z);
            entity.model = { uri: building.modelPath };
        } else if (building.vertices && building.vertices.length >= 3) {
            const vertices = [...building.vertices].sort((a, b) => a.sequenceNumber - b.sequenceNumber);
            if (vertices.some(vertex => !Number.isFinite(vertex.longitude) || !Number.isFinite(vertex.latitude))) {
                throw new Error(`Invalid building vertices for ${building.id}`);
            }
            entity.polygon = {
                hierarchy: Cesium.Cartesian3.fromDegreesArray(vertices.flatMap(vertex => [vertex.longitude, vertex.latitude])),
                height: position.z,
                extrudedHeight: position.z + dimension.height,
                material: building.texturePath || Cesium.Color.RED.withAlpha(0.7)
            };
        } else {
            if (!Number.isFinite(dimension.width) || !Number.isFinite(dimension.depth) ||
                dimension.width <= 0 || dimension.depth <= 0 || dimension.height <= 0) {
                throw new Error(`Invalid building dimensions for ${building.id}`);
            }
            entity.position = Cesium.Cartesian3.fromDegrees(position.x, position.y, position.z + dimension.height / 2);
            entity.box = {
                dimensions: new Cesium.Cartesian3(dimension.width, dimension.depth, dimension.height),
                material: building.texturePath || Cesium.Color.RED.withAlpha(0.7)
            };
        }
        return entity;
    }
}
