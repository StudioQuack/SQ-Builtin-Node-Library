GETRESPONSE

What this node is for
This node uses the official GetResponse API 3.0 at https://api.getresponse.com/v3. Auth:
X-Auth-Token: api-key (retail). GetResponse API 3.0 . contacts, lists, newsletters.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.getresponse.com/v3. The node sends API key in the X-Auth-Token header, after
api-key. A successful call returns status ok, the HTTP status, and the provider body in data.
Listen or trigger operations wait for an incoming event instead of calling out. The vendor sends
the key in X-Auth-Token with the prefix api-key, which matches this node. Unused keys expire
after 90 days. Retail calls use https://api.getresponse.com/v3.

Operations

contact.create
Contact Create. The node sends POST /contacts. Required: email, campaign.

contact.get
Contact Get. The node sends GET /contacts/contactId. Required: contactId.

contact.list
Contact List. The node sends GET /contacts. No extra field is required.

contact.update
Contact Update. The node sends POST /contacts/contactId. Required: contactId.

contact.delete
Contact Delete. The node sends DELETE /contacts/contactId. Required: contactId.

campaign.list
Campaign List. The node sends GET /campaigns. No extra field is required.

newsletter.send
Newsletter Send. The node sends POST /newsletters. Required: name, subject, campaign, content,
fromField, sendSettings.

tag.add
Tag Add. The node sends POST /contacts/contactId. Required: contactId, tags.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: 'contact.create', 'contact.get',
'contact.list', 'contact.update', 'contact.delete', 'campaign.list', 'newsletter.send',
'tag.add', 'trigger.listen'.
Optional. Text.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete), campaign.list
(Campaign List), newsletter.send (Newsletter Send), tag.add (Tag Add), trigger.listen (Listen
(Incoming)).

contactId
Contact id for get/update/delete/tag.add. Required for contact.get, contact.update,
contact.delete, tag.add.
Optional. Text.

email
Contact email for contact.create. PII. Operator must have consent. Required for contact.create.
Optional. Text.

campaign
Campaign reference {campaignId} for contact.create / newsletter.send. Required for
contact.create, newsletter.send.
Optional. An object.

name
Display name (contact) or internal newsletter name. Required for newsletter.send.
Optional. Text.

subject
Subject line for newsletter.send. Required for newsletter.send.
Optional. Text.

content
newsletter.send content {html, plain}. Official GetResponse content (not a generic blob).
Required for newsletter.send.
Optional. An object.

fromField
Sender for newsletter.send (required): {fromFieldId} from GET /from-fields. Example:
{"fromFieldId":"V"}. Required for newsletter.send.
Optional. An object.

tags
Tag ids for contact.create/update or tag.add. Required for tag.add.
Optional. A list.

customFieldValues
[{ customFieldId, value[] }] on contact create/update. Used by contact.create, contact.update.
Optional. A list.

page
List page for contact.list / campaign.list. Used by contact.list, campaign.list.
Optional. A number.

perPage
Page size for list operations. Used by contact.list, campaign.list.
Optional. A number.

sendOn
ISO 8601 datetime to schedule newsletter.send, sent as sendSettings.sendOn. Omit to send
immediately. Example: 2026-12-01T09:00:00+0000. Used by newsletter.send.
Optional. Text.

sendSettings
Audience for newsletter.send (required by GetResponse): selectedCampaigns, selectedSegments,
selectedContacts, selectedSuppressions, excludedCampaigns, excludedSegments, timeTravel,
perfectTiming. sendOn is merged in. Example:
{"selectedCampaigns":["V"],"timeTravel":"false","perfectTiming":"false"}. Required for
newsletter.send.
Optional. An object.

dayOfCycle
Sent with the call as dayOfCycle. Used by contact.create.
Optional. Text.

ipAddress
Sent with the call as ipAddress. Used by contact.create.
Optional. Text.

fields
Sent with the call as fields. Used by contact.list.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx (including 202).
Optional. Text.

http_status
Upstream status code. 202 means queued.
Optional. A number.

data
Provider JSON (PII . do not log).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: contact.create, contact.get,
contact.list, contact.update, contact.delete, campaign.list, newsletter.send, tag.add,
trigger.listen.
Required. A choice.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete), campaign.list
(Campaign List), newsletter.send (Newsletter Send), tag.add (Tag Add), trigger.listen (Listen
(Incoming)).

API key
GetResponse API key (StudioQuack secret). Sent as X-Auth-Token: api-key . Unused keys expire
after 90 days. Never log or place on INPUT. OAuth Bearer is an alternate official mode; this
node uses api-key (one auth type). Store this as a secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
