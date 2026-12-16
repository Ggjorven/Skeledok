# Build & Run instructions for the Frontend

The frontend is a Node.js/Vite application.

## Prerequisites

> [!IMPORTANT]
> Make sure that you also installed all the prerequisites listed in the [main README](./../../README.md).

1. Install Node.Js using [these instructions](./../Node-help.md).

2. Open a terminal in the root of the cloned **Skeledok** directory.

3. Navigate to the frontend directory:
    ```sh
    cd frontend
    ```

4. Install the node_modules:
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

## Testing

1. Run the frontend tests:
    ```sh
    npm run test
    ```
