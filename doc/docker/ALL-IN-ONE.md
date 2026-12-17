# Build & Run instructions with Docker

Skeledok consists of a frontend and a backend coupled with a database and a local LLM. These can be run together using Docker Compose.

## Prerequisites

> [!IMPORTANT]
> Make sure that you installed [Docker](./../Docker-help.md) and cloned the repository as described in the [main README](./../../README.md).

1. Open a terminal in the root of the cloned **Skeledok** directory.

2. Install llama.cpp and a model using [these instructions](./../Llama-cpp-help.md)

## Choose your instructions

- [While developing](./ALL-IN-ONE.dev.md) - build, test and run the application during development.
- [Deploying (production)](./ALL-IN-ONE.prod.md) - build and run the application for deployment.
