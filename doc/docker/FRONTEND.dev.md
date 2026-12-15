# Developing the frontend with docker

These are the instructions to follow while developing the frontend with docker.

## Prerequisites

1. Pull all the images:
    ```sh
    docker compose -f compose.dev.yaml pull skeledok-web-server-dev
    ```

## Table of contents

- [Running](#Running) - Building and immediately running the frontend.
- [Testing](#Testing) - Run all the tests.

## Running

1. Start the development container:
    ```sh
    docker compose -f compose.dev.yaml up -d skeledok-web-server-dev
    ```

2. Open `http://localhost:5173` for the frontend.

3. Changes to the mounted frontend files are picked up by Vite while developing. If you change the dependencies, restart the container to reinstall them:
    ```sh
    docker compose -f compose.dev.yaml restart skeledok-web-server-dev
    ```

## Testing

1. Run the frontend tests in a temporary container:
    ```sh
    docker compose -f compose.dev.yaml run --rm --no-deps --entrypoint sh skeledok-web-server-dev -c "npm ci && npm test -- --run"
    ```
