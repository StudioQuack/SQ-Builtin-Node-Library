WUFOO

What this node is for

Official Wufoo REST API v3 at https://{subdomain}.wufoo.com/api/v3/. HTTP Basic (api_key
as username). JSON only (.json). Entries are respondent PII. Customer owns the Wufoo
account. Minimize; never log api_key, handshakeKey, or field values.
https://wufoo.github.io/docs/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{subdomain}.wufoo.com/api/v3. The call uses HTTP basic
authentication. The username is API key. The password is API key. On success the output
has status ok, the HTTP status, and data with the parsed body. Leave optional fields
blank when you are not using them. Keep credentials in the settings. A listen or trigger
operation does not call the vendor. The input port is not used. Set the webhook key. The
event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

form.list

GET https://{subdomain}.wufoo.com/api/v3/forms.json. Requires subdomain.

form.get

GET https://{subdomain}.wufoo.com/api/v3/forms/{identifier}.json. Requires subdomain and
identifier. Path fields: identifier.

entry.list

GET https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/entries.json. Requires
subdomain and identifier. Path fields: identifier. Query fields: pageStart, pageSize,
sort, sortDirection, system, FilterId, and match.

entry.submit

POST https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/entries.json. Requires
subdomain, identifier, and fields. Path fields: identifier. Body fields: fields.

webhook.register

PUT https://{subdomain}.wufoo.com/api/v3/forms/{identifier}/webhooks.json. Requires
subdomain, identifier, and url. Path fields: identifier. Body fields: url, handshakeKey,
and metadata.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. subdomain and identifier may come from config. File fields: type file. Do not
put api_key here. handshakeKey is only for webhook.register. Example:
{"operation":"form.list"}.

operation

Overrides config operation when non-blank. Accepted values: form.list or form.get or
entry.list or entry.submit or webhook.register or trigger.listen. Optional.
Allowed values: form.list, form.get, entry.list, entry.submit, webhook.register, and trigger.listen.

subdomain

Account subdomain (^[a-z0-9-]+$). Else config. Host only, interpolated into
{subdomain}.wufoo.com. Optional.
Allowed values: text.

identifier

Form hash (preferred) or title. Else config form_hash. Optional here. Required for
form.get, entry.list, entry.submit, and webhook.register.
Allowed values: text.

fields

Wufoo entry.submit field map using the form's FieldN ids as keys (Field1, Field2, …).
Required. Example: {"Field1":"Ada","Field2":"ada@example.com"}.
https://wufoo.github.io/docs/ Optional here. Required for entry.submit.
Allowed values: an object.

pageStart

entry.list start. Default 0. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

pageSize

entry.list size. Default 25; max 100. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

sort

entry.list field id to sort by. Optional.
Allowed values: text.

sortDirection

ASC or DESC. Optional.
Allowed values: ASC and DESC.

url

HTTPS subscriber URL for webhook.register. Optional here. Required for webhook.register.
Allowed values: text.

handshakeKey

Webhook handshake for webhook.register. Echoed as HandshakeKey. Optional.
Allowed values: text.

metadata

webhook.register include FormStructure / FieldStructure. Optional.
Allowed values: true or false.

system

System. Entry.list can send it as a query parameter. Optional.
Allowed values: a list.

FilterId

FilterId. Entry.list can send it as a query parameter. Optional.
Allowed values: text.

match

Match. Entry.list can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Inbound webhook events (:listen) emit normalized event data on output.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. May contain PII, never log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: form.list or form.get
or entry.list or entry.submit or webhook.register or trigger.listen. Required.
Allowed values: form.list, form.get, entry.list, entry.submit, webhook.register, and trigger.listen.
Default: form.list.

Subdomain

Account subdomain (fishbowl in docs). Hostname label only: {subdomain}.wufoo.com.
Allowlist ^[a-z0-9-]+$. Required.
Allowed values: text.

API key

16-character key from Form Manager → API Information (StudioQuack secret). HTTP Basic
username. Never log. Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Form hash

Default form hash used as path {identifier}. Overridable on INPUT as identifier.
Optional here. Required for form.get, entry.list, entry.submit, and webhook.register.
Allowed values: text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized
event data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
