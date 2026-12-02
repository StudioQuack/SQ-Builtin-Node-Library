HAYSTACK

What this node is for

This node runs or queries a pipeline on deepset Haystack, and it can index documents. The calls go to api.cloud.deepset.ai with a bearer token. Auth is StudioQuack secret api_key as Authorization Bearer (required on SaaS).

How it works

The node calls https://api.cloud.deepset.ai. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

run_pipeline
Sends POST https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/pipelines/{pipeline}/search. You must send workspace and pipeline.

query
Sends POST https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/pipelines/{pipeline}/search. You must send workspace and pipeline.

index
Sends POST https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/files. You must send workspace.

hayhooks_run
Sends POST https://api.cloud.deepset.ai/{pipeline}/run. You must send pipeline.

hayhooks_index
Sends POST https://api.cloud.deepset.ai/{index_pipeline}/run. You must send index_pipeline.

Input port: input

This port is required. Send one object. Per-operation fields. run_pipeline/query: queries (string array) or query (string), optional filters/params. index: files (type file) or text+filename. Hayhooks: pipeline name + body. Do not put api_key here. Example: {"queries":["What is Haystack?"]}.

query
Search string. Prefer queries array for SaaS body. Hayhooks often expects {"query":"..."}.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

queries
SaaS search body queries: string[]. Example: ["capital of France"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

files
a stored file reference(s) for index / hayhooks_index. Never inline bytes. SaaS max 25_000_000 bytes each.
Optional. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

pipeline
Deployed pipeline name. Overrides config pipeline. Path {pipeline}.
Optional. Text. Required when you run run_pipeline, query, or hayhooks_run.
Allowed values: Text this field accepts. Leave it empty to omit it.

filters
The node sends it in the JSON body for run_pipeline or query. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

params
The node sends it in the JSON body for run_pipeline, query, hayhooks_run, or hayhooks_index. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

filename
The node sends it in the JSON body for index. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

text
The node sends it in the JSON body for index. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

metadata
Extra data stored with the record. The node sends it in the JSON body for index. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

body
The node sends it in the JSON body for hayhooks_run. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (answers/documents or file metadata).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. EXACT: run_pipeline or query or index or hayhooks_run or hayhooks_index. Default run_pipeline = SaaS POST /api/v1/workspaces/{workspace}/pipelines/{pipeline}/search. Hayhooks ops POST {hayhooks_url}/{name}/run on the self-hosted Hayhooks server.
Required. Choice. Default is run_pipeline.
Allowed values: run_pipeline, query, index, hayhooks_run, or hayhooks_index.

API Key
Stored as api_key. deepset Cloud API token. Sent as Authorization: Bearer. StudioQuack secret. Required for SaaS. Hayhooks: the node always sends this header, so bind any placeholder value when the server has no auth. Never logged.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Workspace
SaaS path {workspace_name}. Required for run_pipeline, query, index. Overridable from input.workspace.
Optional. Text. Required when you run run_pipeline, query, or index.
Allowed values: Text this field accepts. Leave it empty to omit it.

Pipeline
Deployed pipeline name (SaaS search or Hayhooks /{pipeline}/run). Overridable from input.pipeline.
Optional. Text. Required when you run run_pipeline, query, or hayhooks_run.
Allowed values: Text this field accepts. Leave it empty to omit it.

Index pipeline
Hayhooks indexing pipeline name for hayhooks_index (path {index_pipeline}).
Optional. Text. Required when you run hayhooks_index.
Allowed values: Text this field accepts. Leave it empty to omit it.

Hayhooks URL
Stored as hayhooks_url. Base URL of the self-hosted Hayhooks server used by hayhooks_run and hayhooks_index (scheme + host + port, no trailing slash). Hayhooks is not served from api.cloud.deepset.ai. Default http://localhost:1416 (the Hayhooks default port). Example: https://hayhooks.internal.example.com.
Optional. Text. Default is http://localhost:1416.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 120. Floor 1. Idle SaaS pipelines may cold-start.
Optional. Number. Default is 120.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
