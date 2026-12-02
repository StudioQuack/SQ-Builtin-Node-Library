MOOSEND

What this node is for

Official Moosend REST v3 at https://api.moosend.com/v3. Auth is query apikey (Moosend
does not use Authorization). Treat HTTP 200 + Code != 0 as failure (handler still
surfaces data). trigger.listen is ingress, no documented webhook subscribe endpoint on
REST v3 as of 2026-08-20.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key as a query parameter named apikey.

Calls go to https://api.moosend.com.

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

Moosend requires the API key as the apikey query parameter on each call. A single
subscribe call needs the mailing list id in the path and Email in the body. The vendor
response format is json or xml. This node sends the key as that query parameter.

Operations

subscriber.add
Add or update by email. The node calls POST
https://api.moosend.com/v3/subscribers/{list_id}/subscribe.json. Text in braces is
filled from the setting or the input field with that name. Required: list_id and email.
The body also includes HasExternalDoubleOptIn, CustomFields, Tags, name,
has_external_double_opt_in, custom_fields, and tags when those values are set.

subscriber.get
Lookup by email (official "Get subscriber by email address"). The node calls GET
https://api.moosend.com/v3/subscribers/{list_id}/find/{email}.json. Text in braces is
filled from the setting or the input field with that name. Required: list_id and email.

subscriber.unsubscribe
Unsubscribe (keep on suppression per account settings). The node calls POST
https://api.moosend.com/v3/subscribers/{list_id}/unsubscribe.json. Text in braces is
filled from the setting or the input field with that name. Required: list_id and email.

subscriber.remove
Remove from list. The node calls POST
https://api.moosend.com/v3/subscribers/{list_id}/remove.json. Text in braces is filled
from the setting or the input field with that name. Required: list_id and email.

list.create
Create mailing list. The node calls POST https://api.moosend.com/v3/lists/create.json.
Required: name. The body also includes ConfirmationPage, RedirectAfterUnsubscribePage,
Preferences, confirmation_page, and redirect_after_unsubscribe_page when those values
are set.

list.get
List details (WithStatistics query optional). The node calls GET
https://api.moosend.com/v3/lists/{list_id}/details.json. Text in braces is filled from
the setting or the input field with that name. Required: list_id.

campaign.create
Create draft. Official wrapper: POST /campaigns/create.{Format}
(CreatingADraftCampaignRequest). Live KB slug for create-draft currently 404s. The node
calls POST https://api.moosend.com/v3/campaigns/create.json. Required: name, subject,
sender_email, html_content, and mailing_list_id. The body also includes Subject,
SenderEmail, ReplyToEmail, HtmlContent, MailingListID, ConfirmationTo, reply_to_email,
and confirmation_to when those values are set.

campaign.send
Send draft immediately. The node calls POST
https://api.moosend.com/v3/campaigns/{campaign_id}/send.json. Text in braces is filled
from the setting or the input field with that name. Required: campaign_id.

campaign.get
Campaign details. The node calls GET
https://api.moosend.com/v3/campaigns/{campaign_id}/view.json. Text in braces is filled
from the setting or the input field with that name. Required: campaign_id.

trigger.listen
trigger.listen. This operation does not call the vendor. An inbound event arrives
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
Allowed values: subscriber.add, subscriber.get, subscriber.unsubscribe,
subscriber.remove, list.create, list.get, campaign.create, campaign.send, campaign.get,
trigger.listen. Default is subscriber.add.

list_id
Mailing list id for subscriber_ and list.get. Required for subscriber.add,
subscriber.get, subscriber.unsubscribe, subscriber.remove, and list.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Subscriber email for subscriber.add/get/unsubscribe/remove. Required for subscriber.add,
subscriber.get, subscriber.unsubscribe, and subscriber.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Subscriber or list or campaign name (snake_case alias). Required for list.create and
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

has_external_double_opt_in
Consent already collected elsewhere. Does not invent consent. Used when the operation is
subscriber.add.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

custom_fields
"Name=Value" strings. Omitted fields may clear on update. Used when the operation is
subscriber.add.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

tags
Tag strings. Used when the operation is subscriber.add.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

confirmation_page
list.create post-subscribe URL. Used when the operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

redirect_after_unsubscribe_page
list.create unsubscribe redirect. Used when the operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
campaign.create subject line. Body Subject. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sender_email
Verified sender. Body SenderEmail (must be a verified sender). Required for
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reply_to_email
Reply-to. Body ReplyToEmail. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

html_content
Campaign HTML. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

mailing_list_id
Target list GUID for campaign.create. First MailingLists[].MailingListID (wrapper
optional). Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

confirmation_to
Notify email. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id for campaign.send and campaign.get. Required for campaign.send and
campaign.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

HasExternalDoubleOptIn
Request-body parameter HasExternalDoubleOptIn for operation: subscriber.add. Used when
the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CustomFields
Request-body parameter CustomFields for operation: subscriber.add. Used when the
operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Tags
Request-body parameter Tags for operation: subscriber.add. Used when the operation is
subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ConfirmationPage
Request-body parameter ConfirmationPage for operation: list.create. Used when the
operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

RedirectAfterUnsubscribePage
Request-body parameter RedirectAfterUnsubscribePage for operation: list.create. Used
when the operation is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Preferences
Request-body parameter Preferences for operation: list.create. Used when the operation
is list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Subject
Request-body parameter Subject for operation: campaign.create. Used when the operation
is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

SenderEmail
Request-body parameter SenderEmail for operation: campaign.create. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ReplyToEmail
Request-body parameter ReplyToEmail for operation: campaign.create. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

HtmlContent
Request-body parameter HtmlContent for operation: campaign.create. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MailingListID
Request-body parameter MailingListID for operation: campaign.create. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ConfirmationTo
Request-body parameter ConfirmationTo for operation: campaign.create. Used when the
operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: subscriber.add, subscriber.get, subscriber.unsubscribe,
subscriber.remove, list.create, list.get, campaign.create, campaign.send, campaign.get,
trigger.listen. Default is subscriber.add.

API key
Stored as apikey. Account API key. Sent as query apikey= on every request. Never on
INPUT. Never log the query string. Settings, API key. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
