# Developing the backend with docker

These are the instructions to follow while developing the backend with docker.

## Prerequisites

1. Pull all the images:
    ```sh
    docker compose -f compose.dev.yaml pull skeledok-rest-api-dev skeledok-db-dev skeledok-llm-dev
    ```

2. Start the database and llm containers:
    ```sh
    docker compose -f compose.dev.yaml up -d skeledok-db-dev skeledok-llm-dev
    ```

## Table of contents

- [Running](#Running) - Building and immediately running the application.
- [Testing](#Testing) - Run all the tests.
- [(Only) building](#Building) - Just build the application.

## Running

1. Start the backend container (which builds and runs the Spring Boot application):
    ```sh
    docker compose -f compose.dev.yaml up -d skeledok-rest-api-dev
    ```

2. The backend endpoints are available at `http://localhost:8080`.

3. After changing the backend code, restart the container to rebuild and run it again:
    ```sh
    docker compose -f compose.dev.yaml restart skeledok-rest-api-dev
    ```

## Testing

1. Run the tests by creating a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew test --no-daemon"
    ```

## Building

The development container uses a prebuilt image and mounts the backend files from your local system.

1. Run just the build in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-rest-api-dev -c "chmod +x gradlew && ./gradlew build --no-daemon"
    ```
