CAMPAIGN MONITOR

What this node is for

Official Campaign Monitor REST API v3.3 at https://api.createsend.com/api/v3.3. HTTP
Basic api_key:x (username=API key, password=x). JSON paths only.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key as the username for HTTP basic authentication.

Calls go to https://api.createsend.com/api/v3.3.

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

subscriber.add
Add or update one subscriber on a list. The node calls POST
https://api.createsend.com/api/v3.3/subscribers/{listId}.json. Text in braces is filled
from the setting or the input field with that name. Required: listId. The body also
includes EmailAddress, Name, MobileNumber, CustomFields, Resubscribe, ConsentToTrack,
ConsentToSendSms, and RestartSubscriptionBasedAutoresponders when those values are set.

subscriber.get
Fetch one subscriber. The node calls GET
https://api.createsend.com/api/v3.3/subscribers/{listId}.json. Text in braces is filled
from the setting or the input field with that name. Required: listId and email. The
query string includes email.

subscriber.update
Update name/fields/consent. The node calls PUT
https://api.createsend.com/api/v3.3/subscribers/{listId}.json. Text in braces is filled
from the setting or the input field with that name. Required: listId and email. The body
also includes EmailAddress, Name, MobileNumber, CustomFields, ConsentToTrack, and
ConsentToSendSms when those values are set. The query string includes email.

subscriber.unsubscribe
Unsubscribe from the list. The node calls POST
https://api.createsend.com/api/v3.3/subscribers/{listId}/unsubscribe.json. Text in
braces is filled from the setting or the input field with that name. Required: listId.
The body also includes EmailAddress when those values are set.

subscriber.delete
Delete from the list. The node calls DELETE
https://api.createsend.com/api/v3.3/subscribers/{listId}.json. Text in braces is filled
from the setting or the input field with that name. Required: listId and email. The
query string includes email.

list.create
Create a list under a client. The node calls POST
https://api.createsend.com/api/v3.3/lists/{clientId}.json. Text in braces is filled from
the setting or the input field with that name. Required: clientId. The body also
includes Title, UnsubscribeSetting, and ConfirmedOptIn when those values are set.

list.get
List summary. The node calls GET
https://api.createsend.com/api/v3.3/lists/{listId}.json. Text in braces is filled from
the setting or the input field with that name. Required: listId.

campaign.create
Create a draft campaign from HTML/template. The node calls POST
https://api.createsend.com/api/v3.3/campaigns/{clientId}.json. Text in braces is filled
from the setting or the input field with that name. Required: clientId, Name, Subject,
FromName, FromEmail, ReplyTo, and HtmlUrl. The body also includes ListIDs and SegmentIDs
when those values are set.

campaign.send
Send or schedule a draft. The node calls POST
https://api.createsend.com/api/v3.3/campaigns/{campaignId}/send.json. Text in braces is
filled from the setting or the input field with that name. Required: campaignId. The
body also includes ConfirmationEmail and SendDate when those values are set.

campaign.unsent
List unsent (draft) campaigns. The node calls GET
https://api.createsend.com/api/v3.3/clients/{clientId}/drafts.json. Text in braces is
filled from the setting or the input field with that name. Required: clientId.

transactional.send
Transactional send (JSON-only family). The node calls POST
https://api.createsend.com/api/v3.3/transactional/smartEmail/{smartEmailId}/send. Text
in braces is filled from the setting or the input field with that name. Required:
smartEmailId. The body also includes To, Data, ConsentToTrack, AddRecipientsToList, CC,
and BCC when those values are set.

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
Allowed values: subscriber.add (Subscriber Add), subscriber.get (Subscriber Get),
subscriber.update (Subscriber Update), subscriber.unsubscribe (Subscriber Unsubscribe),
subscriber.delete (Subscriber Delete), list.create (List Create), list.get (List Get),
campaign.create (Campaign Create), campaign.send (Campaign Send), campaign.unsent
(Campaign Unsent), transactional.send (Transactional Send), trigger.listen (Listen
(Incoming)). Default is subscriber.add.

listId
Subscriber list id (path). Required for subscriber operations and list.get. Required for
subscriber.add, subscriber.get, subscriber.update, subscriber.unsubscribe,
subscriber.delete, and list.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

clientId
Client/tenant id for list.create, campaign.create, campaign.unsent. Required for
list.create, campaign.create, and campaign.unsent.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Query email= for get/update/delete. URL-encoded by the engine. Required for
subscriber.get, subscriber.update, and subscriber.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

