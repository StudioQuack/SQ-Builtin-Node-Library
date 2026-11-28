# Git

## Overview

Git runs the git CLI inside the sandbox. Label: git CLI in sandbox. Category: Utilities & Core. Version 1.0.0. Job type: `custom-script-executor`. It has no BPMN type and no palette icon key.

The icon is the CC0 Git mark. The node is the sandbox CLI, not the GitHub or GitLab API nodes. Those nodes call the vendor REST APIs. This node runs git itself, and only inside the sandbox.

## Execution

The CLI runs in the sandbox on the engine the workflow is deployed to. It does not invoke git on the host filesystem. Credentials used by the CLI belong to the customer and stay in secret bindings.

## Usage notes

- Use Git when the step must clone, fetch, or commit with the git CLI.
- Use the GitHub or GitLab nodes when the step should call those products' HTTP APIs instead of a local repository.
- Do not point the sandbox at a host path outside the sandbox workspace.
