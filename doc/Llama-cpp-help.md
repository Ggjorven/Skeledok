# Model help

Before this project can be run an LLM model must be downloaded. The repository does not provide one. This instruction file helps with installing your own LLM model.

## Prerequisites

> [!IMPORTANT]
> Make sure that you also installed all the prerequisites listed in the [main README](./../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

## Downloading the model

To download the model we'll start our ollama container and download a model through there.

1. First stop the development LLM container first if it is running, because both containers use the same model directory:
    ```sh
    docker compose -f compose.dev.yaml stop skeledok-llm-dev
    ```

2. Start the container:
    ```sh
    docker compose -f compose.yaml up -d skeledok-llm
    ```

3. Now get into the shell of that container:
    ```sh
    docker exec -it skeledok-llm bash
    ```

4. Now pull a model, we use `gemma4:e4b-it-q4_K_M`:
    ```sh
    ollama pull gemma4:e4b-it-q4_K_M
    ```

5. You can now check if the model is installed by running:
    ```sh
    ollama list
    ```
    You should see your just installed model in that list.

6. Now exit the shell of the container:
    ```sh
    exit
    ```

7. Finally stop the container:
    ```sh
    docker compose stop skeledok-llm
    ```
