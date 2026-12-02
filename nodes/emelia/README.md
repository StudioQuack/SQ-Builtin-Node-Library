EMELIA

What this node is for
This node uses the official Emelia REST API at https://api.emelia.io. API key in the
Authorization header. Emelia REST API . outreach campaigns and contact lists.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.emelia.io.
The node sends Api Key in the Authorization header. A successful call returns status ok, the
HTTP status, and the provider body in data. Listen or trigger operations wait for an incoming
event instead of calling out. The Emelia page uses https://api.emelia.io, JSON, and the API key
in the Authorization header, which matches this node.

Operations

campaign.create
Campaign Create. The node sends POST /advanced/campaigns. Required: name.

campaign.get
Campaign Get. The node sends GET /advanced/campaigns/campaignId. Required: campaignId.

campaign.list
Campaign List. The node sends GET /advanced/campaigns. No extra field is required.

campaign.start
Campaign Start. The node sends POST /advanced/campaigns/campaignId/start. Required: campaignId.

campaign.pause
Campaign Pause. The node sends POST /advanced/campaigns/campaignId/pause. Required: campaignId.

campaign.delete
Campaign Delete. The node sends DELETE /advanced/campaigns/campaignId. Required: campaignId.

campaign.addContact
Campaign AddContact. The node sends POST /advanced/campaign/contacts. Required: campaignId,
email.

contactList.add
ContactList Add. The node sends POST /lists/list/listId/contacts. Required: listId, email.

contactList.list
ContactList List. The node sends GET /lists/list. No extra field is required.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: campaign.create, campaign.get,
campaign.list, campaign.start, campaign.pause, campaign.delete, campaign.addContact,
contactList.add, contactList.list, trigger.listen.
Optional. Text.
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get), campaign.list
(Campaign List), campaign.start (Campaign Start), campaign.pause (Campaign Pause),
campaign.delete (Campaign Delete), campaign.addContact (Campaign AddContact), contactList.add
(ContactList Add), contactList.list (ContactList List), trigger.listen (Listen (Incoming)).

campaignId
Campaign id for get/start/pause/addContact. Required for campaign.get, campaign.delete,
campaign.start, campaign.pause, campaign.addContact.
Optional. Text.

listId
Contact list id for contactList.any . Contacts added to a list used by campaigns are attached to
those campaigns. Required for contactList.add.
Optional. Text.

name
Required for campaign.create (unique per account). Wire field name. Aliases campaignName / title
are accepted. Required for campaign.create.
Optional. Text.

email
Contact email. Outreach: only addresses the customer has permission to contact. Required for
campaign.addContact, contactList.add.
Optional. Text.

firstName
Contact given name. Used by campaign.addContact, contactList.add.
Optional. Text.

lastName
Contact family name. Used by campaign.addContact, contactList.add.
Optional. Text.

phone
Phone (PII). Minimize. Used by campaign.addContact, contactList.add.
Optional. Text.

linkedinUrlProfile
Optional profile URL on contactList.add (provider field linkedinUrlProfile). Customer's duty to
comply with that destination network's terms. This node does not scrape. Used by
contactList.add.
Optional. Text.

updateIfExists
contactList.add: update a duplicate instead of ignoring it. Used by contactList.add.
Optional. Yes or no.

page
contactList.list page. Used by contactList.list.
Optional. A number.

limit
contactList.list page size. Used by contactList.list.
Optional. A number.

recipients
campaign.create recipients.lists / excludedLists per current schema. Used by campaign.create.
Optional. An object.

sequence
campaign.create sequence steps. Do not put purchased lists here. Used by campaign.create.
Optional. An object.

sender
Sent with the call as sender. Used by campaign.create.
Optional. Text.

settings
Sent with the call as settings. Used by campaign.create.
Optional. An object.

_empty
Sent with the call as empty. Used by campaign.start, campaign.pause.
Optional. Text.

customVariables
campaign.addContact customVariables map. Official customVariables. Used by campaign.addContact.
Optional. An object.

companyName
Sent with the call as companyName. Used by contactList.add.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON. Log ids only . bodies may contain PII.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: campaign.create, campaign.get,
campaign.list, campaign.start, campaign.pause, campaign.delete, campaign.addContact,
contactList.add, contactList.list, trigger.listen.
Required. A choice.
Allowed values: campaign.create (Campaign Create), campaign.get (Campaign Get), campaign.list
(Campaign List), campaign.start (Campaign Start), campaign.pause (Campaign Pause),
campaign.delete (Campaign Delete), campaign.addContact (Campaign AddContact), contactList.add
(ContactList Add), contactList.list (ContactList List), trigger.listen (Listen (Incoming)).

Api Key
Emelia API key from account settings. Sent as Authorization header value. Never log or place on
INPUT. Store this as a secret. Do not send it on the input.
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
