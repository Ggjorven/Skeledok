import * as Cesium from "cesium";
import "cesium/Build/Cesium/Widgets/widgets.css";

import Drawing from "./drawing"
import Box from "./box"
import * as _Dashboard from "./dashboard"
import { setupChat } from "./chat"
import { BuildingLayer } from "./buildings"

window.onload = setup;

let _measure;
let viewer;
let buildingLayer;

const box = new Box()
const drawing = new Drawing()

function setup() {
    const west = 5.798212900532118;
    const south = 53.19304584690279;
    const east = 5.798212900532118;
    const north = 53.19304584690279;

    const rectangle = Cesium.Rectangle.fromDegrees(west, south, east, north);

    Cesium.Camera.DEFAULT_VIEW_FACTOR = 0.0005;
    Cesium.Camera.DEFAULT_VIEW_RECTANGLE = rectangle;

    const osm = new Cesium.OpenStreetMapImageryProvider({
        url: 'https://tile.openstreetmap.org/'
    });

    viewer = new Cesium.Viewer("cesium-container", {
        baseLayerPicker: false,
        imageryProvider: false,
        infoBox: false,
        selectionIndicator: false,
        shadows: true,
        shouldAnimate: true,
        animation: false,
        timeline: false
    });

    viewer.imageryLayers.removeAll();
    viewer.imageryLayers.addImageryProvider(osm);

    //Improves tile quality
    viewer.scene.globe.maximumScreenSpaceError = 1;

    // NOTE: Right mouse drag tilts/rotates the camera (like the middle mouse button), zoom is only on the scroll wheel
    const cameraController = viewer.scene.screenSpaceCameraController;
    cameraController.zoomEventTypes = [
        Cesium.CameraEventType.WHEEL,
        Cesium.CameraEventType.PINCH
    ];
    cameraController.tiltEventTypes = [
        Cesium.CameraEventType.MIDDLE_DRAG,
        Cesium.CameraEventType.RIGHT_DRAG,
        Cesium.CameraEventType.PINCH,
        { eventType: Cesium.CameraEventType.LEFT_DRAG, modifier: Cesium.KeyboardEventModifier.CTRL }
    ];

    _measure = box.createBox(0, 0, 3, 3, 30, 0, Cesium.Color.RED, viewer);

    let carX = 230;
    let carY = 78;

    const car = box.createBox(carX, carY, 5, 2, 1.5, 0, Cesium.Color.BLUE, viewer);

    function moveCar() {
        carX++;
        carY += 0.35;
        box.moveEntity(car, carX, carY);
        setTimeout(() => {
            moveCar();
        }, 150);
    }

    moveCar();

    createPolygonFromXYs([
        [250, 72], //linksonder-onder
        [230, 85], //linksonder-boven
        [510, 185], //midden-links-boven
        [520, 175] //midden-links-onder
    ], Cesium.Color.WHITE);

    const _redPolygon = viewer.entities.add({
        name: "Spoordok",
        polygon: {
            hierarchy: Cesium.Cartesian3.fromDegreesArray([
                5.787759928698073, 53.197831145908,
                5.789123554275904, 53.19763995957844,
                5.788934967759822, 53.19602353198474,
                5.776937964005922, 53.194528716741345,
                5.774587885853288, 53.196901277127026,
                5.774703939093954, 53.1976225789762,
                5.786410809746187, 53.19704032421097,
            ]),
            material: Cesium.Color.LIGHTGRAY,
        },
    });

    createModel("resources/models/Cesium_Man.glb", box.latlonFromXY(220, 70), 0);

    buildingLayer = new BuildingLayer(viewer);
    buildingLayer.refresh().catch(error => {
        console.error("Loading buildings failed:", error);
        document.getElementById("chat-status").textContent = "Gebouwen konden niet worden geladen.";
    });
    drawing.setupInputActions(viewer, () => buildingLayer.refresh());
}

let _polygon = 1;

