AWS Bedrock

What this node is for

AWS Bedrock. Official Amazon Bedrock Runtime REST (Converse + InvokeModel) and ListFoundationModels on the v2 agent model contract (INPUT llm_input to OUTPUT llm_output). Image/document parts use type file (platform ref-id).

How it works

Connect this node where an agent expects a model, or send the conversation on the input yourself. The provider address and the key stay in the settings. The node returns one reply. Requests are signed with AWS Signature Version 4 using access_key and secret_access_key. Docs: https://docs.aws.amazon.com/bedrock/latest/APIReference/API_runtime_Converse.html. Terms: https://aws.amazon.com/agreement/. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

converse
Converse. Method POST. Path bedrock-runtime.{region}.amazonaws.com/model/{model_id}/converse. The call requires messages. Body fields: messages, system, inferenceConfig, additionalModelRequestFields, toolConfig, and guardrailConfig.

invoke_model
Invoke model. Method POST. Path bedrock-runtime.{region}.amazonaws.com/model/{model_id}/invoke. Body fields: body, prompt, messages, input, max_tokens, and temperature.

list_foundation_models
List foundation models. Method GET. Path bedrock.{region}.amazonaws.com/foundation-models. Query fields: byProvider, byOutputModality, and byInferenceType.

Input port: llm_input

This port is required. Send one object. You can connect this port to an agent model port. v2 LLM request so this node can sit on the AI Agent model port. Shape: {messages, system?, inferenceConfig?, toolConfig?, file?}. Image/document use type file (platform ref-id). Do not put AWS keys here.

messages
Converse messages [{role, content}] for converse.
Optional.
Allowed values: an object. Default is an empty object.

system
Converse system prompts [{text}].
Optional.
Allowed values: a list. Default is an empty list.

inferenceConfig
Converse inferenceConfig (maxTokens, temperature, topP, stopSequences).
Optional.
Allowed values: an object. Default is an empty object.

file
Platform file ref-id for Converse image/document content blocks. Never inline bytes.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

inputFiles
User-uploaded files and voice clips for the model
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

inputFiles kind
Part of inputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video. Leave it empty when you do not need it.

inputFiles mime_type
Part of inputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: any text. Leave it empty when you do not need it.

inputFiles source
Part of inputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url. Default is base64.

inputFiles data
Part of inputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: any text. Leave it empty when you do not need it.

inputFiles name
Part of inputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: any text. Leave it empty when you do not need it.

additionalModelRequestFields
Request-body parameter additionalModelRequestFields for operation: converse.
Optional.
Allowed values: an object. Default is an empty object.

toolConfig
Request-body parameter toolConfig for operation: converse.
Optional.
Allowed values: an object. Default is an empty object.

guardrailConfig
Request-body parameter guardrailConfig for operation: converse.
Optional.
Allowed values: an object. Default is an empty object.

body
Raw InvokeModel body JSON for invoke_model when not using prompt/messages. Escape hatch. Example: {"prompt":"Hello"}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

prompt
Text prompt for invoke_model (provider-specific body). Example: Summarize this.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

input
Request-body parameter input for operation: invoke_model.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

max_tokens
Request-body parameter max_tokens for operation: invoke_model.
Optional.
Allowed values: a number. Default is 0.

temperature
Request-body parameter temperature for operation: invoke_model.
Optional.
Allowed values: a number. Default is 0.

byProvider
Query-string parameter byProvider for operation: list_foundation_models.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

byOutputModality
Query-string parameter byOutputModality for operation: list_foundation_models.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

byInferenceType
Query-string parameter byInferenceType for operation: list_foundation_models.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: llm_output

This port is required. You receive one object. v2 LLM response envelope. Success includes status/data from the engine. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

data
Parsed Bedrock JSON (Converse response, InvokeModel body, or foundation-model list).
Optional.
Allowed values: an object. Default is an empty object.

result
Canonical assistant payload {role,content,tool_calls?,output_files?,…}
Optional.
Allowed values: an object. Default is an empty object.

outputFiles
Files produced by the model, e.g. generated images/audio
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

outputFiles kind
Part of outputFiles. File kind: image, document, audio, or video.
Optional.
Allowed values: image, document, audio, or video. Leave it empty when you do not need it.

outputFiles mime_type
Part of outputFiles. RFC 1521 media type, e.g. application/pdf, image/png
Optional.
Allowed values: any text. Leave it empty when you do not need it.

outputFiles source
Part of outputFiles. How the payload is carried: base64 or url.
Optional.
Allowed values: base64 or url. Default is base64.

outputFiles data
Part of outputFiles. base64-encoded payload (when source=base64) or absolute URL (when source=url)
Optional.
Allowed values: any text. Leave it empty when you do not need it.

outputFiles name
Part of outputFiles. Original filename, surfaced as the upload name
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Settings

operation
Official Bedrock verb. Accepted values: converse, invoke_model, list_foundation_models. Default converse = POST /model/{model_id}/converse.
Required.
Allowed values: converse, invoke_model, or list_foundation_models. Default is converse.

Access key
AWS access key id used as the SigV4 credential. the engine signs with AWS4-HMAC-SHA256 (service bedrock). StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

Secret access key
AWS secret access key used to sign SigV4. the engine reads this via auth.secretKeyConfigKey. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

region
AWS region interpolated into the hostname (bedrock-runtime.{region}.amazonaws.com). Default us-east-1.
Required.
Allowed values: any text. Default is us-east-1.

Model ID
Bedrock model id or ARN for converse/invoke_model (path). Colons are URL-encoded by the engine. Current Claude-in-Bedrock converse ids: anthropic.claude-sonnet-5, anthropic.claude-opus-5, anthropic.claude-fable-5, anthropic.claude-haiku-4-5 (geo profiles us.anthropic.claude-sonnet-5 / global.anthropic.claude-sonnet-5). Previous: anthropic.claude-sonnet-4-6, anthropic.claude-sonnet-4-5-20250929-v1:0. Verify live list via list_foundation_models. Docs: https://docs.aws.amazon.com/bedrock/latest/userguide/model-card-anthropic-claude-sonnet-5.html.
Optional.
Allowed values: anthropic.claude-sonnet-5, anthropic.claude-opus-5, anthropic.claude-fable-5, anthropic.claude-haiku-4-5, us.anthropic.claude-sonnet-5, global.anthropic.claude-sonnet-5, anthropic.claude-sonnet-4-6, anthropic.claude-opus-4-8, or anthropic.claude-sonnet-4-5-20250929-v1:0. Leave it empty when you do not need it.

Timeout (seconds)
HTTP timeout. Default 300. Floor 1.
Optional.
Allowed values: a number. Default is 300.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error. On a model call, check result. A failed result has an error and does not include an assistant reply.
