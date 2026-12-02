MARKETO

What this node is for

Use Marketo for Adobe Marketo Engage REST, leads, lists, campaigns, assets. Authorization Bearer
access_token only, query access_token dies 2026-08-31.

How it works

Customer supplies the token or runs 2-legged Identity outside this node. Leads are PII. The node
sends access_token on the Authorization header, using the prefix Bearer. You set the service
address on the node. The catalog leaves the host blank or fills it from settings. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input. The listen
operation is different. The node waits for the vendor to call in, and that callback starts the
workflow. Set the webhook key for that mode.

Operations

lead.create
The call is POST /v1/leads.json. Required on this operation: munchkin_id, input. Body fields:
action, lookupField, input.

lead.upsert
The call is POST /v1/leads.json. Required on this operation: munchkin_id, input. Body fields:
action, lookupField, input.

lead.get
The call is GET /v1/leads.json. Required on this operation: munchkin_id, filterType,
filterValues. Query fields: filterType, filterValues, fields.

lead.describe
The call is GET /v1/leads/describe.json. Required on this operation: munchkin_id.

list.add
The call is POST /v1/lists/{list_id}/leads.json. Required on this operation: munchkin_id,
list_id, input. Body fields: input.

list.remove
The call is DELETE /v1/lists/{list_id}/leads.json. Required on this operation: munchkin_id,
list_id. Query fields: id.

campaign.request
The call is POST /v1/campaigns/{campaign_id}/trigger.json. Required on this operation:
munchkin_id, campaign_id, input. Body fields: input, tokens.

activity.pagingToken
The call is GET /v1/activities/pagingtoken.json. Required on this operation: munchkin_id,
sinceDatetime. Query fields: sinceDatetime.

activity.get
The call is GET /v1/activities.json. Required on this operation: munchkin_id, nextPageToken,
activityTypeIds. Query fields: activityTypeIds, nextPageToken, listId, leadIds.

form.submit
The call is POST /v1/leads/submitForm.json. Required on this operation: munchkin_id, formId,
input. Body fields: formId, input, programId, cookie, visitorData.

email.sendSample
The call is POST /asset/v1/email/{email_id}/sendSample.json. Required on this operation:
munchkin_id, email_id, emailAddress. Body fields: emailAddress, textOnly.

asset.email.get
The call is GET /asset/v1/email/{email_id}.json. Required on this operation: munchkin_id,
email_id.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Lead
writes use body input[] plus action/lookupField. Example: {"operation":"lead.describe"}.

operation
Overrides settings. EXACT REST verbs including trigger.listen. trigger.listen (:listen role) is
configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas
input port).
Optional. Text. The stored default is lead.create.
Allowed values: text, as described above.

munchkin_id
Munchkin id interpolated into the host. Also settings. Example: 123-ABC-456. All HTTP
operations.
Optional. Text.
Allowed values: text, as described above.

action
lead.create / lead.upsert action. Accepted values: createOnly or updateOnly or createOrUpdate or
createDuplicate.
Optional. Text.
Allowed values: createOnly or updateOnly or createOrUpdate or createDuplicate.

lookupField
Dedup field for lead.create / lead.upsert. Typical: email or id.
Optional. Text.
Allowed values: text, as described above.

input
Official input array of lead maps [{email, firstName, lastName, …}] for lead.create/upsert,
list.add, campaign.request, form.submit.
Optional. A list.
Allowed values: a list, as described above.

filterType
lead.get filterType. Typical: email or id or cookies.
Optional. Text.
Allowed values: text, as described above.

filterValues
Comma-separated values for lead.get filterValues.
Optional. Text.
Allowed values: text, as described above.

fields
Comma-separated field names for lead.get.
Optional. Text.
Allowed values: text, as described above.

list_id
Static list id path for list.add / list.remove.
Optional. Text.
Allowed values: text, as described above.

id
Lead id query for list.remove.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Smart campaign id path for campaign.request.
Optional. Text.
Allowed values: text, as described above.

tokens
campaign.request / email.sendSample tokens [{name, value}].
Optional. A list.
Allowed values: a list, as described above.

activityTypeIds
Comma-separated, max 10.
Optional. Text.
Allowed values: text, as described above.

nextPageToken
Paging token required by activity.get: the first one comes from activity.pagingToken
(sinceDatetime), later ones from the previous page's nextPageToken. Example:
GIYDAOBNGEYS2MBWKQYDAORQGA5DAMBOGAYDAKZQGAYDALBQ.
Optional. Text.
Allowed values: text, as described above.

sinceDatetime
Start datetime for activity.pagingToken (GET /v1/activities/pagingtoken.json); ISO 8601. The
returned nextPageToken feeds activity.get. Example: 2026-11-01T00:00:00Z.
Optional. Text.
Allowed values: text, as described above.

listId
Restrict activities to a list.
Optional. Text.
Allowed values: text, as described above.

leadIds
Up to 30 lead ids for activities.
Optional. Text.
Allowed values: text, as described above.

formId
form.submit formId.
Optional. A number.
Allowed values: a number, as described above.

programId
form.submit programId.
Optional. A number.
Allowed values: a number, as described above.

cookie
Munchkin cookie.
Optional. Text.
Allowed values: text, as described above.

visitorData
pageURL, queryString, leadClientIpAddress, userAgentString.
Optional. An object.
Allowed values: an object, as described above.

email_id
Email asset id for email.sendSample / asset.email.get.
Optional. Text.
Allowed values: text, as described above.

emailAddress
Sample recipient for email.sendSample.
Optional. Text.
Allowed values: text, as described above.

textOnly
email.sendSample textOnly.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Do not log emails, phones, or secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. EXACT REST verbs.
Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key) and provider
verification fields (webhook_secret, webhook_header_name), blocks the canvas input port, and
starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is lead.get.
Allowed values: lead.create (Lead Create), lead.upsert (Lead Upsert), lead.get (Lead Get),
lead.describe (Lead Describe), list.add (List Add), list.remove (List Remove), campaign.request
(Campaign Request), activity.pagingToken (Activity PagingToken), activity.get (Activity Get),
form.submit (Form Submit), email.sendSample (Email SendSample), asset.email.get (Asset Email
Get), trigger.listen (Listen (Incoming)).

Access token
The stored name is access_token. Marketo Bearer token (a secret stored on the node).
Authorization: Bearer only, never query access_token (removed 2026-08-31). Identity:
{identityUrl}/oauth/token grant_type=client_credentials. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Munchkin id
The stored name is munchkin_id. Subscription host prefix for https://{munchkin_id}.mktorest.com.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Node-scoped API Key binding (the webhook key) routing
inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/apiKey) or
X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

Webhook Custom Header Secret
The stored name is webhook_secret. Provider webhook secret verified in constant time against
inbound header X-Marketo-Token. Never logged.
Optional. A secret.
Allowed values: a secret, as described above.
The form shows this when the operation is trigger.listen. This is a secret. Keep it in settings.
Do not send it on the input, and do not expect it in the output.

Webhook Auth Header Name
The stored name is webhook_header_name. HTTP header name carrying the provider webhook secret
(default: X-Marketo-Token).
Optional. Text. The stored default is X-Marketo-Token.
Allowed values: text, as described above.
The form shows this when the operation is trigger.listen.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
