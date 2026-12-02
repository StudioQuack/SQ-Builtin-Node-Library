CAMPAIGN MONITOR

What this node is for

Official Campaign Monitor REST API v3.3 at https://api.createsend.com/api/v3.3. HTTP Basic api_key:x (username=API key, password=x).

How it works

Use it for Campaign Monitor REST API v3.3. subscribers, lists, campaigns. Calls go to https://api.createsend.com/api/v3.3. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

subscriber.add
POST /subscribers/{listId}.json. Requires listId. Also sends EmailAddress, Name, MobileNumber, CustomFields, Resubscribe, ConsentToTrack, ConsentToSendSms, and RestartSubscriptionBasedAutoresponders.

subscriber.get
GET /subscribers/{listId}.json. Requires listId and email. Query fields: email.

subscriber.update
PUT /subscribers/{listId}.json. Requires listId and email. Also sends EmailAddress, Name, MobileNumber, CustomFields, ConsentToTrack, and ConsentToSendSms. Query fields: email.

subscriber.unsubscribe
POST /subscribers/{listId}/unsubscribe.json. Requires listId. Also sends EmailAddress.

subscriber.delete
DELETE /subscribers/{listId}.json. Requires listId and email. Query fields: email.

list.create
POST /lists/{clientId}.json. Requires clientId. Also sends Title, UnsubscribeSetting, and ConfirmedOptIn.

list.get
GET /lists/{listId}.json. Requires listId.

campaign.create
POST /campaigns/{clientId}.json. Requires clientId, Name, Subject, FromName, FromEmail, ReplyTo, and HtmlUrl. Also sends ListIDs and SegmentIDs.

campaign.send
POST /campaigns/{campaignId}/send.json. Requires campaignId. Also sends ConfirmationEmail and SendDate.

campaign.unsent
GET /clients/{clientId}/drafts.json. Requires clientId.

transactional.send
POST /transactional/smartEmail/{smartEmailId}/send. Requires smartEmailId. Also sends To, Data, ConsentToTrack, AddRecipientsToList, CC, and BCC.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: subscriber.add, subscriber.get, subscriber.update, subscriber.unsubscribe, subscriber.delete, list.create, list.get, campaign.create, campaign.send, campaign.unsent, transactional.send, trigger.listen.
Optional.
Allowed values: text.

listId
Subscriber list id (path). Required for subscriber. and list.get.
Optional on the form. Required for subscriber.add, subscriber.get, subscriber.update, subscriber.unsubscribe, subscriber.delete, and list.get.
Allowed values: text.

clientId
Client/tenant id for list.create, campaign.create, campaign.unsent.
Optional on the form. Required for list.create, campaign.create, and campaign.unsent.
Allowed values: text.

email
Query email= for get/update/delete. URL-encoded by the engine.
Optional on the form. Required for subscriber.get, subscriber.update, and subscriber.delete.
Allowed values: text.

EmailAddress
Subscriber email in JSON bodies. Minimize: this address only.
Optional.
Also sent on subscriber.add, subscriber.update, and subscriber.unsubscribe.
Allowed values: text.

Name
Display name: subscriber name on subscriber.add/update, campaign name on campaign.create (required there, unique per client). Example: November Newsletter.
Optional on the form. Required for campaign.create.
Also sent on subscriber.add, subscriber.update, and campaign.create.
Allowed values: text.

ConsentToTrack
Yes, No, Unchanged. Customer's consent duty; recommended on add/update/send.
Optional.
Also sent on subscriber.add, subscriber.update, and transactional.send.
Allowed values: text.

Resubscribe
Re-add a previously unsubscribed person. Do not default true.
Optional.
Also sent on subscriber.add.
Allowed values: true or false.

campaignId
Draft campaign id for campaign.send.
Optional on the form. Required for campaign.send.
Allowed values: text.

smartEmailId
Smart transactional email id. Classic send is POST /transactional/classicEmail/send (not this verb).
Optional on the form. Required for transactional.send.
Allowed values: text.

To
Transactional recipients (strings). Consented addresses only.
Optional.
Also sent on transactional.send.
Allowed values: an object.

Data
Smart-email merge variables. Minimize PII.
Optional.
Also sent on transactional.send.
Allowed values: an object.

