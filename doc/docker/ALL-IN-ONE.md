# Build & Run instructions for Docker

The frontend and backend can be built and run together using Docker Compose.

## Prerequisites

> [!IMPORTANT]
> Make sure that you installed [Docker](./../Docker-help.md) and cloned the repository as described in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

2. Install an LLM model using [these instructions](./../Model-help.md). The development and production containers share the downloaded models.

## Building

### Development

The development containers use prebuilt images and mount the source files from your local system.

1. Download the images:
    ```sh
    docker compose -f compose.dev.yaml pull
    ```

### Production

1. Build the frontend and backend images:
    ```sh
    docker compose -f compose.yaml build
    ```

## Testing

The tests run in the development containers for both development and production builds.

1. Run the frontend tests:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-web-server-dev -c "npm ci && npm test -- --run"
    ```

2. Run the backend tests:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew test --no-daemon"
    ```

## Running

### Development

1. Start the development containers:
    ```sh
    docker compose -f compose.dev.yaml up -d
    ```

2. Open `http://localhost:5173` for the frontend. The backend is available at `http://localhost:8080`.

3. (Optional) To view the logs run:
    ```sh
    docker compose -f compose.dev.yaml logs -f
    ```

4. When finished stop the containers:
    ```sh
    docker compose -f compose.dev.yaml down
    ```

### Production

1. Start the production containers:
    ```sh
    docker compose -f compose.yaml up -d --build
    ```

2. Open `http://localhost:5173` for the frontend. The backend is available at `http://localhost:8080`.

3. (Optional) To view the logs run:
    ```sh
    docker compose -f compose.yaml logs -f
    ```

4. When finished stop the containers:
    ```sh
    docker compose -f compose.yaml down
    ```

> [!IMPORTANT]
> Stop one environment before starting the other. Both environments use the same frontend and backend ports.
