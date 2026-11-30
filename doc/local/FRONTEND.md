# Build & Run instructions for the Frontend

The frontend is a Node.js/Vite application.

## Prerequisites

> [!IMPORTANT]
> Make sure that you also installed all the prerequisites listed in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

2. Navigate to the frontend directory:
    ```sh
    cd frontend
    ```

3. Install the node_modules:
    ```sh
    npm install
    ```

## Building

1. While developing run:
    ```sh
    npm run dev
    ```
    Then open the local URL printed by Vite (usually `http://localhost:5173`).  

(Optional) To create a production build run:
```sh
npm run build
npm run preview
```
