HOTJAR

What this node is for

Official Hotjar HTTP API v1 at https://api.hotjar.io. OAuth client-credentials is
fetched by the operator; paste the access token as Bearer (this node does not call
/v1/oauth/token). Survey list/get/responses and user lookup.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

Calls go to https://api.hotjar.io.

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

Operations

survey.list
List surveys (cursor page, max 100). The node calls GET
https://api.hotjar.io/v1/sites/{site_id}/surveys. Text in braces is filled from the
setting or the input field with that name. Required: site_id. The query string includes
limit, cursor, and with_questions.

survey.get
One survey including questions. The node calls GET
https://api.hotjar.io/v1/sites/{site_id}/surveys/{survey_id}. Text in braces is filled
from the setting or the input field with that name. Required: site_id and survey_id.

survey.response.list
Bulk responses (Ask Scale). Sorted created desc; no date filter. The node calls GET
https://api.hotjar.io/v1/sites/{site_id}/surveys/{survey_id}/responses. Text in braces
is filled from the setting or the input field with that name. Required: site_id and
survey_id. The query string includes limit and cursor.

user.lookup
GDPR lookup/delete (Scale). Returns 202 empty body. Catalog-optional. The node calls
POST https://api.hotjar.io/v1/organizations/{organization_id}/user-lookup. Text in
braces is filled from the setting or the input field with that name. Required:
organization_id. The body also includes data_subject_email,
data_subject_site_id_to_user_id_map, and delete_all_hits when those values are set. The
body is JSON.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
site_id (or config), survey_id, pagination, user_id. trigger.listen does not call HTTP,
paste the StudioQuack ingress URL in Hotjar webhook UI. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: survey.list (Survey List), survey.get (Survey Get), survey.response.list
(Survey Response List), user.lookup (User Lookup), and trigger.listen (Listen
(Incoming)). Default is survey.list.

site_id
Hotjar site id (Sites & Organizations). Path param; config is used when input is blank.
Required for survey.list, survey.get, and survey.response.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

survey_id
Survey id for get and response.list. e.g. survey_. Required for survey.get and
survey.response.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Page size. Max 100. Used when the operation is survey.list and survey.response.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cursor
next_cursor from the prior page. next_cursor from prior page. Used when the operation is
survey.list and survey.response.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

with_questions
survey.list: include question definitions. Used when the operation is survey.list.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

organization_id
Hotjar organization id for user.lookup (path {organization_id}, required); shown next to
the organization on the Sites & Organizations page. Example: 123456. Required for
user.lookup.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

data_subject_email
Email of the data subject for user.lookup (GDPR access/erasure). Send this and/or
data_subject_site_id_to_user_id_map. Hotjar emails the report to this address unless
delete_all_hits is true. Example: jane@example.com. Used when the operation is
user.lookup.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

data_subject_site_id_to_user_id_map
Map of Hotjar site id to your own user id (as sent via the Identify API) for
user.lookup; alternative or complement to data_subject_email. Example:
{"42":"unique_id_42"}. Used when the operation is user.lookup.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

delete_all_hits
user.lookup: true silently and irreversibly deletes all data found for the subject (no
report email); false (default) only produces a data report. Example: false. Used when
the operation is user.lookup.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (surveys/responses).
Inbound webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. 202 with empty body is success.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included. Event payload. For recording, metadata only (id,
hotjar_user_id, recording URL in Hotjar app). Never fetch replay HTML.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: survey.list (Survey List), survey.get (Survey Get), survey.response.list
(Survey Response List), user.lookup (User Lookup), and trigger.listen (Listen
(Incoming)). Default is survey.response.list.

Access token
Stored as access_token. Pre-fetched OAuth access token from POST
https://api.hotjar.io/v1/oauth/token (grant_type=client_credentials, client_id,
client_secret). Sent as Authorization: Bearer. Tokens expire (~3600s). Keys expire after
1 year. Ask Scale and Observe Scale plan-gated.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Site ID
Stored as site_id. Default Hotjar site id used as path {site_id} when input.site_id is
blank.
Required. The value is text.
Allowed values: text. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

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
