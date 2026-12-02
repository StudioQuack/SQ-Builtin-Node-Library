MARKETO

What this node is for

Official Adobe Marketo Engage REST at https://{munchkin_id}.mktorest.com/rest.
Authorization Bearer access_token only, query access_token dies 2026-08-31. Customer
supplies the token or runs 2-legged Identity outside this node (see README).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{munchkin_id}.mktorest.com/rest. Fill the braced
name from the matching setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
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
the x-marketo-token header.

Operations

lead.create
action=createOnly. The node calls POST
https://{munchkin_id}.mktorest.com/rest/v1/leads.json. Text in braces is filled from the
setting or the input field with that name. Required: munchkin_id and input. The body
also includes action and lookupField when those values are set.

lead.upsert
action=createOrUpdate, lookupField=email (or id). The node calls POST
https://{munchkin_id}.mktorest.com/rest/v1/leads.json. Text in braces is filled from the
setting or the input field with that name. Required: munchkin_id and input. The body
also includes action and lookupField when those values are set.

lead.get
filterType=email or id + filterValues. The node calls GET
https://{munchkin_id}.mktorest.com/rest/v1/leads.json. Text in braces is filled from the
setting or the input field with that name. Required: munchkin_id, filterType, and
filterValues. The query string includes filterType, filterValues, and fields.

lead.describe
Field metadata. The node calls GET
https://{munchkin_id}.mktorest.com/rest/v1/leads/describe.json. Text in braces is filled
from the setting or the input field with that name. Required: munchkin_id.

list.add
Add leads to static list. The node calls POST
https://{munchkin_id}.mktorest.com/rest/v1/lists/{list_id}/leads.json. Text in braces is
filled from the setting or the input field with that name. Required: munchkin_id,
list_id, and input.

list.remove
Remove from list. The node calls DELETE
https://{munchkin_id}.mktorest.com/rest/v1/lists/{list_id}/leads.json. Text in braces is
filled from the setting or the input field with that name. Required: munchkin_id and
list_id. The query string includes id.

campaign.request
Request Campaign (must have "Campaign is Requested" and Web Service API). Max 100 leads.
The node calls POST
https://{munchkin_id}.mktorest.com/rest/v1/campaigns/{campaign_id}/trigger.json. Text in
braces is filled from the setting or the input field with that name. Required:
munchkin_id, campaign_id, and input. The body also includes tokens when those values are
set.

activity.pagingToken
Activity PagingToken. The node calls GET
https://{munchkin_id}.mktorest.com/rest/v1/activities/pagingtoken.json. Text in braces
is filled from the setting or the input field with that name. Required: munchkin_id and
sinceDatetime. The query string includes sinceDatetime.

activity.get
Activities; needs nextPageToken from /rest/v1/activities/pagingtoken.json. The node
calls GET https://{munchkin_id}.mktorest.com/rest/v1/activities.json. Text in braces is
filled from the setting or the input field with that name. Required: munchkin_id,
nextPageToken, and activityTypeIds. The query string includes activityTypeIds,
nextPageToken, listId, and leadIds.

form.submit
Upsert by email + Fill out Form activity. The node calls POST
https://{munchkin_id}.mktorest.com/rest/v1/leads/submitForm.json. Text in braces is
filled from the setting or the input field with that name. Required: munchkin_id,
formId, and input. The body also includes programId, cookie, and visitorData when those
values are set.

email.sendSample
Send sample (form-urlencoded). The node calls POST
https://{munchkin_id}.mktorest.com/rest/asset/v1/email/{email_id}/sendSample.json. Text
in braces is filled from the setting or the input field with that name. Required:
munchkin_id, email_id, and emailAddress. The body also includes textOnly when those
values are set.

asset.email.get
Fetch email asset. The node calls GET
https://{munchkin_id}.mktorest.com/rest/asset/v1/email/{email_id}.json. Text in braces
is filled from the setting or the input field with that name. Required: munchkin_id and
email_id.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: lead.create (Lead Create), lead.upsert (Lead Upsert), lead.get (Lead
Get), lead.describe (Lead Describe), list.add (List Add), list.remove (List Remove),
campaign.request (Campaign Request), activity.pagingToken (Activity PagingToken),
activity.get (Activity Get), form.submit (Form Submit), email.sendSample (Email
SendSample), asset.email.get (Asset Email Get), trigger.listen (Listen (Incoming)).
Default is lead.create.

