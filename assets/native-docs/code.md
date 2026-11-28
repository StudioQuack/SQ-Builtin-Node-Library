# Code

## Overview

Code runs JavaScript or Python in the sandbox. Label: Sandbox JavaScript / Python. Category: Utilities & Core. Version 1.0.0. Job type: `custom-script-executor`. It has no BPMN type and no palette icon key.

This is the built-in code step. It is not a hosted third-party runtime and it does not execute on the host outside the sandbox.

## Execution

The node is dispatched as a sandbox script on the engine the workflow is deployed to. The script sees the mapped inputs for that step and writes its outputs back through the executor. It does not receive a copy of host credentials.

## Usage notes

- Use Code for a transform or a calculation that the expression language on a gateway cannot express.
- Keep secrets in secret bindings referenced by the script's parameters. Do not inline them in the script text.
- A branch belongs on an exclusive, inclusive, or event-based gateway. Code should return a value; the gateway decides the path.
