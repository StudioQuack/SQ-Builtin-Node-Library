TYPEFORM

What this node is for

Official Typeform Create, Responses, and Webhooks REST at https://api.typeform.com (US).
EU accounts: api.eu.typeform.com or api.typeform.eu via config api_host. Bearer
access_token. Form responses are respondent PII. Customer owns the Typeform account.
Minimize. Never log tokens, answers, or HMAC secrets.
https://www.typeform.com/developers/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{api_host}. The Access token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. A listen or trigger operation does not call the vendor. The input port
is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

form.list

GET https://{api_host}/forms. No input field is marked required. Query fields: search,
page, page_size, workspace_id, sort_by, and order_by.

form.get

GET https://{api_host}/forms/{form_id}. Requires form_id. Path fields: form_id.

form.create

POST https://{api_host}/forms. Requires title. Body fields: title, type, fields,
workspace, theme, hidden, and settings.

response.list

GET https://{api_host}/forms/{form_id}/responses. Requires form_id. Path fields:
form_id. Query fields: page_size, since, until, before, after, response_type, query, and
sort.

response.get

GET https://{api_host}/forms/{form_id}/responses. Requires form_id and
included_response_ids. Path fields: form_id. Query fields: included_response_ids and
page_size.

webhook.register

PUT https://{api_host}/forms/{form_id}/webhooks/{tag}. Requires form_id, tag, and url.
Path fields: form_id and tag. Body fields: url, enabled, secret, verify_ssl, and
form_response_partial.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. form_id may come from config. Do not put access_token here. Example:
{"operation":"form.list"}.

operation

Overrides config operation when non-blank. Accepted values: form.list or form.get or
form.create or response.list or response.get or webhook.register or trigger.listen.
Optional.
Allowed values: form.list, form.get, form.create, response.list, response.get, webhook.register, and trigger.listen.

form_id

Form id. Else config form_id. Optional here. Required for form.get, response.list,
response.get, and webhook.register.
Allowed values: text.

title

Form title. Required on form.create. Example: Onboarding. Optional here. Required for
form.create.
Allowed values: text.

type

form.create type. Example: form or quiz. Optional.
Allowed values: form and quiz.

fields

Typeform field definitions for form.create. Official array of {title, type, properties,
validations}. Example: [{"title":"Name","type":"short_text"}].
https://www.typeform.com/developers/create/reference/create-form/ Optional.
Allowed values: an object.

search

form.list title contains. Optional.
Allowed values: text.

page

form.list page. Default 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

page_size

form.list max 200; response.list max 1000. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

workspace_id

form.list workspace filter. Optional.
Allowed values: text.

included_response_ids

response.get: response token/id. Optional here. Required for response.get.
Allowed values: text.

since

response.list ISO-8601 or unix seconds. Optional.
Allowed values: text.

until

response.list ISO-8601 or unix seconds. Optional.
Allowed values: text.

before

response.list cursor (response token). Optional.
Allowed values: text.

after

response.list cursor (response token). Optional.
Allowed values: text.

tag

Webhook name in the path for webhook.register. Optional here. Required for
webhook.register.
Allowed values: text.

url

HTTPS callback URL for webhook.register. Optional here. Required for webhook.register.
Allowed values: text.

enabled

webhook.register. Default true. Optional.
Allowed values: true or false.

secret

HMAC-SHA256 signing secret for webhook.register. Prefer a StudioQuack secret; never log.
Optional.
Allowed values: text.

sort_by

Sort by. Form.list can send it as a query parameter. Optional.
Allowed values: text.

order_by

Order by. Form.list can send it as a query parameter. Optional.
Allowed values: text.

workspace

Workspace. Form.create can send it in the JSON body. Optional.
Allowed values: text.

theme

Theme. Form.create can send it in the JSON body. Optional.
Allowed values: text.

hidden

Hidden. Form.create can send it in the JSON body. Optional.
Allowed values: text.

settings

Settings. Form.create can send it in the JSON body. Optional.
Allowed values: an object.

response_type

Response type. Response.list can send it as a query parameter. Optional.
Allowed values: text.

query

Query. Response.list can send it as a query parameter. Optional.
Allowed values: text.

sort

Sort. Response.list can send it as a query parameter. Optional.
Allowed values: text.

verify_ssl

Verify ssl. Webhook.register can send it in the JSON body. Optional.
Allowed values: text.

form_response_partial

Form response partial. Webhook.register can send it in the JSON body. Optional.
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
or form.create or response.list or response.get or webhook.register or trigger.listen.
Required.
Allowed values: form.list, form.get, form.create, response.list, response.get, webhook.register, and trigger.listen.
Default: form.list.

Access token

Personal access token or OAuth access token (StudioQuack secret). Sent as Authorization:
Bearer. Never log or place on INPUT. Store this as a credential. Do not send it on the
input. Required.
Allowed values: a secret.

API host

Hostname only (no scheme). US: api.typeform.com. EU: api.eu.typeform.com. New EU DC:
api.typeform.eu. Required.
Allowed values: text.
Default: api.typeform.com.

Form id

Default form id. Overridable on INPUT. Optional here. Required for form.get,
response.list, response.get, and webhook.register.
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

Webhook Secret

Typeform webhook secret for constant-time Typeform-Signature (sha256=) verification.
Never logged. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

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