ConfirmationEmail
campaign.send confirmation recipient.
Optional.
Also sent on campaign.send.
Allowed values: text.

SendDate
Immediately or YYYY-MM-DD HH:MM.
Optional.
Also sent on campaign.send.
Allowed values: text.

Title
list.create name.
Optional.
Also sent on list.create.
Allowed values: text.

UnsubscribeSetting
AllClientLists (recommended) or OnlyThisList.
Optional.
Also sent on list.create.
Allowed values: text.

MobileNumber
MobileNumber goes in the request body for subscriber.add, subscriber.update.
Optional.
Also sent on subscriber.add and subscriber.update.
Allowed values: text.

CustomFields
CustomFields goes in the request body for subscriber.add, subscriber.update.
Optional.
Also sent on subscriber.add and subscriber.update.
Allowed values: text.

ConsentToSendSms
ConsentToSendSms goes in the request body for subscriber.add, subscriber.update.
Optional.
Also sent on subscriber.add and subscriber.update.
Allowed values: text.

RestartSubscriptionBasedAutoresponders
RestartSubscriptionBasedAutoresponders goes in the request body for subscriber.add.
Optional.
Also sent on subscriber.add.
Allowed values: text.

ConfirmedOptIn
ConfirmedOptIn goes in the request body for list.create.
Optional.
Also sent on list.create.
Allowed values: text.

Subject
Campaign subject line; required by campaign.create. Example: Our November update.
Optional on the form. Required for campaign.create.
Allowed values: text.

FromName
Sender display name; required by campaign.create. Example: Acme Marketing.
Optional on the form. Required for campaign.create.
Allowed values: text.

FromEmail
Sender email address (must be a verified sender domain); required by campaign.create. Example: news@example.com.
Optional on the form. Required for campaign.create.
Allowed values: text.

ReplyTo
Reply-to email address; required by campaign.create. Example: reply@example.com.
Optional on the form. Required for campaign.create.
Allowed values: text.

HtmlUrl
Public URL Campaign Monitor imports the campaign HTML from; required by campaign.create. Example: https://example.com/newsletter.html.
Optional on the form. Required for campaign.create.
Allowed values: text.

ListIDs
List IDs the campaign is sent to on campaign.create. campaign.create needs ListIDs or SegmentIDs (at least one). Example: ["a58ee1d3039b8bec838e6d1482a8a965"].
Optional.
Also sent on campaign.create.
Allowed values: a list.

SegmentIDs
Segment IDs the campaign is sent to on campaign.create; alternative to (or combined with) ListIDs. Example: ["9b1d4b1a1e8a4b3c8f0a2c7d5e6f7a8b"].
Optional.
Also sent on campaign.create.
Allowed values: a list.

AddRecipientsToList
AddRecipientsToList goes in the request body for transactional.send.
Optional.
Also sent on transactional.send.
Allowed values: text.

CC
CC goes in the request body for transactional.send.
Optional.
Also sent on transactional.send.
Allowed values: text.

BCC
BCC goes in the request body for transactional.send.
Optional.
Also sent on transactional.send.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Log ids only. bodies may contain PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: subscriber.add, subscriber.get, subscriber.update, subscriber.unsubscribe, subscriber.delete, list.create, list.get, campaign.create, campaign.send, campaign.unsent, transactional.send, trigger.listen.
Required.
Default: subscriber.add.
Allowed values: subscriber.add:Subscriber Add, subscriber.get:Subscriber Get, subscriber.update:Subscriber Update, subscriber.unsubscribe:Subscriber Unsubscribe, subscriber.delete:Subscriber Delete, list.create:List Create, list.get:List Get, campaign.create:Campaign Create, campaign.send:Campaign Send, campaign.unsent:Campaign Unsent, transactional.send:Transactional Send, trigger.listen:Listen (Incoming):listen.

Api Key
Campaign Monitor API key, sent as the HTTP Basic username with an empty password (Campaign Monitor ignores the password). Never log or place on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Clientid
Campaign Monitor client (tenant) id. Path {clientId} for list.create, campaign.create, campaign.unsent. Also accepted on INPUT.
Optional.
Allowed values: text.

Listid
Default list id for subscriber ops when INPUT listId is blank.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
