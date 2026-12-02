HAYSTACK

What this node is for
Official deepset Haystack Enterprise Platform REST v1 (search + file upload) and
Hayhooks POST /{pipeline}/run. Default host https://api.cloud.deepset.ai.

How it works
this node. Auth is StudioQuack secret api_key as Authorization Bearer (required on
SaaS). Files use type file. Docs: https://docs.cloud.deepset.ai/docs/getting-started ·
https://docs.haystack.deepset.ai/docs/hayhooks. Terms:
https://www.deepset.ai/terms-and-conditions. Never log api_key. Queries and files leave
the host on SaaS. The usual host is https://api.cloud.deepset.ai. The api_key setting is
sent in the Authorization header as a bearer token. If timeout_seconds is empty, the
call waits 120 seconds. Each operation does one call. Haystack Enterprise Platform is
the hosted product. Hayhooks is the separate server that exposes a pipeline at a run
path, and its usual listen address is http://localhost:1416. This node calls the
operations listed below.

run_pipeline
Sends POST
https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/pipelines/{pipeline}/search.
This call needs workspace, pipeline.

query
Sends POST
https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/pipelines/{pipeline}/search.
This call needs workspace, pipeline.

index
Sends POST https://api.cloud.deepset.ai/api/v1/workspaces/{workspace}/files. This call
needs workspace.

hayhooks_run
Sends POST https://api.cloud.deepset.ai/{pipeline}/run. This call needs pipeline.

hayhooks_index
Sends POST https://api.cloud.deepset.ai/{index_pipeline}/run. This call needs
index_pipeline.

Input port: input
This port is required. Per-operation fields. run_pipeline/query: queries (string array)
or query (string), optional filters/params. index: files (type file) or text+filename.
Hayhooks: pipeline name + body. Do not put api_key here. Example: {"queries":["What is
Haystack?"]}.

query
Search string. Prefer queries array for SaaS body. Hayhooks often expects
{"query":"..."}.
This field is optional.
Allowed values: any text.

queries
SaaS search body queries: string[]. Example: ["capital of France"].
This field is optional. The default is an empty list.
Allowed values: a list.

files
Platform file ref-id(s) for index / hayhooks_index. Never inline bytes. SaaS max
25_000_000 bytes each.
This field is optional.
Allowed values: a file.

pipeline
Deployed pipeline name. Overrides config pipeline. Path {pipeline}.
This field is optional.
Allowed values: any text.

filters
Request-body parameter filters for operations: run_pipeline, query.
This field is optional.
Allowed values: an object.

params
Request-body parameter params for operations: run_pipeline, query, hayhooks_run,
hayhooks_index.
This field is optional.
Allowed values: an object.

filename
Request-body parameter filename for operation: index.
This field is optional.
Allowed values: any text.

text
Request-body parameter text for operation: index.
This field is optional.
Allowed values: any text.

metadata
Request-body parameter metadata for operation: index.
This field is optional.
Allowed values: an object.

body
Request-body parameter body for operation: hayhooks_run.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (provider JSON). Errors
raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (answers/documents or file metadata).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: run_pipeline, query, index, hayhooks_run, hayhooks_index. Default run_pipeline =
SaaS POST /api/v1/workspaces/{workspace}/pipelines/{pipeline}/search. Hayhooks ops POST
{hayhooks_url}/{name}/run on the self-hosted Hayhooks server.
This setting is required. The default is run_pipeline.
Allowed values: run_pipeline, query, index, hayhooks_run, or hayhooks_index.

API Key
Stored name: api_key. deepset Cloud API token. Sent as Authorization: Bearer.
StudioQuack secret. Required for SaaS. Hayhooks: the node always sends this header, so
bind any placeholder value when the server has no auth. Never logged.
This setting is required.
Allowed values: a secret value.

Workspace
SaaS path {workspace_name}. Required for run_pipeline, query, index. Overridable from
input.workspace.
This setting is optional.
Allowed values: any text.

Pipeline
Deployed pipeline name (SaaS search or Hayhooks /{pipeline}/run). Overridable from
input.pipeline.
This setting is optional.
Allowed values: any text.

Index pipeline
Stored name: index_pipeline. Hayhooks indexing pipeline name for hayhooks_index (path
{index_pipeline}).
This setting is optional.
Allowed values: any text.

Hayhooks URL
Stored name: hayhooks_url. Base URL of the self-hosted Hayhooks server used by
hayhooks_run and hayhooks_index (scheme + host + port, no trailing slash). Hayhooks is
not served from api.cloud.deepset.ai. Default http://localhost:1416 (the Hayhooks
default port). Example: https://hayhooks.internal.example.com.
This setting is optional. The default is http://localhost:1416.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 120. Floor 1. Idle SaaS pipelines
may cold-start.
This setting is optional. The default is 120.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
