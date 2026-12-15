# Deploying the application with docker

These are the instructions to follow while deploying the frontend and backend together with docker.

> [!IMPORTANT]
> Stop the development containers before starting the production containers. The frontend and backend use the same ports in both environments, and the LLM containers share the model directory:
> ```sh
> docker compose -f compose.dev.yaml stop
> ```

## Prerequisites

1. Pull the database and LLM images:
    ```sh
    docker compose pull skeledok-db skeledok-llm
    ```

## Deploying

1. Build the frontend and backend images:
    ```sh
    docker compose build
    ```

2. Start the frontend, backend, database and LLM containers:
    ```sh
    docker compose up -d
    ```

3. Open `http://localhost:5173` for the frontend. The backend endpoints are available at `http://localhost:8080`.

4. After changing the code, run the commands again to rebuild the images and recreate the containers.
