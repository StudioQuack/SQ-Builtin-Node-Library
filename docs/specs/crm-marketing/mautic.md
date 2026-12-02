MAUTIC

What this node is for

Official Mautic 7.x API Platform REST at /api/v2 on the customer instance
(https://devdocs.mautic.org/en/7.1/rest_api/api_v2.html). Bearer oauth_access_token.
instance_host is hostname only (https assumed). CRUD uses /api/v2;
points/DNC/campaign/segment/email-send stay on classic /api (legacy).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{instance_host}/api/v2. Fill the braced name from
the matching setting. Use HTTPS.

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

Operations

contact.create
Create contact. The node calls POST https://{instance_host}/api/v2/contacts. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host and email. The body also includes firstname, lastname, ip,
overwriteWithBlank, and fields when those values are set.

contact.get
Fetch one. The node calls GET https://{instance_host}/api/v2/contacts/{contact_id}. Text
in braces is filled from the setting or the input field with that name. Required:
instance_host and contact_id.

contact.list
Search/page. The node calls GET https://{instance_host}/api/v2/contacts. Text in braces
is filled from the setting or the input field with that name. Required: instance_host.
The query string includes search, start, limit, orderBy, orderByDir, publishedOnly, and
minimal.

contact.update
Partial update (PUT full replace also exists). The node calls PATCH
https://{instance_host}/api/v2/contacts/{contact_id}. Text in braces is filled from the
setting or the input field with that name. Required: instance_host and contact_id. The
body also includes email, firstname, lastname, overwriteWithBlank, and fields when those
values are set.

contact.delete
Delete. The node calls DELETE https://{instance_host}/api/v2/contacts/{contact_id}. Text
in braces is filled from the setting or the input field with that name. Required:
instance_host and contact_id.

contact.points
Adjust points. The node calls POST
https://{instance_host}/api/contacts/{contact_id}/points/{direction}/{delta}. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, contact_id, direction, and delta. The body also includes __omit when
those values are set. This operation uses its own base address, shown above.

contact.dnc
Do-not-contact. The node calls POST
https://{instance_host}/api/contacts/{contact_id}/dnc/{channel}/{action}. Text in braces
is filled from the setting or the input field with that name. Required: instance_host,
contact_id, channel, and action. The body also includes reason and comments when those
values are set. This operation uses its own base address, shown above.

contact.sendEmail
Send marketing email to contact. The node calls POST
https://{instance_host}/api/emails/{email_id}/contact/{contact_id}/send. Text in braces
is filled from the setting or the input field with that name. Required: instance_host,
email_id, and contact_id. The body also includes tokens when those values are set. This
operation uses its own base address, shown above.

company.create
Create company. The node calls POST https://{instance_host}/api/v2/companies. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host and companyname. The body also includes fields when those values are set.

company.get
Fetch company. The node calls GET https://{instance_host}/api/v2/companies/{company_id}.
Text in braces is filled from the setting or the input field with that name. Required:
instance_host and company_id.

company.list
List companies. The node calls GET https://{instance_host}/api/v2/companies. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host. The query string includes search, start, limit, orderBy, and orderByDir.

company.update
Update. The node calls PATCH https://{instance_host}/api/v2/companies/{company_id}. Text
in braces is filled from the setting or the input field with that name. Required:
instance_host and company_id. The body also includes companyname and fields when those
values are set.

company.delete
Delete. The node calls DELETE https://{instance_host}/api/v2/companies/{company_id}.
Text in braces is filled from the setting or the input field with that name. Required:
instance_host and company_id.

companyContact.add
Link. The node calls POST
https://{instance_host}/api/companies/{company_id}/contact/{contact_id}/add. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, company_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

companyContact.remove
Unlink. The node calls POST
https://{instance_host}/api/companies/{company_id}/contact/{contact_id}/remove. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, company_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

campaignContact.add
Add to campaign. The node calls POST
https://{instance_host}/api/campaigns/{campaign_id}/contact/{contact_id}/add. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, campaign_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

campaignContact.remove
Remove. The node calls POST
https://{instance_host}/api/campaigns/{campaign_id}/contact/{contact_id}/remove. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, campaign_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

segmentContact.add
Add to segment. The node calls POST
https://{instance_host}/api/segments/{segment_id}/contact/{contact_id}/add. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, segment_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

segmentContact.remove
Remove. The node calls POST
https://{instance_host}/api/segments/{segment_id}/contact/{contact_id}/remove. Text in
braces is filled from the setting or the input field with that name. Required:
instance_host, segment_id, and contact_id. The body also includes __omit when those
values are set. This operation uses its own base address, shown above.

segmentEmail.send
Send email to its segments. The node calls POST
https://{instance_host}/api/emails/{email_id}/send. Text in braces is filled from the
setting or the input field with that name. Required: instance_host and email_id. The
body also includes tokens when those values are set. This operation uses its own base
address, shown above.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put oauth_access_token here. instance_host may come from
config.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
contact.points (Contact Points), contact.dnc (Contact Dnc), contact.sendEmail (Contact
SendEmail), company.create (Company Create), company.get (Company Get), company.list
(Company List), company.update (Company Update), company.delete (Company Delete),
companyContact.add (CompanyContact Add), companyContact.remove (CompanyContact Remove),
campaignContact.add (CampaignContact Add), campaignContact.remove (CampaignContact
Remove), segmentContact.add (SegmentContact Add), segmentContact.remove (SegmentContact
Remove), segmentEmail.send (SegmentEmail Send), trigger.listen (Listen (Incoming)).
Default is contact.create.

instance_host
Mautic host including scheme. Also config. Example: https://mautic.example.com. All HTTP
operations. Required for contact.create, contact.get, contact.list, contact.update,
contact.delete, contact.points, contact.dnc, contact.sendEmail, company.create,
company.get, company.list, company.update, company.delete, companyContact.add,
companyContact.remove, campaignContact.add, campaignContact.remove, segmentContact.add,
segmentContact.remove, and segmentEmail.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contact_id
Contact id path for get/update/delete/points/dnc/sendEmail/company/campaign/segment ops.
Required for contact.get, contact.update, contact.delete, contact.points, contact.dnc,
contact.sendEmail, companyContact.add, companyContact.remove, campaignContact.add,
campaignContact.remove, segmentContact.add, and segmentContact.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email for contact.create and contact.update. Example: ada@example.com. Required
for contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstname
Contact first name. Official firstname. Used when the operation is contact.create and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastname
Contact last name. Official lastname. Used when the operation is contact.create and
contact.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Extra contact/company fields map escape hatch for create/update. Used when the operation
is contact.create, contact.update, company.create, and company.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

ip
IP for contact.create. Official ip. Used when the operation is contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

overwriteWithBlank
Official overwriteWithBlank on contact create/update. Used when the operation is
contact.create and contact.update.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

search
List search query. Search and commands. Used when the operation is contact.list and
company.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

start
List offset. Offset (default 0). Used when the operation is contact.list and
company.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

limit
List page size. Default ~30. Used when the operation is contact.list and company.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

orderBy
Sort column. Used when the operation is contact.list and company.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

orderByDir
asc and desc. Used when the operation is contact.list and company.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

publishedOnly
Filter. Used when the operation is contact.list.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

minimal
Smaller payload. Used when the operation is contact.list.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

direction
contact.points direction. Required for contact.points.
Optional. The value is text.
Allowed values: plus, minus. Leave it empty to omit it.

delta
Points delta for contact.points. Absolute points; sign via direction. Required for
contact.points.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

channel
DNC channel. Typical: email, sms. email (default) and sms /. Required for contact.dnc.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

action
DNC action. Required for contact.dnc.
Optional. The value is text.
Allowed values: add, remove. Leave it empty to omit it.

reason
DNC reason. 1 unsubscribed, 2 bounced, 3 manual. Used when the operation is contact.dnc.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

comments
DNC comments. Used when the operation is contact.dnc.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_id
Email id path for contact.sendEmail and segmentEmail.send. Required for
contact.sendEmail and segmentEmail.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tokens
Email tokens map for send operations. Token replacements. Replacements. Used when the
operation is contact.sendEmail and segmentEmail.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

company_id
Company id path. Id. Company. Required for company.get, company.update, company.delete,
companyContact.add, and companyContact.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

companyname
Company name for company.create and company.update. Required for company.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id path for campaignContact operations. Required for campaignContact.add and
campaignContact.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

segment_id
Segment id path for segmentContact operations. Required for segmentContact.add and
segmentContact.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

__omit
Placeholder so add/remove POSTs send an empty JSON object. Leave blank. Used by 7
operations, including contact.points, companyContact.add, companyContact.remove, and
campaignContact.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. 401/403/404.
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
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
contact.points (Contact Points), contact.dnc (Contact Dnc), contact.sendEmail (Contact
SendEmail), company.create (Company Create), company.get (Company Get), company.list
(Company List), company.update (Company Update), company.delete (Company Delete),
companyContact.add (CompanyContact Add), companyContact.remove (CompanyContact Remove),
campaignContact.add (CampaignContact Add), campaignContact.remove (CampaignContact
Remove), segmentContact.add (SegmentContact Add), segmentContact.remove (SegmentContact
Remove), segmentEmail.send (SegmentEmail Send), trigger.listen (Listen (Incoming)).
Default is contact.get.

Access token
Stored as oauth_access_token. Mautic OAuth access token. Sent as Authorization: Bearer.
Token URL {origin}/oauth/v2/token. Do not put it on the input. Do not put the token on
the query string. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Instance host
Stored as instance_host. Hostname only (no https://), e.g. mautic.example.com. Required.
HTTPS is assumed.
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
