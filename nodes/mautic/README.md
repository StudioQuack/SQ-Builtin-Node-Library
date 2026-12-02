MAUTIC

What this node is for

Use Mautic for REST /api/v2 (7.x API Platform). Bearer oauth_access_token.

How it works

CRUD uses /api/v2; points/DNC/campaign/segment/email-send stay on classic /api (legacy). Enable
API in Mautic. The node sends oauth_access_token on the Authorization header, using the prefix
Bearer. You set the service address on the node. The catalog leaves the host blank or fills it
from settings. Choose the operation in settings, or send operation on the input to override it
for one run. Fill the fields that operation needs. Secrets stay in settings. Do not put them on
the input. The listen operation is different. The node waits for the vendor to call in, and that
callback starts the workflow. Set the webhook key for that mode.

Operations

contact.create
The call is POST /contacts. Required on this operation: instance_host, email. Body fields:
email, firstname, lastname, ip, overwriteWithBlank, fields.

contact.get
The call is GET /contacts/{contact_id}. Required on this operation: instance_host, contact_id.

contact.list
The call is GET /contacts. Required on this operation: instance_host. Query fields: search,
start, limit, orderBy, orderByDir, publishedOnly, minimal.

contact.update
The call is PATCH /contacts/{contact_id}. Required on this operation: instance_host, contact_id.
Body fields: email, firstname, lastname, overwriteWithBlank, fields.

contact.delete
The call is DELETE /contacts/{contact_id}. Required on this operation: instance_host,
contact_id.

contact.points
The call is POST /contacts/{contact_id}/points/{direction}/{delta}. Required on this operation:
instance_host, contact_id, direction, delta. Body fields: __omit.

contact.dnc
The call is POST /contacts/{contact_id}/dnc/{channel}/{action}. Required on this operation:
instance_host, contact_id, channel, action. Body fields: reason, comments.

contact.sendEmail
The call is POST /emails/{email_id}/contact/{contact_id}/send. Required on this operation:
instance_host, email_id, contact_id. Body fields: tokens.

company.create
The call is POST /companies. Required on this operation: instance_host, companyname. Body
fields: companyname, fields.

company.get
The call is GET /companies/{company_id}. Required on this operation: instance_host, company_id.

company.list
The call is GET /companies. Required on this operation: instance_host. Query fields: search,
start, limit, orderBy, orderByDir.

company.update
The call is PATCH /companies/{company_id}. Required on this operation: instance_host,
company_id. Body fields: companyname, fields.

company.delete
The call is DELETE /companies/{company_id}. Required on this operation: instance_host,
company_id.

companyContact.add
The call is POST /companies/{company_id}/contact/{contact_id}/add. Required on this operation:
instance_host, company_id, contact_id. Body fields: __omit.

companyContact.remove
The call is POST /companies/{company_id}/contact/{contact_id}/remove. Required on this
operation: instance_host, company_id, contact_id. Body fields: __omit.

campaignContact.add
The call is POST /campaigns/{campaign_id}/contact/{contact_id}/add. Required on this operation:
instance_host, campaign_id, contact_id. Body fields: __omit.

campaignContact.remove
The call is POST /campaigns/{campaign_id}/contact/{contact_id}/remove. Required on this
operation: instance_host, campaign_id, contact_id. Body fields: __omit.

segmentContact.add
The call is POST /segments/{segment_id}/contact/{contact_id}/add. Required on this operation:
instance_host, segment_id, contact_id. Body fields: __omit.

segmentContact.remove
The call is POST /segments/{segment_id}/contact/{contact_id}/remove. Required on this operation:
instance_host, segment_id, contact_id. Body fields: __omit.

segmentEmail.send
The call is POST /emails/{email_id}/send. Required on this operation: instance_host, email_id.
Body fields: tokens.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put oauth_access_token
here. instance_host may come from settings. Example:
{"operation":"contact.get","contact_id":"1"}.

operation
Overrides settings. EXACT /api verbs including trigger.listen. trigger.listen (:listen role) is
configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas
input port).
Optional. Text. The stored default is contact.create.
Allowed values: text, as described above.

instance_host
Mautic host including scheme. Also settings. Example: https://mautic.example.com. All HTTP
operations.
Optional. Text.
Allowed values: text, as described above.

contact_id
Contact id path for get/update/delete/points/dnc/sendEmail/company/campaign/segment ops.
Optional. Text.
Allowed values: text, as described above.

email
Contact email for contact.create / contact.update. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.

firstname
Contact first name. Official firstname.
Optional. Text.
Allowed values: text, as described above.

lastname
Contact last name. Official lastname.
Optional. Text.
Allowed values: text, as described above.

fields
Extra contact/company fields map escape hatch for create/update.
Optional. An object.
Allowed values: an object, as described above.

ip
IP for contact.create. Official ip.
Optional. Text.
Allowed values: text, as described above.

overwriteWithBlank
Official overwriteWithBlank on contact create/update.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

search
List search query.
Optional. Text.
Allowed values: text, as described above.

start
List offset.
Optional. A number.
Allowed values: a number, as described above.

limit
List page size.
Optional. A number.
Allowed values: a number, as described above.

orderBy
Sort column.
Optional. Text.
Allowed values: text, as described above.

orderByDir
asc / desc.
Optional. Text.
Allowed values: text, as described above.

publishedOnly
Filter.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

minimal
Smaller payload.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

direction
contact.points direction. Accepted values: plus or minus.
Optional. Text.
Allowed values: plus or minus.

delta
Points delta for contact.points.
Optional. Text.
Allowed values: text, as described above.

channel
DNC channel. Typical: email or sms.
Optional. Text.
Allowed values: text, as described above.

action
DNC action. Accepted values: add or remove.
Optional. Text.
Allowed values: add or remove.

reason
DNC reason.
Optional. Text.
Allowed values: text, as described above.

comments
DNC comments.
Optional. Text.
Allowed values: text, as described above.

email_id
Email id path for contact.sendEmail / segmentEmail.send.
Optional. Text.
Allowed values: text, as described above.

tokens
Email tokens map for send operations.
Optional. An object.
Allowed values: an object, as described above.

company_id
Company id path.
Optional. Text.
Allowed values: text, as described above.

companyname
Company name for company.create / company.update.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Campaign id path for campaignContact..
Optional. Text.
Allowed values: text, as described above.

segment_id
Segment id path for segmentContact..
Optional. Text.
Allowed values: text, as described above.

__omit
Placeholder so add/remove POSTs send an empty JSON object. Leave blank.
Optional. Text.
Allowed values: text, as described above.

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
The stored name is operation. Default operation when input.operation is blank. EXACT /api verbs.
Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas
input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is contact.get.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete), contact.points
(Contact Points), contact.dnc (Contact Dnc), contact.sendEmail (Contact SendEmail),
company.create (Company Create), company.get (Company Get), company.list (Company List),
company.update (Company Update), company.delete (Company Delete), companyContact.add
(CompanyContact Add), companyContact.remove (CompanyContact Remove), campaignContact.add
(CampaignContact Add), campaignContact.remove (CampaignContact Remove), segmentContact.add
(SegmentContact Add), segmentContact.remove (SegmentContact Remove), segmentEmail.send
(SegmentEmail Send), trigger.listen (Listen (Incoming)).

Access token
The stored name is oauth_access_token. Mautic OAuth access token (a secret stored on the node).
Sent as Authorization: Bearer. Token URL {origin}/oauth/v2/token. Never log or place on input.
Do not put the token on the query string.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Instance host
The stored name is instance_host. Hostname only (no https://), e.g. mautic.example.com.
Required. HTTPS is assumed.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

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
