WUFOO

What this node is for

This node is for Wufoo. Wufoo, REST API v3 forms and entries.
Official Wufoo REST API v3 at https://{subdomain}.wufoo.com/api/v3/.
HTTP Basic (api_key as username).
JSON only (.json).
Entries are respondent PII.
Customer owns the Wufoo account.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting api_key.
The base address is https://{subdomain}.wufoo.com/api/v3.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

form.list
GET https://{subdomain}.wufoo.com/api/v3/forms.json
Required fields: subdomain.

form.get
GET https://{subdomain}.wufoo.com/api/v3/forms/{identifier}.json
Required fields: subdomain, identifier.

entry.list
GET https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/entries.json
Required fields: subdomain, identifier.
Query fields: pageStart, pageSize, sort, sortDirection, system, FilterId, match.

entry.submit
POST https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/entries.json
Required fields: subdomain, identifier, fields.
Body fields: fields.

webhook.register
PUT https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/webhooks.json
Required fields: subdomain, identifier, url.
Body fields: url, handshakeKey, metadata.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
subdomain and identifier may come from config.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: form.list (Form List), form.get (Form Get), entry.list (Entry List), entry.submit (Entry Submit), webhook.register (Webhook Register), or trigger.listen (Listen (Incoming)).

subdomain
Optional. Text. Account subdomain (^[a-z0-9-]+$). Else config. Host only, interpolated into {subdomain}.wufoo.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.list, form.get, entry.list, entry.submit, or webhook.register.

identifier
Optional. Text. Form hash (preferred) or title. Else config form_hash.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.get, entry.list, entry.submit, or webhook.register.

fields
Optional. An object. Wufoo entry.submit field map using the form's FieldN ids as keys (Field1, Field2, and similar values). Required. Example: {"Field1":"Ada","Field2":"ada@example.com"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is entry.submit.

pageStart
Optional. A number. entry.list start. Default 0.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on entry.list as query.

pageSize
Optional. A number. entry.list size. Default 25; max 100.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on entry.list as query.

sort
Optional. Text. entry.list field id to sort by.
Allowed values: text. Leave it empty to omit it.
Also sent on entry.list as query.

sortDirection
Optional. Text. ASC or DESC.
Allowed values: text. Leave it empty to omit it.
Also sent on entry.list as query.

url
Optional. Text. HTTPS subscriber URL for webhook.register.
Allowed values: text. Leave it empty to omit it.
Required when the operation is webhook.register.

handshakeKey
Optional. Text. Webhook handshake for webhook.register. Echoed as HandshakeKey.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.register as body.

metadata
Optional. Yes or no. webhook.register include FormStructure / FieldStructure.
Allowed values: yes or no.
Stored default: no.
Also sent on webhook.register as body.

system
Optional. A list. Query-string parameter system for operation: entry.list.
Allowed values: a list. Leave it empty when you are not setting it.
Also sent on entry.list as query.

FilterId
Optional. Text. Query-string parameter FilterId for operation: entry.list.
Allowed values: text. Leave it empty to omit it.
Also sent on entry.list as query.

match
Optional. Text. Query-string parameter match for operation: entry.list.
Allowed values: text. Leave it empty to omit it.
Also sent on entry.list as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: form.list (Form List), form.get (Form Get), entry.list (Entry List), entry.submit (Entry Submit), webhook.register (Webhook Register), or trigger.listen (Listen (Incoming)).
Default: form.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Subdomain
Required. Text. Account subdomain (fishbowl in docs). Hostname label only: {subdomain}.wufoo.com. Allowlist ^[a-z0-9-]+$.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

API key
Required. Secret text. 16-character key from Form Manager → API Information (StudioQuack secret). HTTP Basic username. Never log.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Form hash
Optional. Text. Stored name: identifier. Default form hash used as path {identifier}. Overridable on INPUT as identifier.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
