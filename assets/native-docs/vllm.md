# vLLM

## Overview

vLLM is the built-in node for a vLLM server. Category: AI & Machine Learning. Version 1.0.0. Label: vLLM. Job type: `custom-script-executor`. Palette icon key: `psychology`. It has no BPMN type.

The icon is the CC0 vLLM mark. This node is the dedicated vLLM built-in. Local LLM is a different node: it can also talk to a vLLM engine through the daemon's OpenAI-compatible helper, and it remains the node that sits on an AI Agent model port.

## Execution

The node runs as a sandbox script on the engine the workflow is deployed to. vLLM speaks an OpenAI-compatible HTTP API on the server the customer runs. Traffic stays on the path that engine is allowed to open.

## Usage notes

- Use vLLM when the step should call a vLLM server directly.
- Use Local LLM when an AI Agent needs a model port and the engine's configured OpenAI-compatible provider (which may itself be vLLM) should serve it.
- Do not put an API key into the graph as a literal. If the server requires a token, bind it as a secret.
