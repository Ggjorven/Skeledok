# Build & Run instructions for Backend with Docker

The server is a Spring Boot application coupled with a database and a local LLM. These can be run using Docker Compose.

## Prerequisites

> [!IMPORTANT]
> Make sure that you installed [Docker](./../Docker-help.md) and cloned the repository as described in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

2. Install llama.cpp and a model using [these instructions](./../Llama-cpp-help.md).

## Choose your instructions

- [While developing](./BACKEND.dev.md) - build, test and run the backend during development.
- [Deploying (production)](./BACKEND.prod.md) - build and run the backend for deployment.
