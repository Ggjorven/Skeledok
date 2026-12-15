# Deploying the frontend container

These are the instructions to follow while deploying the frontend with docker.

> [!IMPORTANT]
> Stop the development container before starting the production container. Both use port `5173`:
> ```sh
> docker compose -f compose.dev.yaml stop skeledok-web-server-dev
> ```

## Deploying

1. First build the frontend image:
    ```sh
    docker compose build skeledok-web-server
    ```

2. Start the frontend:
    ```sh
    docker compose up -d skeledok-web-server
    ```

3. The frontend is available at `http://localhost:5173`.
