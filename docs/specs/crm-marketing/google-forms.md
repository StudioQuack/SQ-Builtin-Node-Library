GOOGLE FORMS

What this node is for

Official Google Forms API v1 at https://forms.googleapis.com. Auth: OAuth access token
as Bearer (customer supplies a current token). Watches publish to the customer's Cloud
Pub/Sub topic (forms.watches.create), not Drive files.watch.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the OAuth access token on the Authorization header, with the prefix
Bearer.

Calls go to https://forms.googleapis.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Inbound calls are checked against the shared secret in settings. The secret is read from
the authorization header.

Operations

form.get
Form schema + settings. The node calls GET
https://forms.googleapis.com/v1/forms/{formId}. Text in braces is filled from the
setting or the input field with that name. Required: formId.

form.create
Create form (title in body). The node calls POST https://forms.googleapis.com/v1/forms.
Required: info.

form.update
Questions/settings batch. The node calls POST
https://forms.googleapis.com/v1/forms/{formId}:batchUpdate. Text in braces is filled
from the setting or the input field with that name. Required: formId and requests. The
body also includes includeFormInResponse when those values are set.

question.list
Same GET; project items[] as questions. The node calls GET
https://forms.googleapis.com/v1/forms/{formId}. Text in braces is filled from the
setting or the input field with that name. Required: formId.

response.list
Page form responses. The node calls GET
https://forms.googleapis.com/v1/forms/{formId}/responses. Text in braces is filled from
the setting or the input field with that name. Required: formId. The query string
includes pageSize, pageToken, and filter.

response.get
One response. The node calls GET
https://forms.googleapis.com/v1/forms/{formId}/responses/{responseId}. Text in braces is
filled from the setting or the input field with that name. Required: formId and
responseId.

watch.responses
Watch RESPONSES to Pub/Sub. The node calls POST
https://forms.googleapis.com/v1/forms/{formId}/watches. Text in braces is filled from
the setting or the input field with that name. Required: formId, eventType, and target.
Placement: eventType is placed at watch.eventType and target is placed at watch.target.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. form.create body is { info: { title } }. watch.responses body is
Watch { eventType, target.topic.topicName }. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: form.get (Form Get), form.create (Form Create), form.update (Form
Update), question.list (Question List), response.list (Response List), response.get
(Response Get), watch.responses (Watch Responses), and trigger.listen (Listen
(Incoming)). Default is form.get.

formId
Form id. Falls back to config formId. Default form id. Required for form.get,
form.update, question.list, response.list, response.get, and watch.responses.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

info
form.create: { title } (and documentTitle if used). Create is title-only; add questions
with form.update. Required for form.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

requests
form.update batchUpdate requests (createItem, updateItem,.). Cap length. Each request
needs a known oneof key. Required for form.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

includeFormInResponse
Return updated form on form.update. Used when the operation is form.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

responseId
Response id for response.get. Answers are PII. Required for response.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pageSize
response.list page size. Cap 5000; default 100. Used when the operation is
response.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

pageToken
response.list next page. Used when the operation is response.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
response.list filter, e.g. timestamp >. per Forms list filter syntax. Used when the
operation is response.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

eventType
Watch.eventType for watch.responses. Wired as watch.eventType. Example: RESPONSES.
Required for watch.responses. On watch.responses the node places it at watch.eventType.
Optional. The value is text.
Allowed values: RESPONSES, SCHEMA. Leave it empty to omit it.

target
Watch.target {topic:{topicName: projects/P/topics/T}} for watch.responses. Wired as
watch.target. Grant forms-notifications@system.gserviceaccount.com Pub/Sub Publisher.
Required for watch.responses. On watch.responses the node places it at watch.target.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. question.list is the same
GET as form.get (project items[]). Inbound webhook events ( listen) emit normalized
event data on output.

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Responses are PII, do not log.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key) and provider verification fields (webhook_secret,
webhook_header_name), blocks the input port, and compiles as a webhook-triggered Message
Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: form.get (Form Get), form.create (Form Create), form.update (Form
Update), question.list (Question List), response.list (Response List), response.get
(Response Get), watch.responses (Watch Responses), and trigger.listen (Listen
(Incoming)). Default is form.get.

OAuth access token
Stored as access_token. Google OAuth access token. Minimum scopes: forms.body or
forms.body.readonly; forms.responses.readonly for responses/watches. Customer supplies a
current token. Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Form id
Stored as formId. Default form id when INPUT omits formId.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Info
form.create: { title } (and documentTitle if used). Create is title-only; add questions
with form.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Requests
form.update batchUpdate requests (createItem, updateItem,.). Cap length. Each request
needs a known oneof key.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Includeforminresponse
Return updated form on form.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Filter
response.list filter, e.g. timestamp >. per Forms list filter syntax.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Pagesize
response.list page size. Cap 5000; default 100.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Pagetoken
response.list next page.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Responseid
Response id for response.get. Answers are PII.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Target
Watch.target {topic:{topicName: projects/P/topics/T}} for watch.responses. Wired as
watch.target. Grant forms-notifications@system.gserviceaccount.com Pub/Sub Publisher.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Eventtype
Watch.eventType for watch.responses. Wired as watch.eventType. Example: RESPONSES.
Optional. The value is text.
Allowed values: RESPONSES, SCHEMA. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Pub/Sub Push Auth Token
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header Authorization. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: Authorization).
Optional. The value is text.
Allowed values: text. Default is Authorization.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
