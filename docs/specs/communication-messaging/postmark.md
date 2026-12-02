POSTMARK

What this node is for
Postmark via the official Postmark API. Base https://api.postmarkapp.com.

How it works
Docs: https://postmarkapp.com/developer/api/email-api. Transactional only. this node.
OUTPUT is {status,http_status,data}. Inbound webhooks: selecting the :listen operation
(listen) via webhook_key ($webhookKeyRef) blocks the canvas INPUT port and compiles as a
webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event). The
usual host is https://api.postmarkapp.com. The server_token setting is sent in the
X-Postmark-Server-Token header. If timeout_seconds is empty, the call waits 25 seconds.
Each operation does one call. The public Postmark email API sends with the
X-Postmark-Server-Token header, and a single send needs From, To, and either a text body
or an HTML body. This node includes that send, the template send, and the batch send.

send-email
Sends POST https://api.postmarkapp.com/email. This call needs From, To.

send-template
Sends POST https://api.postmarkapp.com/email/withTemplate. This call needs From, To.

send-batch
Sends POST https://api.postmarkapp.com/email/batch. This call needs Messages.

get-bounce
Sends GET https://api.postmarkapp.com/bounces/{id}. This call needs id.

list-bounces
Sends GET https://api.postmarkapp.com/bounces. This call needs count, offset.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Postmark operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. Example: {"operation":"send-email"}.

operation
Which official call to run. EXACT values: send-email, send-template, send-batch,
get-bounce, list-bounces, listen. list-bounces requires count and offset query params
(defaults 50 and 0 when omitted). listen (:listen role) is configured on the node via
webhook_key ($webhookKeyRef) for inbound webhooks (blocks the canvas INPUT port).
Example: send-email.
This field is required. The default is send-email.
Allowed values: any text.

From
Sender (must be a Postmark Sender Signature). Purpose: operation input. Omit when
unused.
This field is optional.
Allowed values: any text.

To
Recipient(s). Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

Subject
Subject for send-email. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

HtmlBody
HTML body. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

TextBody
Text body. Purpose: operation input. Omit when unused.
This field is optional.
Allowed values: any text.

TemplateId
Template id for send-template. Official: TemplateId OR TemplateAlias
(https://postmarkapp.com/developer/api/templates-api). Purpose: operation input. Omit
when unused.
This field is optional. The default is 0.
Allowed values: a number.

id
Bounce id for get-bounce (path). Aliases: bounceID, bounce_id. Purpose: operation input.
This field is optional.
Allowed values: any text.

bounceID
Same as id for get-bounce. Postmark API name. Purpose: operation input.
This field is optional.
Allowed values: any text.

Cc
Request-body parameter Cc for operation: send-email.
This field is optional.
Allowed values: any text.

Bcc
Request-body parameter Bcc for operation: send-email.
This field is optional.
Allowed values: any text.

ReplyTo
Request-body parameter ReplyTo for operation: send-email.
This field is optional.
Allowed values: any text.

Tag
Message tag: body Tag for send-email / send-template, or list-bounces filter (query
tag). Example: welcome.
This field is optional.
Allowed values: any text.

Attachments
send-email / send-template attachments [{Name, Content, ContentType, ContentID}].
Content is base64. Never log. Example:
[{"Name":"a.pdf","ContentType":"application/pdf","Content":"..."}]. Keep it on the node
as a secret. Do not put it on the input.
This field is optional. The default is an empty list.
Allowed values: a list.

MessageStream
Message stream ID: body for send-email / send-template, or list-bounces filter (query
messagestream). Default outbound. Example: outbound.
This field is optional.
Allowed values: any text.

TrackOpens
send-email. true tracks opens. Example: true.
This field is optional. The default is false.
Allowed values: yes or no.

TrackLinks
send-email. EXACT: None, HtmlAndText, HtmlOnly, TextOnly. Example: HtmlAndText.
This field is optional.
Allowed values: any text.

Metadata
send-email / send-template metadata map. Example: {"order":"1001"}.
This field is optional. The default is an empty object.
Allowed values: an object.

Headers
send-email custom headers [{Name, Value}].
This field is optional. The default is an empty list.
Allowed values: a list.

TemplateAlias
Request-body parameter TemplateAlias for operation: send-template.
This field is optional.
Allowed values: any text.

TemplateModel
Template variable values for send-template (required by the API; the node sends {} when
omitted). Example: {"name":"Ana","product":"Acme"}.
This field is optional.
Allowed values: an object.

Messages
JSON array (1 to 500 items) for send-batch, sent as the root POST body. Alias: messages.
Required by: send-batch.
This field is optional.
Allowed values: a list.

count
Page size for list-bounces (max 500). Required on the wire; default 50 when omitted.
This field is optional.
Allowed values: a number.

offset
Number of bounces to skip for list-bounces (required on the wire; the node sends 0 when
omitted; count + offset ≤ 10,000). Example: 0.
This field is optional.
Allowed values: a number.

type
list-bounces filter by bounce type. Example: HardBounce.
This field is optional.
Allowed values: any text.

inactive
list-bounces filter: true = only addresses Postmark deactivated, false = only active;
omit for both. Example: true.
This field is optional.
Allowed values: any text.

email_filter
list-bounces filter by recipient email address (query emailFilter). Example:
ada@example.com.
This field is optional.
Allowed values: any text.

message_id
list-bounces filter by message ID (query messageID). Example:
2c1b63fe-43f2-4db5-91b0-8bdfa44a9316.
This field is optional.
Allowed values: any text.

from_date
list-bounces start of range, inclusive, Eastern Time (query fromdate). Format
YYYY-MM-DDTHH:MM:SS. Example: 2026-01-01T00:00:00.
This field is optional.
Allowed values: any text.

to_date
list-bounces end of range, inclusive, Eastern Time (query todate). Format
YYYY-MM-DDTHH:MM:SS. Example: 2026-01-31T23:59:59.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Inbound
webhook events (:listen) emit normalized event data on output. Secrets never appear.
Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success. EXACT: ok.
This field is optional.
Allowed values: any text.

http_status
Upstream HTTP status. Example: 200.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. EXACT: send-email, send-template,
send-batch, get-bounce, list-bounces, listen. Selecting listen (:listen role) reveals
webhook_key ($webhookKeyRef), blocks the canvas INPUT port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
This setting is required. The default is send-email.
Allowed values: send-email (Send Email), send-template (Send Template), send-batch (Send
Batch), get-bounce (Get Bounce), list-bounces (List Bounces), or listen (Listen
(Incoming)), which waits for an inbound event.

Server token
Stored name: server_token. Postmark Server API token. Header X-Postmark-Server-Token.
StudioQuack secret. Account token is not used here. Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

Webhook Key
Stored name: webhook_key. Engine Webhook API Key binding ($webhookKeyRef) routing
inbound HTTP webhooks to this node. Keep it as a secret. Do not put it on the input.
This setting is optional.
Allowed values: a webhook key from this product.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
