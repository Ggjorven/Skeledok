import * as Cesium from "cesium";
import "cesium/Build/Cesium/Widgets/widgets.css";


export default class Box {
    constructor() {
        this.boxID = 1;

        // x = verplaatsing in meters noord (+) / zuid (-)
        // y = verplaatsing in meters oost (+) / west (-)
        // top_right_lat = referentie-latitude (graden)
        // top_left_lon = referentie-longitude (graden)
        this.top_right_lat = 5.77465380114684;
        this.top_left_lon = 53.194528716741345;
    }

    latlonFromXY(xMeters, yMeters) {
        // gemiddelde meters per graad latitude ~111320
        const metersPerDegLat = 111320.0;

        // bereken nieuwe latitude (in graden)
        const newLat = this.top_right_lat + (xMeters / metersPerDegLat);

        // meters per graad longitude = ~111320 * cos(latitude_in_radians)
        const latRad = newLat * Math.PI / 180.0;
        const metersPerDegLon = 111320.0 * Math.cos(latRad);

        // voorkom deling door 0 vlak bij polen
        const newLon = this.top_left_lon + (yMeters / (metersPerDegLon || 1e-9));

        return { lat: newLat, lon: newLon };
    }

    createBox(x, y, width, depth, height, rotation, texture, viewer) {
        const coords = this.latlonFromXY(x, y);
        return this.createBoxLatLon(coords, width, depth, height, rotation, texture, viewer);
    }

    createBoxLatLon(coords, width, depth, height, rotation, texture, viewer) {
        return viewer.entities.add({
            name: "Box_" + this.boxID++,
            position: Cesium.Cartesian3.fromDegrees(coords.lat, coords.lon, height / 2.0),
            box: {
                dimensions: new Cesium.Cartesian3(width, depth, height),
                material: texture
            }
        });
    }

    /* createBoxXYZ(position, width, depth, height, rotation, texture) {
        return viewer.entities.add({
            name: "Box_" + _box++,
            position: position,
            box: {
                dimensions: new Cesium.Cartesian3(width, depth, height),
                material: texture,
                heightReference: Cesium.HeightReference.CLAMP_TO_GROUND //IMPORTANT
            }
        });
    } */

    moveEntity(entity, x, y) {
        const coords = this.latlonFromXY(x, y);
        entity.position = Cesium.Cartesian3.fromDegrees(coords.lat, coords.lon, entity.box.dimensions._value.z);
    }
}