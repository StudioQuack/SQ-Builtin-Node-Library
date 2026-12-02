EMELIA

What this node is for

Official Emelia REST API at https://api.emelia.io. API key in the Authorization header.
Outreach and cold-email: sender reputation and CAN-SPAM/CASL/GDPR consent are the
customer's duty.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the Authorization header.

Calls go to https://api.emelia.io.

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

campaign.create
Create an advanced campaign. The node calls POST
https://api.emelia.io/advanced/campaigns. Required: name. The body also includes
recipients, sequence, sender, and settings when those values are set.

campaign.get
Full config including recipients.lists. The node calls GET
https://api.emelia.io/advanced/campaigns/{campaignId}. Text in braces is filled from the
setting or the input field with that name. Required: campaignId.

campaign.list
List advanced campaigns. The node calls GET https://api.emelia.io/advanced/campaigns.

campaign.start
Start a legacy email campaign (verified path). The node calls POST
https://api.emelia.io/advanced/campaigns/{campaignId}/start. Text in braces is filled
from the setting or the input field with that name. Required: campaignId. The body also
includes _empty when those values are set.

campaign.pause
Pause a legacy email campaign. The node calls POST
https://api.emelia.io/advanced/campaigns/{campaignId}/pause. Text in braces is filled
from the setting or the input field with that name. Required: campaignId. The body also
includes _empty when those values are set.

campaign.delete
Campaign Delete. The node calls DELETE
https://api.emelia.io/advanced/campaigns/{campaignId}. Text in braces is filled from the
setting or the input field with that name. Required: campaignId.

campaign.addContact
Add one contact to advanced vs legacy email campaign. The node calls POST
https://api.emelia.io/advanced/campaign/contacts. Required: campaignId and email. The
body also includes firstName, lastName, phone, and customVariables when those values are
set.

contactList.add
Add one contact to a list (auto-propagates to campaigns using the list). The node calls
POST https://api.emelia.io/lists/list/{listId}/contacts. Text in braces is filled from
the setting or the input field with that name. Required: listId and email. The body also
includes firstName, lastName, phone, linkedinUrlProfile, and companyName when those
values are set. The query string includes updateIfExists.

contactList.list
List lists (page/limit optional envelope). Live probe 2026-08-20: GET /lists is Express
404; GET /lists/list returns JSON 401 without a key. The node calls GET
https://api.emelia.io/lists/list. The query string includes page and limit.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.start (Campaign Start), campaign.pause (Campaign
Pause), campaign.delete (Campaign Delete), campaign.addContact (Campaign AddContact),
contactList.add (ContactList Add), contactList.list (ContactList List), trigger.listen
(Listen (Incoming)). Default is campaign.create.

campaignId
Campaign id for get/start/pause/addContact. Campaign id. Target campaign (field name as
in current POST body). Scope if the create body supports it. Id. Required for
campaign.get, campaign.delete, campaign.start, campaign.pause, and campaign.addContact.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listId
Contact list id for contactList operations. Contacts added to a list used by campaigns
are attached to those campaigns. Required for contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Required for campaign.create (unique per account). Wire field name. Aliases campaignName
and title are accepted.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email. Outreach: only addresses the customer has permission to contact. Required
for campaign.addContact and contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Contact given name. Name. Also accepts human labels like First Name. Used when the
operation is campaign.addContact and contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Contact family name. Used when the operation is campaign.addContact and contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Phone (PII). Minimize. Used when the operation is campaign.addContact and
contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

linkedinUrlProfile
Optional profile URL on contactList.add (provider field linkedinUrlProfile). Customer's
duty to comply with that destination network's terms. This node does not scrape. Used
when the operation is contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

updateIfExists
contactList.add: update a duplicate instead of ignoring it. Used when the operation is
contactList.add.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

page
contactList.list page. Pagination if supported. If set with limit, paginated envelope.
Used when the operation is contactList.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

limit
contactList.list page size. Used when the operation is contactList.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

recipients
campaign.create recipients.lists and excludedLists per current schema. Used when the
operation is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

sequence
campaign.create sequence steps. Do not put purchased lists here. Used when the operation
is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

sender
Request-body parameter sender for operation: campaign.create. Used when the operation is
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

settings
Request-body parameter settings for operation: campaign.create. Used when the operation
is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

_empty
Request-body parameter _empty for operations: campaign.start, campaign.pause. Used when
the operation is campaign.start and campaign.pause.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

customVariables
campaign.addContact customVariables map. Official customVariables. Used when the
operation is campaign.addContact.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

companyName
Request-body parameter companyName for operation: contactList.add. Used when the
operation is contactList.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
Started/paused.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Log ids only, bodies may contain PII.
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
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get),
campaign.list (Campaign List), campaign.start (Campaign Start), campaign.pause (Campaign
Pause), campaign.delete (Campaign Delete), campaign.addContact (Campaign AddContact),
contactList.add (ContactList Add), contactList.list (ContactList List), trigger.listen
(Listen (Incoming)). Default is campaign.list.

Api Key
Stored as api_key. Emelia API key from account settings. Sent as Authorization header
value. Do not put it on the input. This is a secret.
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
