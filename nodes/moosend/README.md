MOOSEND

What this node is for

Use Moosend for REST v3, lists, subscribers, campaigns. Treat HTTP 200 + Code != 0 as failure
(handler still surfaces data).

How it works

Customer owns the Moosend account. Operator must have consent (CAN-SPAM/CASL/GDPR). The node
sends apikey as a query parameter. Calls go to https://api.moosend.com. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input. The listen operation is
different. The node waits for the vendor to call in, and that callback starts the workflow. Set
the webhook key for that mode.

Operations

subscriber.add
The call is POST /v3/subscribers/{list_id}/subscribe.json. Required on this operation: list_id,
email. Body fields: HasExternalDoubleOptIn, CustomFields, Tags, email, name,
has_external_double_opt_in, custom_fields, tags.

subscriber.get
The call is GET /v3/subscribers/{list_id}/find/{email}.json. Required on this operation:
list_id, email.

subscriber.unsubscribe
The call is POST /v3/subscribers/{list_id}/unsubscribe.json. Required on this operation:
list_id, email. Body fields: email.

subscriber.remove
The call is POST /v3/subscribers/{list_id}/remove.json. Required on this operation: list_id,
email. Body fields: email.

list.create
The call is POST /v3/lists/create.json. Required on this operation: name. Body fields:
ConfirmationPage, RedirectAfterUnsubscribePage, Preferences, name, confirmation_page,
redirect_after_unsubscribe_page.

list.get
The call is GET /v3/lists/{list_id}/details.json. Required on this operation: list_id.

campaign.create
The call is POST /v3/campaigns/create.json. Required on this operation: name, subject,
sender_email, html_content, mailing_list_id. Body fields: Subject, SenderEmail, ReplyToEmail,
HtmlContent, MailingListID, ConfirmationTo, name, subject, sender_email, reply_to_email,
html_content, mailing_list_id, confirmation_to.

campaign.send
The call is POST /v3/campaigns/{campaign_id}/send.json. Required on this operation: campaign_id.

campaign.get
The call is GET /v3/campaigns/{campaign_id}/view.json. Required on this operation: campaign_id.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: subscriber.add or subscriber.get
or subscriber.unsubscribe or subscriber.remove or list.create or list.get or campaign.create or
campaign.send or campaign.get or trigger.listen.
Optional. Text. The stored default is subscriber.add.
Allowed values: subscriber.

list_id
Mailing list id for subscriber_ and list.get.
Optional. Text.
Allowed values: text, as described above.

email
Subscriber email for subscriber.add/get/unsubscribe/remove.
Optional. Text.
Allowed values: text, as described above.

name
Subscriber or list or campaign name (snake_case alias).
Optional. Text.
Allowed values: text, as described above.

has_external_double_opt_in
Consent already collected elsewhere. Does not invent consent.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

custom_fields
"Name=Value" strings. Omitted fields may clear on update.
Optional. A list.
Allowed values: a list, as described above.

tags
Tag strings.
Optional. A list.
Allowed values: a list, as described above.

confirmation_page
list.create post-subscribe URL.
Optional. Text.
Allowed values: text, as described above.

redirect_after_unsubscribe_page
list.create unsubscribe redirect.
Optional. Text.
Allowed values: text, as described above.

subject
campaign.create subject line.
Optional. Text.
Allowed values: text, as described above.

sender_email
Verified sender.
Optional. Text.
Allowed values: text, as described above.

reply_to_email
Reply-to.
Optional. Text.
Allowed values: text, as described above.

html_content
Campaign HTML. Never log.
Optional. Text.
Allowed values: text, as described above.

mailing_list_id
Target list GUID for campaign.create.
Optional. Text.
Allowed values: text, as described above.

confirmation_to
Notify email.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Campaign id for campaign.send / campaign.get.
Optional. Text.
Allowed values: text, as described above.

HasExternalDoubleOptIn
Request-body parameter HasExternalDoubleOptIn for operation: subscriber.add.
Optional. Text.
Allowed values: text, as described above.

CustomFields
Request-body parameter CustomFields for operation: subscriber.add.
Optional. Text.
Allowed values: text, as described above.

Tags
Request-body parameter Tags for operation: subscriber.add.
Optional. Text.
Allowed values: text, as described above.

ConfirmationPage
Request-body parameter ConfirmationPage for operation: list.create.
Optional. Text.
Allowed values: text, as described above.

RedirectAfterUnsubscribePage
Request-body parameter RedirectAfterUnsubscribePage for operation: list.create.
Optional. Text.
Allowed values: text, as described above.

Preferences
Request-body parameter Preferences for operation: list.create.
Optional. Text.
Allowed values: text, as described above.

Subject
Request-body parameter Subject for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

SenderEmail
Request-body parameter SenderEmail for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

ReplyToEmail
Request-body parameter ReplyToEmail for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

HtmlContent
Request-body parameter HtmlContent for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

MailingListID
Request-body parameter MailingListID for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

ConfirmationTo
Request-body parameter ConfirmationTo for operation: campaign.create.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
subscriber.add or subscriber.get or subscriber.unsubscribe or subscriber.remove or list.create
or list.get or campaign.create or campaign.send or campaign.get or trigger.listen.
Required. A choice. The stored default is subscriber.add.
Allowed values: subscriber.add, subscriber.get, subscriber.unsubscribe, subscriber.remove,
list.create, list.get, campaign.create, campaign.send, campaign.get, trigger.listen.

API key
The stored name is apikey. Account API key (a secret stored on the node). Sent as query apikey=
on every request. Never on input. Never log the query string. It is the API key.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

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
