import * as Cesium from "cesium";
import "cesium/Build/Cesium/Widgets/widgets.css";
import { BACKEND_URL } from "./api";



export default class Drawing {
    constructor() {
        this.drawingMode = "polygon"
    }

    drawShape(positionData, viewer) {
        let shape;
        if (this.drawingMode === "line") {
            shape = viewer.entities.add({
                polyline: {
                    positions: positionData,
                    clampToGround: true,
                    width: 3,
                },
            });
        } else if (this.drawingMode === "polygon") {
            shape = viewer.entities.add({
                polygon: {
                    hierarchy: positionData,
                    material: new Cesium.ColorMaterialProperty(
                        Cesium.Color.RED.withAlpha(0.7),
                    ),
                },
            });
        }
        return shape;
    }

    setupInputActions(viewer, refreshBuildings) {
        viewer.cesiumWidget.screenSpaceEventHandler.removeInputAction(
            Cesium.ScreenSpaceEventType.LEFT_DOUBLE_CLICK,
        );

        //Deze variabelen worden binnen deze functie gedeclareerd. Dit is vreemd, want je zou zeggen dat
        //wanneer de functie voorbij is, de variabelen uit het geheugen worden verwijderd. Dit is in dit
        //geval niet zo, omdat de variabelen worden gebruikt in de inline functies hieronder. Daardoor
        //blijven ze bestaan. Op zich is dit handig, omdat de variabelen nu niet vanuit de globale
        //scope bereikbaar zijn. Wel moet je letten op leesbaarheid. Soms is het handiger om de variabelen
        //wel globaal te zetten.
        let activeShapePoints = [];
        let pointEntities = [];
        let activeShape;
        let floatingPoint;

        const handler = new Cesium.ScreenSpaceEventHandler(viewer.canvas);

        handler.setInputAction((event) => {
            // We use `viewer.scene.globe.pick here instead of `viewer.camera.pickEllipsoid` so that
            // we get the correct point when mousing over terrain.
            const ray = viewer.camera.getPickRay(event.position);
            const earthPosition = viewer.scene.globe.pick(ray, viewer.scene);
            // `earthPosition` will be undefined if our mouse is not over the globe.
            if (Cesium.defined(earthPosition)) {
                if (activeShapePoints.length === 0) {
                    floatingPoint = this.createPoint(earthPosition, viewer);
                    activeShapePoints.push(earthPosition);
                    const dynamicPositions = new Cesium.CallbackProperty(() => {
                        if (this.drawingMode === "polygon") {
                            return new Cesium.PolygonHierarchy(activeShapePoints);
                        }
                        return activeShapePoints;
                    }, false);
                    activeShape = this.drawShape(dynamicPositions, viewer);
                }
                activeShapePoints.push(earthPosition);
                const point = this.createPoint(earthPosition, viewer);
                pointEntities.push(point);
            }
        }, Cesium.ScreenSpaceEventType.LEFT_CLICK);

        // Set an action for when the left mouse button is clicked while holding the CTRL key
        handler.setInputAction((event) => {
            const pickedObject = viewer.scene.pick(event.position); // For hover effect
            if (Cesium.defined(pickedObject)) {
                const entity = viewer.entities.getById(pickedObject.id.id);
                // entity.polygon.material.color = Cesium.Color.YELLOW;
                this.create3DObject(entity, 20);
                console.log(entity);
                // Optionally, highlight the polygon or show any other UI feedback
            }
        }, Cesium.ScreenSpaceEventType.LEFT_CLICK, Cesium.KeyboardEventModifier.CTRL);

        handler.setInputAction(function (event) {
            if (Cesium.defined(floatingPoint)) {
                const ray = viewer.camera.getPickRay(event.endPosition);
                const newPosition = viewer.scene.globe.pick(ray, viewer.scene);
                if (Cesium.defined(newPosition)) {
                    floatingPoint.position.setValue(newPosition);
                    activeShapePoints.pop();
                    activeShapePoints.push(newPosition);
                }
            }
        }, Cesium.ScreenSpaceEventType.MOUSE_MOVE);

        // Redraw the shape so it's not dynamic and remove the dynamic shape.
        const terminateShape = () => {
            if (activeShapePoints.length - 1 < 3) {
                resetDrawing();
                return;
            }
            activeShapePoints.pop();
            // Converts every point of the finished shape from Cartesian coordinates to longitude/latitude (degrees)
            const buildingPoints = [];
            for (let i = 0; i < activeShapePoints.length; i++) {
                const carto = Cesium.Cartographic.fromCartesian(activeShapePoints[i]);
                const longitude = Cesium.Math.toDegrees(carto.longitude);
                const latitude = Cesium.Math.toDegrees(carto.latitude);
                buildingPoints.push({ sequenceNumber: i, longitude, latitude });
            }
            let answerHeight = prompt("Vul de gewenste hoogte in meter in");
            let height = parseHeight(answerHeight);

            while (answerHeight !== null  &&  (Number.isNaN(height) || height < 0)) {
                answerHeight = prompt("Ongeldige invoer.\nVul een getal van 0 of hoger in:");
                height = parseHeight(answerHeight);
            }

            if (answerHeight !== null) {
                const shape = this.drawShape(activeShapePoints, viewer);
                shape.polygon.extrudedHeight = height;
                // TODO: let the user choose a name
                // TODO: let the user choose the block type
                const building = {
                    name: "Gebouw 1",
                    blockTypeCode: "A",
                    height: height,
                    vertices: buildingPoints
                };
                this.saveBuilding(building).then(async saved => {
                    if (saved) {
                        await refreshBuildings();
                        viewer.entities.remove(shape);
                    } else {
                        viewer.entities.remove(shape);
                        alert("Het gebouw kon niet worden opgeslagen. Controleer of het volledig binnen Spoordok ligt.");
                    }
                }).catch(error => console.error("Refreshing buildings failed:", error));
            }
            resetDrawing();
        };

        handler.setInputAction(function (_event) {
            terminateShape();
        }, Cesium.ScreenSpaceEventType.RIGHT_CLICK);

        function resetDrawing(){
            viewer.entities.remove(floatingPoint);
            viewer.entities.remove(activeShape);
            floatingPoint = undefined;
            activeShape = undefined;
            activeShapePoints = [];
            for (let i = 0; i < pointEntities.length; i++) {
                viewer.entities.remove(pointEntities[i]);
            }
            pointEntities = [];
        }

        function parseHeight(text) {
            if (text === null) {
                return NaN;
            }
            const fixed = text.replace(",", ".");
            return parseFloat(fixed);
        }
    }

    createPoint(worldPosition, viewer) {
        return viewer.entities.add({
            position: worldPosition,
            point: {
                color: Cesium.Color.BLUE,
                pixelSize: 5,
                heightReference: Cesium.HeightReference.CLAMP_TO_GROUND,
            },
        });
    }

    create3DObject(basePolygon, height) {
        if (basePolygon.polygon.extrudedHeight === undefined) {
            basePolygon.polygon.extrudedHeight = height;
        }

        //Deze extrudedHeight komt heel goed van pas
        basePolygon.polygon.extrudedHeight *= 1.5;
    }

    async saveBuilding(building) {
        try {
            const response = await fetch(`${BACKEND_URL}/api/entity/building`, {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(building),
            });

            if (!response.ok) {
                console.error("Saving building failed with status", response.status);
                return;
            }

            const id = await response.json();
            console.log("Building saved with id", id);
            return true;
        } catch (error) {
            console.error("Backend not reachable:", error);
        }
    }
}