function createPolygonFromXYs(xyArray, color) {
    let degreeArray = [];
    xyArray.forEach(element => {
        const coords = box.latlonFromXY(element[0], element[1]);
        degreeArray.push(coords.lat);
        degreeArray.push(coords.lon);
    });

    const _redPolygon = viewer.entities.add({
        name: "Polygon_" + _polygon++,
        polygon: {
            hierarchy: Cesium.Cartesian3.fromDegreesArray(degreeArray),
            material: color,
        },
    });
}

//Werkt alleen met glTF modellen!
//Als je OBJ-modellen wilt laden, moet je ze eerst naar glTF converten. Dit kan met Blender,
//maar ook via de volgende tool van Cesium: https://github.com/CesiumGS/obj2gltf
//!Let op bij gebruik van Blender! 3D-modellen die als .blend bestand worden opgeslagen kunnen
//embedded Python-code bevatten. Pas op dat dit niet tijdens het openen automatisch uitgevoerd
//wordt, want dit is een bekende attack vector voor exploits, etc.
function createModel(url, position, height) {

    const full_position = Cesium.Cartesian3.fromDegrees(
        position.lat,
        position.lon,
        height
    );

    const heading = Cesium.Math.toRadians(135);
    const pitch = 0;
    const roll = 0;
    const hpr = new Cesium.HeadingPitchRoll(heading, pitch, roll);
    const orientation = Cesium.Transforms.headingPitchRollQuaternion(
        full_position,
        hpr,
    );

    const entity = viewer.entities.add({
        name: url,
        position: full_position,
        orientation: orientation,
        model: {
            uri: url,
            minimumPixelSize: 128,
            maximumScale: 1,
        },
    });
    viewer.zoomTo(entity);
}

/*
// Function to convert Cartesian coordinates to latitude and longitude
function cartesianToLatLon(cartesianPosition) {
    const cartographic = Cesium.Cartographic.fromCartesian(cartesianPosition);
    // Convert radians to degrees
    const lon = cartographic.longitude;
    const lat = cartographic.latitude;

    return { lat, lon };
}

// Define grid size
const gridSize = 1.1; // Adjust this to your desired grid size

// Function to snap coordinates to the grid
function snapToGrid(position) {
    const snappedX = Math.round(position.x / gridSize) * gridSize;
    const snappedZ = Math.round(position.z / gridSize) * gridSize;

    return new Cesium.Cartesian3(snappedX, position.y, snappedZ);
}

function handleMouseClick(event) {
    const mousePosition = new Cesium.Cartesian2(event.clientX, event.clientY);
    //const ray = viewer.camera.getPickRay(mousePosition);
    const hitPosition = viewer.scene.pickPosition(mousePosition);

    // Check if the ray intersects the globe
    if (hitPosition) {
        var snappedPosition = snapToGrid(hitPosition);

        Box.createBoxXYZ(snappedPosition, 1, 1, 1, 0, Cesium.Color.RED);
    }
}
*/

const chatWindow = document.getElementById("chat-window");
const chatToggle = document.getElementById("open-chat-btn");

// NOTE: Opens or closes the chat and swaps the icon on the round button
function setChatOpen(open) {
    if (open) {
        chatWindow.style.display = "flex";
        chatToggle.classList.add("chat-toggle-open");
        chatToggle.setAttribute("aria-label", "Chat sluiten");
    } else {
        chatWindow.style.display = "none";
        chatToggle.classList.remove("chat-toggle-open");
        chatToggle.setAttribute("aria-label", "Chat openen");
    }
}

window.toggleChat = function toggleChat() {
    const isOpen = chatWindow.style.display !== "none";
    setChatOpen(!isOpen);
}

window.minimizeChat = function minimizeChat() {
    setChatOpen(false);
}

setupChat({
    form: document.querySelector("#chat-footer form"),
    input: document.getElementById("chat-input-textarea"),
    sendButton: document.getElementById("chat-send"),
    messages: document.getElementById("chat-messages"),
    status: document.getElementById("chat-status")
}, undefined, () => buildingLayer.refresh());
