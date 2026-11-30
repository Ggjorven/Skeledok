# Build & Run instructions for Backend with Docker

The server is a Spring Boot application coupled with a database and a local LLM. These can be run using Docker Compose.

## Prerequisites

> [!IMPORTANT]
> Make sure that you installed [Docker](./../Docker-help.md) and cloned the repository as described in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

2. Install an LLM model using [these instructions](./../Model-help.md). The development and production containers share the downloaded models.

## Building

### Development

The development container uses a prebuilt image and mounts the backend files from your local system.

1. Download the images:
    ```sh
    docker compose -f compose.dev.yaml pull skeledok-rest-api-dev skeledok-db-dev skeledok-llm-dev
    ```

2. Build the backend in a development container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew build --no-daemon"
    ```

3. After changing the backend code, run the build command again to rebuild.

### Production

1. Build the backend image:
    ```sh
    docker compose -f compose.yaml build skeledok-rest-api
    ```

## Testing

1. Run the backend tests in a development container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew test --no-daemon"
    ```

2. After changing the backend code or tests, run the same command again to retest.

## Running

### Development

1. Start the backend, database and LLM containers:
    ```sh
    docker compose -f compose.dev.yaml up -d skeledok-rest-api-dev skeledok-llm-dev
    ```

2. The backend is available at `http://localhost:8080`.

3. After changing the backend code, restart the container to rebuild and run it again:
    ```sh
    docker compose -f compose.dev.yaml restart skeledok-rest-api-dev
    ```

4. When finished stop the containers:
    ```sh
    docker compose -f compose.dev.yaml stop skeledok-rest-api-dev skeledok-db-dev skeledok-llm-dev
    ```

### Production

1. Build and start the backend, database and LLM containers:
    ```sh
    docker compose -f compose.yaml up -d --build skeledok-rest-api skeledok-llm
    ```

2. The backend is available at `http://localhost:8080`.

3. After changing the backend code, run the same command again to rebuild the image and recreate the container.

4. When finished stop the containers:
    ```sh
    docker compose -f compose.yaml stop skeledok-rest-api skeledok-db skeledok-llm
    ```

> [!IMPORTANT]
> Stop the development containers before starting the production containers, or the other way around. Both backend containers use the same port.
