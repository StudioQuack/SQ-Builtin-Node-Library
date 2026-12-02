TYPEFORM

What this node is for

This node is for Typeform. Typeform, Create + Responses + Webhooks.
Official Typeform Create, Responses, and Webhooks REST at https://api.typeform.com (US).
EU accounts: api.eu.typeform.com or api.typeform.eu via config api_host.
Bearer access_token.
Form responses are respondent PII.
Customer owns the Typeform account.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://{api_host}.
Choosing trigger.listen waits for an incoming webhook and does not use the input port. The node checks a signature on the typeform-signature header.

Operations

form.list
GET https://{api_host}/forms
Required fields: none.
Query fields: search, page, page_size, workspace_id, sort_by, order_by.

form.get
GET https://{api_host}/forms/{form_id}
Required fields: form_id.

form.create
POST https://{api_host}/forms
Required fields: title.
Body fields: title, type, fields, workspace, theme, hidden, settings.

response.list
GET https://{api_host}/forms/{form_id}/responses
Required fields: form_id.
Query fields: page_size, since, until, before, after, response_type, query, sort.

response.get
GET https://{api_host}/forms/{form_id}/responses
Required fields: form_id, included_response_ids.
Query fields: included_response_ids, page_size.

webhook.register
PUT https://{api_host}/forms/{form_id}/webhooks/{tag}
Required fields: form_id, tag, url.
Body fields: url, enabled, secret, verify_ssl, form_response_partial.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
form_id may come from config.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
form.list (Form List)
form.get (Form Get)
form.create (Form Create)
response.list (Response List)
response.get (Response Get)
webhook.register (Webhook Register)
trigger.listen (Listen (Incoming))

form_id
Optional. Text. Form id. Else config form_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.get, response.list, response.get, or webhook.register.

title
Optional. Text. Form title. Required on form.create. Example: Onboarding.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.create.

type
Optional. Text. form.create type. Example: form or quiz.
Allowed values: text. Leave it empty to omit it.
Also sent on form.create as body.

fields
Optional. An object. Typeform field definitions for form.create. Official array of {title, type, properties, validations}. Example: [{"title":"Name","type":"short_text"}].
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on form.create as body.

search
Optional. Text. form.list title contains.
Allowed values: text. Leave it empty to omit it.
Also sent on form.list as query.

page
Optional. A number. form.list page. Default 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on form.list as query.

page_size
Optional. A number. form.list max 200; response.list max 1000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on form.list as query, response.list as query, response.get as query.

workspace_id
Optional. Text. form.list workspace filter.
Allowed values: text. Leave it empty to omit it.
Also sent on form.list as query.

included_response_ids
Optional. Text. response.get: response token/id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is response.get.

since
Optional. Text. response.list ISO-8601 or unix seconds.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

until
Optional. Text. response.list ISO-8601 or unix seconds.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

before
Optional. Text. response.list cursor (response token).
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

after
Optional. Text. response.list cursor (response token).
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

tag
Optional. Text. Webhook name in the path for webhook.register.
Allowed values: text. Leave it empty to omit it.
Required when the operation is webhook.register.

url
Optional. Text. HTTPS callback URL for webhook.register.
Allowed values: text. Leave it empty to omit it.
Required when the operation is webhook.register.

enabled
Optional. Yes or no. webhook.register. Default true.
Allowed values: yes or no.
Stored default: no.
Also sent on webhook.register as body.

secret
Optional. Text. HMAC-SHA256 signing secret for webhook.register. Prefer a StudioQuack secret; never log.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.register as body.

sort_by
Optional. Text. Query-string parameter sort_by for operation: form.list.
Allowed values: text. Leave it empty to omit it.
Also sent on form.list as query.

order_by
Optional. Text. Query-string parameter order_by for operation: form.list.
Allowed values: text. Leave it empty to omit it.
Also sent on form.list as query.

workspace
Optional. Text. Request-body parameter workspace for operation: form.create.
Allowed values: text. Leave it empty to omit it.
Also sent on form.create as body.

theme
Optional. Text. Request-body parameter theme for operation: form.create.
Allowed values: text. Leave it empty to omit it.
Also sent on form.create as body.

hidden
Optional. Text. Request-body parameter hidden for operation: form.create.
Allowed values: text. Leave it empty to omit it.
Also sent on form.create as body.

settings
Optional. An object. Request-body parameter settings for operation: form.create.
Allowed values: an object. Leave it empty when you are not setting it.
Also sent on form.create as body.

response_type
Optional. Text. Query-string parameter response_type for operation: response.list.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

query
Optional. Text. Query-string parameter query for operation: response.list.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

sort
Optional. Text. Query-string parameter sort for operation: response.list.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

verify_ssl
Optional. Text. Request-body parameter verify_ssl for operation: webhook.register.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.register as body.

form_response_partial
Optional. Text. Request-body parameter form_response_partial for operation: webhook.register.
Allowed values: text. Leave it empty to omit it.
Also sent on webhook.register as body.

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
Allowed values:
form.list (Form List)
form.get (Form Get)
form.create (Form Create)
response.list (Response List)
response.get (Response Get)
webhook.register (Webhook Register)
trigger.listen (Listen (Incoming))
Default: form.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. Personal access token or OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

API host
Required. Text. Hostname only (no scheme). US: api.typeform.com. EU: api.eu.typeform.com. New EU DC: api.typeform.eu.
Allowed values: text, unless the description above names a tighter set.
Default: api.typeform.com.

Form id
Optional. Text. Default form id. Overridable on INPUT.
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

Webhook Secret
Optional. Secret text. Typeform webhook secret for constant-time Typeform-Signature (sha256=base64 text) verification. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
