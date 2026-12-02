Supabase

What this node is for

Supabase PostgREST Data API at {project_url}/rest/v1. Table.insert/update and rpc send INPUT record as the raw JSON body (column/arg names). Auth: apikey + Authorization Bearer (same api_key). Prefer return=representation. Service_role bypasses RLS. Never log api_key.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {project_url}. The node sends the api_key setting in the apikey header. The node also sends these headers: Prefer set to {prefer}, Authorization set to Bearer {api_key}.

Supabase documents the Data API as PostgREST under /rest/v1, with an apikey header. Insert and update send the row as JSON. A service role key bypasses row level security.

Operations

table.get

Sends GET to /rest/v1/{table}. Required input: table. Query fields: select, limit, offset, order, id.

table.insert

Sends POST to /rest/v1/{table}. Required input: table, record. Body fields: record. Body format: application/json.

table.update

Sends PATCH to /rest/v1/{table}. Required input: table, record. Body fields: record. Query fields: id, select. Body format: application/json.

table.delete

Sends DELETE to /rest/v1/{table}. Required input: table, id. Query fields: id.

rpc

Sends POST to /rest/v1/rpc/{fn}. Required input: fn. Body fields: args, record. Body format: application/json.

Input port: input

This port is required. Send one object. Per-operation fields. Table ops require table. table.get query params: select, limit, offset. table.update/table.delete: id as PostgREST filter value (e.g. eq.1). rpc requires fn. insert/update/rpc POST the entire INPUT JSON. Do not put api_key here. Example: {"operation":"table.get","table":"todos","select":"","limit":"10"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: table.get, table.insert, table.update, table.delete, or rpc.

table
Exposed table or view name (path /rest/v1/{table}).
Optional.
Allowed values: text.

select
PostgREST select= column list.
Optional.
Allowed values: text.

limit
PostgREST limit on table.get. Example: 10.
Optional.
Allowed values: a number.

offset
PostgREST offset on table.get.
Optional.
Allowed values: a number.

id
PostgREST filter on column id (operator form) for table.get / table.update / table.delete. Example: eq.42 or eq.550e8400-e29b-41d4-a7from 16 to 446655440000.
Optional.
Allowed values: text.

fn
Postgres function name for POST /rest/v1/rpc/{fn}.
Optional.
Allowed values: text.

record
Row, row array, or RPC args merged as the JSON body for table.insert / table.update / rpc (bodyMap $). A single object is the row; an array is a bulk insert. Example: {"title":"hi","done":false}.
Optional.
Allowed values: an object.

order
PostgREST order= on table.get, e.g. created_at.desc. Official query param.
Optional.
Allowed values: text.

prefer
Prefer header. Default return=representation so writes return the row. Also return=minimal or resolution=merge-duplicates.
Optional.
Allowed values: text.

args
RPC arguments for functions with parameters (POST /rest/v1/rpc/{fn} JSON body). Example: {"user_id":"42"}.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (rows or representation). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (row array or object).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: table.get.
Allowed values: table.get, table.insert, table.update, table.delete, or rpc.

API key
Sent as header apikey only (StudioQuack secret). Prefer publishable (sb_publishable_) or secret (sb_secret_). Legacy JWT anon/service_role keys are deprecated by end of 2026 ( Never log or place on INPUT. Secret/service_role bypasses RLS. Authorization Bearer is not sent. new keys are not JWTs.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Project URL
Project REST origin including scheme, e.g. Substituted as {project_url}.
Required.
Allowed values: text.

Prefer
Default Prefer header when input.prefer is blank. Official: return=representation.
Optional.
Default: return=representation.
Allowed values: text.

Args
RPC arguments for functions with parameters (POST /rest/v1/rpc/{fn} JSON body). Example: {"user_id":"42"}.
Optional.
Allowed values: an object.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
