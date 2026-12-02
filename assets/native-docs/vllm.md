VLLM

What this node is for
vLLM is the built-in node for a vLLM server. Category: AI and Machine Learning. Version
1.0.0. The label is vLLM. It has no BPMN type. The palette icon key is psychology.

How it works
The node runs as a sandbox script on the engine the workflow is deployed to. The catalog
document says vLLM speaks an OpenAI-compatible HTTP API on the server you run. Traffic
stays on the path that engine is allowed to open. The icon is the CC0 vLLM mark. This
node is the dedicated vLLM built-in. Local LLM is a different node: it can also talk to
a vLLM engine through the engine's OpenAI-compatible helper, and it remains the node
that sits on an AI Agent model port. The node library does not publish a field list for
this built-in.

Input port
The catalog does not name the input fields. Send the chat request the server expects. Do
not put an API key on the input.

Output port
The catalog does not name the output fields. You receive the server's reply.

Settings
The catalog does not publish configuration parameters. If the server requires a token,
bind it as a secret. Do not put an API key into the graph as a literal.

When the call fails
Check the server address, that the engine may reach it, and that a required token is a
secret binding. Use vLLM when the step should call a vLLM server directly. Use Local LLM
when an AI Agent needs a model port and the engine's configured OpenAI-compatible
provider should serve it.
