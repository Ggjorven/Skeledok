# Deploying the backend container

These are the instructions to follow while deploying the backend with docker.

## Prerequisites

1. Pull all the images:
    ```sh
    docker compose pull skeledok-rest-api skeledok-db skeledok-llm
    ```

2. Start the database and llm containers:
    ```sh
    docker compose up -d skeledok-db skeledok-llm
    ```

## Deploying

1. First build the backend image:
    ```sh
    docker compose  build skeledok-rest-api
    ```

2. Start the backend:
    ```sh
    docker compose up -d skeledok-rest-api
    ```

2. The backend is available at `http://localhost:8080`.

3. After changing the backend code, run the same commands again to rebuild the image and recreate the container.