munchkin_id
Munchkin id interpolated into the host. Also config. Example: 123-ABC-456. All HTTP
operations. Required for lead.create, lead.upsert, lead.get, lead.describe, list.add,
list.remove, campaign.request, activity.pagingToken, activity.get, form.submit,
email.sendSample, and asset.email.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

action
lead.create and lead.upsert action. Used when the operation is lead.create and
lead.upsert.
Optional. The value is text.
Allowed values: createOnly, updateOnly, createOrUpdate, createDuplicate. Leave it empty
to omit it.

lookupField
Dedup field for lead.create and lead.upsert. Typical: email, id. Used when the operation
is lead.create and lead.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

input
Official input array of lead maps [{email, firstName, lastName,.}] for
lead.create/upsert, list.add, campaign.request, form.submit. Required for lead.create,
lead.upsert, list.add, campaign.request, and form.submit.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

filterType
lead.get filterType. Typical: email, id, cookies. Required for lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filterValues
Comma-separated values for lead.get filterValues. Required for lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Comma-separated field names for lead.get. Additional REST API names from lead.describe.
Used when the operation is lead.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_id
Static list id path for list.add and list.remove. Required for list.add and list.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

id
Lead id query for list.remove. Used when the operation is list.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Smart campaign id path for campaign.request. Required for campaign.request.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tokens
campaign.request and email.sendSample tokens [{name, value}]. Used when the operation is
campaign.request.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

activityTypeIds
Comma-separated, max 10. Required for activity.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

nextPageToken
Paging token required by activity.get: the first one comes from activity.pagingToken
(sinceDatetime), later ones from the previous page's nextPageToken. Example:
GIYDAOBNGEYS2MBWKQYDAORQGA5DAMBOGAYDAKZQGAYDALBQ. Required for activity.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sinceDatetime
Start datetime for activity.pagingToken (GET /v1/activities/pagingtoken.json); ISO 8601.
The returned nextPageToken feeds activity.get. Example: 2026-11-01T00:00:00Z. Required
for activity.pagingToken.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listId
Restrict activities to a list. Used when the operation is activity.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

leadIds
Up to 30 lead ids for activities. Used when the operation is activity.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

formId
form.submit formId. Required for form.submit.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

programId
form.submit programId. Used when the operation is form.submit.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cookie
Munchkin cookie. Used when the operation is form.submit.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

visitorData
pageURL, queryString, leadClientIpAddress, userAgentString. Used when the operation is
form.submit.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

email_id
Email asset id for email.sendSample and asset.email.get. Required for email.sendSample
and asset.email.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

emailAddress
Sample recipient for email.sendSample. Required for email.sendSample.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

textOnly
email.sendSample textOnly. Used when the operation is email.sendSample.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Transport status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Do not log emails, phones, or secrets.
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
Allowed values: lead.create (Lead Create), lead.upsert (Lead Upsert), lead.get (Lead
Get), lead.describe (Lead Describe), list.add (List Add), list.remove (List Remove),
campaign.request (Campaign Request), activity.pagingToken (Activity PagingToken),
activity.get (Activity Get), form.submit (Form Submit), email.sendSample (Email
SendSample), asset.email.get (Asset Email Get), trigger.listen (Listen (Incoming)).
Default is lead.get.

Access token
Stored as access_token. Marketo Bearer token. Authorization: Bearer only, never query
access_token (removed 2026-08-31). Identity: {identityUrl}/oauth/token
grant_type=client_credentials. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Munchkin id
Stored as munchkin_id. Subscription host prefix for https://{munchkin_id}.mktorest.com.
Required.
Required. The value is text.
Allowed values: text. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Webhook Custom Header Secret
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Marketo-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Marketo-Token).
Optional. The value is text.
Allowed values: text. Default is X-Marketo-Token.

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
