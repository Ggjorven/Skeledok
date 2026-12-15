# Build & Run instructions for the Frontend with Docker

The frontend is a Node.js/Vite application that can be run using Docker Compose.

## Prerequisites

> [!IMPORTANT]
> Make sure that you installed [Docker](./../Docker-help.md) and cloned the repository as described in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

## Building

### Development

The development container uses a prebuilt image and mounts the frontend files from your local system.

1. Download the image:
    ```sh
    docker compose -f compose.dev.yaml pull skeledok-web-server-dev
    ```

### Production

1. Build the frontend image:
    ```sh
    docker compose -f compose.yaml build skeledok-web-server
    ```

## Testing

1. Run the frontend tests in a development container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-web-server-dev -c "npm ci && npm test -- --run"
    ```

2. After changing the frontend code or tests, run the same command again to retest.

## Running

### Development

1. Start the development container:
    ```sh
    docker compose -f compose.dev.yaml up -d skeledok-web-server-dev
    ```

2. Open `http://localhost:5173` for the frontend.

3. Changes to the mounted frontend files are picked up by Vite while developing. If you change the dependencies, restart the container to reinstall them:
    ```sh
    docker compose -f compose.dev.yaml restart skeledok-web-server-dev
    ```

4. When finished stop the container:
    ```sh
    docker compose -f compose.dev.yaml stop skeledok-web-server-dev
    ```

### Production

1. Build and start the production container:
    ```sh
    docker compose -f compose.yaml up -d --build skeledok-web-server
    ```

2. Open `http://localhost:5173` for the frontend.

3. After changing the frontend code, run the same command again to rebuild the image and recreate the container.

4. When finished stop the container:
    ```sh
    docker compose -f compose.yaml stop skeledok-web-server
    ```

> [!IMPORTANT]
> Stop the development container before starting the production container, or the other way around. Both use the same port.