EmailAddress
Subscriber email in JSON bodies. Minimize: this address only. Used when the operation is
subscriber.add, subscriber.update, and subscriber.unsubscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Name
Display name: subscriber name on subscriber.add/update, campaign name on campaign.create
(required there, unique per client). Example: November Newsletter. Required for
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ConsentToTrack
Yes, No, Unchanged. Customer's consent duty; recommended on add/update/send. Used when
the operation is subscriber.add, subscriber.update, and transactional.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Resubscribe
Re-add a previously unsubscribed person. Do not default true. Used when the operation is
subscriber.add.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

campaignId
Draft campaign id for campaign.send. Draft campaign id. New id. Required for
campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

smartEmailId
Smart transactional email id. Classic send is POST /transactional/classicEmail/send (not
this verb). Required for transactional.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

To
Transactional recipients (strings). Consented addresses only. Used when the operation is
transactional.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Data
Smart-email merge variables. Minimize PII. Used when the operation is
transactional.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

ConfirmationEmail
campaign.send confirmation recipient. Used when the operation is campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

SendDate
Immediately or YYYY-MM-DD HH:MM. Used when the operation is campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Title
list.create name. Used when the operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

UnsubscribeSetting
AllClientLists (recommended) or OnlyThisList. Used when the operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MobileNumber
Request-body parameter MobileNumber for operations: subscriber.add, subscriber.update.
Used when the operation is subscriber.add and subscriber.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CustomFields
Request-body parameter CustomFields for operations: subscriber.add, subscriber.update.
Used when the operation is subscriber.add and subscriber.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ConsentToSendSms
Request-body parameter ConsentToSendSms for operations: subscriber.add,
subscriber.update. Used when the operation is subscriber.add and subscriber.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

RestartSubscriptionBasedAutoresponders
Request-body parameter RestartSubscriptionBasedAutoresponders for operation:
subscriber.add. Used when the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ConfirmedOptIn
Request-body parameter ConfirmedOptIn for operation: list.create. Used when the
operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Subject
Campaign subject line; required by campaign.create. Example: Our November update.
Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

FromName
Sender display name; required by campaign.create. Example: Acme Marketing. Required for
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

FromEmail
Sender email address (must be a verified sender domain); required by campaign.create.
Example: news@example.com. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ReplyTo
Reply-to email address; required by campaign.create. Example: reply@example.com.
Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

HtmlUrl
Public URL Campaign Monitor imports the campaign HTML from; required by campaign.create.
Example: https://example.com/newsletter.html. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ListIDs
List IDs the campaign is sent to on campaign.create. campaign.create needs ListIDs or
SegmentIDs (at least one). Example: ["a58ee1d3039b8bec838e6d1482a8a965"]. Used when the
operation is campaign.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

SegmentIDs
Segment IDs the campaign is sent to on campaign.create; alternative to (or combined
with) ListIDs. Example: ["9b1d4b1a1e8a4b3c8f0a2c7d5e6f7a8b"]. Used when the operation is
campaign.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

AddRecipientsToList
Request-body parameter AddRecipientsToList for operation: transactional.send. Used when
the operation is transactional.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CC
Request-body parameter CC for operation: transactional.send. Used when the operation is
transactional.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BCC
Request-body parameter BCC for operation: transactional.send. Used when the operation is
transactional.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
Value for this call.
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
Allowed values: subscriber.add (Subscriber Add), subscriber.get (Subscriber Get),
subscriber.update (Subscriber Update), subscriber.unsubscribe (Subscriber Unsubscribe),
subscriber.delete (Subscriber Delete), list.create (List Create), list.get (List Get),
campaign.create (Campaign Create), campaign.send (Campaign Send), campaign.unsent
(Campaign Unsent), transactional.send (Transactional Send), trigger.listen (Listen
(Incoming)). Default is subscriber.add.

Api Key
Stored as api_key. Campaign Monitor API key, sent as the HTTP Basic username with an
empty password (Campaign Monitor ignores the password). Do not put it on the input. This
is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Clientid
Campaign Monitor client (tenant) id. Path {clientId} for list.create, campaign.create,
campaign.unsent. Also accepted on INPUT.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Listid
Default list id for subscriber ops when INPUT listId is blank.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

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
