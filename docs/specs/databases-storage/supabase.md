SUPABASE

What this node is for

This node is for Supabase. Supabase PostgREST, Data API.
Supabase PostgREST Data API at {project_url}/rest/v1.
Docs: https://supabase.com/docs/guides/api.
table.insert/update and rpc send INPUT record as the raw JSON body (column/arg names).
Auth: apikey + Authorization Bearer (same api_key).
Prefer return=representation.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the apikey header.
The base address is {project_url}.
Every request also sends Prefer taken from the settings or Authorization set to Bearer {api_key}.

Operations

table.get
GET {project_url}/rest/v1/{table}
Required fields: table.
Query fields: select, limit, offset, order, id.

table.insert
POST {project_url}/rest/v1/{table}
Required fields: table, record.
Body fields: record.
record is sent as $.

table.update
PATCH {project_url}/rest/v1/{table}
Required fields: table, record.
Query fields: id, select.
Body fields: record.
record is sent as $.

table.delete
DELETE {project_url}/rest/v1/{table}
Required fields: table, id.
Query fields: id.

rpc
POST {project_url}/rest/v1/rpc/{fn}
Required fields: fn.
Body fields: args, record.
args is sent as $.
record is sent as $.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Table operations require table.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: table.get, table.insert, table.update, table.delete, or rpc.

table
Optional. Text. Exposed table or view name (path /rest/v1/{table}).
Allowed values: text. Leave it empty to omit it.
Required when the operation is table.get, table.insert, table.update, or table.delete.

select
Optional. Text. PostgREST select= column list.
Allowed values: text. Leave it empty to omit it.
Also sent on table.get as query, table.update as query.

limit
Optional. A number. PostgREST limit on table.get. Example: 10.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on table.get as query.

offset
Optional. A number. PostgREST offset on table.get.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on table.get as query.

id
Optional. Text. PostgREST filter on column id (operator form) for table.get / table.update / table.delete. Example: eq.42 or eq.550e8400-e29b-41d4-a716-446655440000.
Allowed values: text. Leave it empty to omit it.
Required when the operation is table.delete.
Also sent on table.get as query, table.update as query.

fn
Optional. Text. Postgres function name for POST /rest/v1/rpc/{fn}.
Allowed values: text. Leave it empty to omit it.
Required when the operation is rpc.

record
Optional. An object. Row, row array, or RPC args merged as the JSON body for table.insert / table.update / rpc (bodyMap $). A single object is the row; an array is a bulk insert. Example: {"title":"hi","done":false}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is table.insert or table.update.
Also sent on rpc as body.

order
Optional. Text. PostgREST order= on table.get, e.g. created_at.desc. Official query param.
Allowed values: text. Leave it empty to omit it.
Also sent on table.get as query.

prefer
Optional. Text. Prefer header. Default return=representation so writes return the row. Also return=minimal or resolution=merge-duplicates.
Allowed values: text. Leave it empty to omit it.

args
Optional. An object. RPC arguments for functions with parameters (POST /rest/v1/rpc/{fn} JSON body). Example: {"user_id":"42"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on rpc as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (rows or representation).

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON (row array or object).
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is blank.
Allowed values: table.get, table.insert, table.update, table.delete, or rpc.
Default: table.get.

API key
Required. Secret text. Sent as header apikey only (StudioQuack secret). Prefer publishable (sb_publishable_) or secret (sb_secret_). Legacy JWT anon/service_role keys are deprecated by end of 2026 (https://supabase.com/docs/guides/getting-started/api-keys). Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Project URL
Required. Text. Project REST origin including scheme, e.g. https://abcd.supabase.co. Substituted as {project_url}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Prefer
Optional. Text. Default Prefer header when input.prefer is blank. Official: return=representation.
Allowed values: text, unless the description above names a tighter set.
Default: return=representation.

Args
Optional. An object. RPC arguments for functions with parameters (POST /rest/v1/rpc/{fn} JSON body). Example: {"user_id":"42"}.
Allowed values: text, unless the description above names a tighter set.
Default: {}.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
