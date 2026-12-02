GETRESPONSE

What this node is for

Official GetResponse API 3.0 at https://api.getresponse.com/v3. Auth: X-Auth-Token:
api-key (retail). In GetResponse a campaign is a list.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the X-Auth-Token header, with the prefix api-key.

Calls go to https://api.getresponse.com/v3.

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

contact.create
Add contact to a list (202 = queued). The node calls POST
https://api.getresponse.com/v3/contacts. Required: email and campaign. The body also
includes name, dayOfCycle, tags, customFieldValues, and ipAddress when those values are
set.

contact.get
Fetch one contact. The node calls GET
https://api.getresponse.com/v3/contacts/{contactId}. Text in braces is filled from the
setting or the input field with that name. Required: contactId.

contact.list
List/query contacts. The node calls GET https://api.getresponse.com/v3/contacts. The
query string includes page, perPage, and fields.

contact.update
Modify contact (GR uses POST, not PUT). The node calls POST
https://api.getresponse.com/v3/contacts/{contactId}. Text in braces is filled from the
setting or the input field with that name. Required: contactId. The body also includes
name, campaign, tags, and customFieldValues when those values are set.

contact.delete
Remove contact. The node calls DELETE
https://api.getresponse.com/v3/contacts/{contactId}. Text in braces is filled from the
setting or the input field with that name. Required: contactId.

campaign.list
List lists (campaignId). The node calls GET https://api.getresponse.com/v3/campaigns.
The query string includes page and perPage.

newsletter.send
Create/send a newsletter resource. The node calls POST
https://api.getresponse.com/v3/newsletters. Required: name, subject, campaign, content,
fromField, and sendSettings. The body also includes sendOn when those values are set.
Placement: sendOn is placed at sendSettings.sendOn.

tag.add
Attach tag ids on the contact (tags). The node calls POST
https://api.getresponse.com/v3/contacts/{contactId}. Text in braces is filled from the
setting or the input field with that name. Required: contactId and tags.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. campaign is { campaignId } (list token, not the 8-digit UI
number). Do not put apiKey here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
campaign.list (Campaign List), newsletter.send (Newsletter Send), tag.add (Tag Add),
trigger.listen (Listen (Incoming)). Default is contact.create.

contactId
Contact id for get/update/delete/tag.add. Contact id. Id if returned. Required for
contact.get, contact.update, contact.delete, and tag.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email for contact.create. PII. Operator must have consent. Required for
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign
Campaign reference {campaignId} for contact.create and newsletter.send. Required for
contact.create and newsletter.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

name
Display name (contact) or internal newsletter name. Required for newsletter.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Subject line for newsletter.send. Required for newsletter.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

content
newsletter.send content {html, plain}. Official GetResponse content (not a generic
blob). Required for newsletter.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

fromField
Sender for newsletter.send (required): {fromFieldId} from GET /from-fields. Example:
{"fromFieldId":"V"}. Required for newsletter.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tags
Tag ids for contact.create/update or tag.add. Required for tag.add.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

customFieldValues
[{ customFieldId, value[] }] on contact create/update. Used when the operation is
contact.create and contact.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

page
List page for contact.list and campaign.list. Used when the operation is contact.list
and campaign.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

perPage
Page size for list operations. Used when the operation is contact.list and
campaign.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

sendOn
ISO 8601 datetime to schedule newsletter.send, sent as sendSettings.sendOn. Omit to send
immediately. Example: 2026-12-01T09:00:00+0000. Used when the operation is
newsletter.send. On newsletter.send the node places it at sendSettings.sendOn.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sendSettings
Audience for newsletter.send (required by GetResponse): selectedCampaigns,
selectedSegments, selectedContacts, selectedSuppressions, excludedCampaigns,
excludedSegments, timeTravel, perfectTiming. sendOn is merged in. Example:
{"selectedCampaigns":["V"], "timeTravel":"false", "perfectTiming":"false"}. Required for
newsletter.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

dayOfCycle
Request-body parameter dayOfCycle for operation: contact.create. Autoresponder day. Used
when the operation is contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ipAddress
Request-body parameter ipAddress for operation: contact.create. Geo (operator must have
a lawful basis). Used when the operation is contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Query-string parameter fields for operation: contact.list. Used when the operation is
contact.list.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. contact.create often
returns 202 queued. Inbound webhook events ( listen) emit normalized event data on
output.

status
202 means queued, not yet on the list. HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. 202 means queued.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (PII, do not log).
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
campaign.list (Campaign List), newsletter.send (Newsletter Send), tag.add (Tag Add),
trigger.listen (Listen (Incoming)). Default is contact.get.

API key
Stored as apiKey. GetResponse API key. Sent as X-Auth-Token: api-key. Unused keys expire
after 90 days. Do not put it on the input. OAuth Bearer is an alternate official mode;
this node uses api-key (one auth type). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
