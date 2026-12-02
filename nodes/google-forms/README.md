GOOGLE FORMS

What this node is for

This node reads and updates Google Forms, lists questions and responses, and can register a watch. A watch publishes to a Cloud Pub/Sub topic you own. Auth: OAuth access token as Bearer (customer supplies a current token). Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) + provider signing/verification config (webhook_secret, webhook_header_name) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://forms.googleapis.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

form.get
Sends GET https://forms.googleapis.com/v1/forms/{formId}. You must send formId.

form.create
Sends POST https://forms.googleapis.com/v1/forms. You must send info.

form.update
Sends POST https://forms.googleapis.com/v1/forms/{formId}:batchUpdate. You must send formId and requests.

question.list
Sends GET https://forms.googleapis.com/v1/forms/{formId}. You must send formId.

response.list
Sends GET https://forms.googleapis.com/v1/forms/{formId}/responses. You must send formId.

response.get
Sends GET https://forms.googleapis.com/v1/forms/{formId}/responses/{responseId}. You must send formId and responseId.

watch.responses
Sends POST https://forms.googleapis.com/v1/forms/{formId}/watches. You must send formId, eventType, and target.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. form.create body is { info: { title } }. watch.responses body is Watch { eventType, target.topic.topicName }. Do not put access_token here. Example: {"operation":"form.get","formId":"…"}.

operation
Overrides config operation when non-blank. EXACT: 'form.get' or 'form.create' or 'form.update' or 'question.list' or 'response.list' or 'response.get' or 'watch.responses' or 'trigger.listen'. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: form.get (Form Get), form.create (Form Create), form.update (Form Update), question.list (Question List), response.list (Response List), response.get (Response Get), watch.responses (Watch Responses), or trigger.listen (Listen (Incoming)).

formId
Form id. Falls back to config formId.
Optional. Text. Required when you run form.get, form.update, question.list, response.list, response.get, or watch.responses.
Allowed values: Text this field accepts. Leave it empty to omit it.

info
form.create: { title } (and documentTitle if used). Create is title-only; add questions with form.update.
Optional. Object. Required when you run form.create.
Allowed values: One object. Leave it empty to omit it.

requests
form.update batchUpdate requests (createItem, updateItem, …). Cap length. Each request needs a known oneof key.
Optional. List. Required when you run form.update.
Allowed values: A list. Leave it empty to omit it.

includeFormInResponse
Return updated form on form.update.
Optional. Yes or no.
Allowed values: Yes or no.

responseId
Response id for response.get. Answers are PII.
Optional. Text. Required when you run response.get.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageSize
response.list page size. Cap 5000; default 100.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

pageToken
response.list next page.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

filter
response.list filter, e.g. timestamp > … per Forms list filter syntax.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

eventType
Watch.eventType for watch.responses. EXACT: RESPONSES or SCHEMA. Wired as watch.eventType. Example: RESPONSES. On watch.responses, the node writes it to watch.eventType.
Optional. Text. Required when you run watch.responses.
Allowed values: RESPONSES or SCHEMA.

target
Watch.target {topic:{topicName: projects/P/topics/T}} for watch.responses. Wired as watch.target. Grant forms-notifications@system.gserviceaccount.com Pub/Sub Publisher. On watch.responses, the node writes it to watch.target.
Optional. Object. Required when you run watch.responses.
Allowed values: One object. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. question.list is the same GET as form.get (project items[]). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Responses are PII, do not log.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is form.get.
Allowed values: form.get (Form Get), form.create (Form Create), form.update (Form Update), question.list (Question List), response.list (Response List), response.get (Response Get), watch.responses (Watch Responses), or trigger.listen (Listen (Incoming)).

OAuth access token
Stored as access_token. Google OAuth access token (StudioQuack secret). Minimum scopes: forms.body or forms.body.readonly; forms.responses.readonly for responses/watches. Customer supplies a current token. Never log or place on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Form id
Default form id when input omits formId.
Optional. Text. Required when you run form.get, form.update, question.list, response.list, response.get, or watch.responses.
Allowed values: Text this field accepts. Leave it empty to omit it.

Info
Stored as info. form.create: { title } (and documentTitle if used). Create is title-only; add questions with form.update.
Optional. Object. Required when you run form.create.
Allowed values: One object. Leave it empty to omit it.

Requests
form.update batchUpdate requests (createItem, updateItem, …). Cap length. Each request needs a known oneof key.
Optional. List. Required when you run form.update.
Allowed values: A list. Leave it empty to omit it.

Includeforminresponse
Stored as includeFormInResponse. Return updated form on form.update.
Optional. Yes or no.
Allowed values: Yes or no.

Filter
response.list filter, e.g. timestamp > … per Forms list filter syntax.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Pagesize
Stored as pageSize. response.list page size. Cap 5000; default 100.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Pagetoken
Stored as pageToken. response.list next page.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Responseid
Stored as responseId. Response id for response.get. Answers are PII.
Optional. Text. Required when you run response.get.
Allowed values: Text this field accepts. Leave it empty to omit it.

Target
Watch.target {topic:{topicName: projects/P/topics/T}} for watch.responses. Wired as watch.target. Grant forms-notifications@system.gserviceaccount.com Pub/Sub Publisher. On watch.responses, the node writes it to watch.target.
Optional. Object. Required when you run watch.responses.
Allowed values: One object. Leave it empty to omit it.

Eventtype
Watch.eventType for watch.responses. EXACT: RESPONSES or SCHEMA. Wired as watch.eventType. Example: RESPONSES. On watch.responses, the node writes it to watch.eventType.
Optional. Text. Required when you run watch.responses.
Allowed values: RESPONSES or SCHEMA.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Keep below the daemon invoke budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Pub/Sub Push Auth Token
Stored as webhook_secret. Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text. Default is Authorization.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
