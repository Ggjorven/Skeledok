# Developing the application with docker

These are the instructions to follow while developing the frontend and backend together with docker.

## Prerequisites

1. Pull all the images:
    ```sh
    docker compose -f compose.dev.yaml pull
    ```

## Table of contents

- [Running](#running) - Building and immediately running the application.
- [Testing](#testing) - Run the frontend and backend tests.
- [(Only) building](#building) - Just build the application.

## Running

1. Start the frontend, backend, database and LLM containers:
    ```sh
    docker compose -f compose.dev.yaml up -d
    ```

2. Open `http://localhost:5173` for the frontend. The backend endpoints are available at `http://localhost:8080`.

3. Frontend changes are picked up by Vite while developing. After changing frontend dependencies or backend code, restart the corresponding container:
    ```sh
    docker compose -f compose.dev.yaml restart skeledok-web-server-dev
    docker compose -f compose.dev.yaml restart skeledok-rest-api-dev
    ```

## Testing

1. Run the frontend tests in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-web-server-dev -c "npm ci && npm test -- --run"
    ```

2. Run the backend tests in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew test --no-daemon"
    ```

## Building

1. Build the frontend in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-web-server-dev -c "npm ci && npm run build"
    ```

2. Build the backend in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew build --no-daemon"
    ```
