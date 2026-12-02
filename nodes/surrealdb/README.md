SurrealDB

What this node is for

SurrealDB HTTP /key API at {surreal_url}. Headers Surreal-NS / Surreal-DB from config. Basic username/password. Create/update send INPUT record as the raw JSON body. Never log password.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {surreal_url}. The node uses HTTP basic authentication. The user name is the username setting and the password is the password setting. The node also sends these headers: Surreal-NS set to {namespace}, Surreal-DB set to {database}.

SurrealDB documents HTTP basic authentication plus the Surreal-NS and Surreal-DB headers to choose the namespace and database. This node sends those headers from the settings.

Operations

record.select

Sends GET to /key/{table}/{id}. Required input: table, id.

record.create

Sends POST to /key/{table}. Required input: table, record. Body fields: record. Body format: application/json.

record.update

Sends PUT to /key/{table}/{id}. Required input: table, id, record. Body fields: record. Body format: application/json.

record.delete

Sends DELETE to /key/{table}/{id}. Required input: table, id.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put password here. Example: {"operation":"record.select"}.

operation
Overrides config.
Optional.
Allowed values: record.select, record.create, record.update, or record.delete.

table
Table name. Path. Example: person.
Optional.
Allowed values: text.

id
Record id. Path.
Optional.
Allowed values: text.

record
Record content merged as the JSON body for record.create (POST /key/{table}) and record.update (PUT /key/{table}/{id}). An object is one record; an array is bulk create. Example: {"name":"Ada","age":36}.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream HTTP status code.
Optional.
Allowed values: a number.

data
Provider JSON body. Secrets never copied here.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: record.select.
Allowed values: record.select, record.create, record.update, or record.delete.

Password
Root or scoped password. HTTP Basic with username.
Required.
Allowed values: a secret. Do not put this value on the input port.

Username
HTTP Basic username. Example: root.
Required.
Default: root.
Allowed values: text.

Namespace
Surreal-NS header. Official HTTP namespace for queries ( Example: main. Blank omits the header.
Required.
Default: main.
Allowed values: text.

Database
Surreal-DB header. Official HTTP database for queries. Example: main. Blank omits the header.
Required.
Default: main.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout. Positive number; =0 becomes 25.
Optional.
Default: 25.
Allowed values: a number.

SurrealDB URL
SurrealDB HTTP origin including scheme, e.g. or Substituted as {surreal_url}.
Required.
Allowed values: text.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
