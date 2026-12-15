# Deploying the backend container

These are the instructions to follow while deploying the frontend with docker.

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
