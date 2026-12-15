# Deploying the backend container

These are the instructions to follow while deploying the backend with docker.

> [!IMPORTANT]
> Stop the development backend and LLM containers before starting the production containers. The backends both use port `8080`, and the LLM containers share the model directory:
> ```sh
> docker compose -f compose.dev.yaml stop skeledok-rest-api-dev skeledok-llm-dev
> ```

## Prerequisites

1. Pull all the images:
    ```sh
    docker compose pull skeledok-db skeledok-llm
    ```

2. Start the database and llm containers:
    ```sh
    docker compose up -d skeledok-db skeledok-llm
    ```

## Deploying

1. First build the backend image:
    ```sh
    docker compose build skeledok-rest-api
    ```

2. Start the backend:
    ```sh
    docker compose up -d skeledok-rest-api
    ```

3. The backend is available at `http://localhost:8080`.

4. After changing the backend code, run the same commands again to rebuild the image and recreate the container.
