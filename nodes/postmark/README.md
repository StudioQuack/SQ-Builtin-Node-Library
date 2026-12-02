Postmark

What this node is for

Postmark via the official Postmark API. Base https://api.postmarkapp.com. Docs: https://postmarkapp.com/developer/api/email-api.

How it works

The node calls https://api.postmarkapp.com. The secret is sent in the X-Postmark-Server-Token header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. send-email sends POST /email. Required fields: From, To. Body fields: From, To, Cc, Bcc, Subject, HtmlBody, TextBody, ReplyTo, Tag, Attachments, MessageStream, TrackOpens, TrackLinks, Metadata, Headers. send-template sends POST /email/withTemplate. Required fields: From, To. Body fields: From, To, Cc, Bcc, ReplyTo, Tag, TemplateId, TemplateAlias, TemplateModel, Attachments, MessageStream, Metadata. send-batch sends POST /email/batch. Required fields: Messages. Body fields: Messages. get-bounce sends GET /bounces/{id}. Required fields: id. list-bounces sends GET /bounces. Required fields: count, offset. Query fields: count, offset, type, inactive, email_filter, Tag, message_id, from_date, to_date, MessageStream. email_filter is sent as emailFilter. Tag is sent as tag. message_id is sent as messageID. from_date is sent as fromdate. to_date is sent as todate. MessageStream is sent as messagestream.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. One Postmark operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"send-email"}.

operation

Which official call to run. EXACT values: send-email, send-template, send-batch, get-bounce, list-bounces, listen. list-bounces requires count and offset query params (defaults 50 and 0 when omitted). listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: send-email.
Text. Required. Default: send-email.

From

Sender (must be a Postmark Sender Signature). Purpose: operation input. Omit when unused.
Text. Optional. Required for send-email, send-template.

To

Recipient(s). Purpose: operation input. Omit when unused.
Text. Optional. Required for send-email, send-template.

Subject

Subject for send-email. Purpose: operation input. Omit when unused.
Text. Optional. Used by send-email.

HtmlBody

HTML body. Purpose: operation input. Omit when unused.
Text. Optional. Used by send-email.

TextBody

Text body. Purpose: operation input. Omit when unused.
Text. Optional. Used by send-email.

TemplateId

Template id for send-template. Official: TemplateId OR TemplateAlias (https://postmarkapp.com/developer/api/templates-api). Purpose: operation input. Omit when unused.
Number. Optional. Used by send-template. Default: 0.

id

Bounce id for get-bounce (path). Aliases: bounceID, bounce_id. Purpose: operation input.
Text. Optional. Required for get-bounce.

bounceID

Same as id for get-bounce. Postmark API name. Purpose: operation input.
Text. Optional.

Cc

Request-body parameter Cc for operation: send-email.
Text. Optional. Used by send-email, send-template.

Bcc

Request-body parameter Bcc for operation: send-email.
Text. Optional. Used by send-email, send-template.

ReplyTo

Request-body parameter ReplyTo for operation: send-email.
Text. Optional. Used by send-email, send-template.

Tag

Message tag: body Tag for send-email / send-template, or list-bounces filter (query tag). Example: welcome.
Text. Optional. Used by send-email, send-template, list-bounces.

Attachments

send-email / send-template attachments [{Name, Content, ContentType, ContentID}]. Content is base64. Never log. Example: [{"Name":"a.pdf","ContentType":"application/pdf","Content":"..."}].
List. Optional. Used by send-email, send-template.

MessageStream

Message stream ID: body for send-email / send-template, or list-bounces filter (query messagestream). Default outbound. Example: outbound.
Text. Optional. Used by send-email, send-template, list-bounces.

TrackOpens

send-email. true tracks opens. Example: true.
Boolean. Optional. Used by send-email. Default: false.

TrackLinks

send-email. EXACT: None, HtmlAndText, HtmlOnly, TextOnly. Example: HtmlAndText.
Text. Optional. Used by send-email.

Metadata

send-email / send-template metadata map. Example: {"order":"1001"}.
Object. Optional. Used by send-email, send-template.

Headers

send-email custom headers [{Name, Value}].
List. Optional. Used by send-email.

TemplateAlias

Request-body parameter TemplateAlias for operation: send-template.
Text. Optional. Used by send-template.

TemplateModel

Template variable values for send-template (required by the API; the node sends {} when omitted). Example: {"name":"Ana","product":"Acme"}.
Object. Optional. Used by send-template.

Messages

JSON array (1 500 items) for send-batch, sent as the root POST body. Alias: messages. Required by: send-batch.
List. Optional. Required for send-batch.

count

Page size for list-bounces (max 500). Required on the wire; default 50 when omitted.
Number. Optional. Required for list-bounces.

offset

Number of bounces to skip for list-bounces (required on the wire; the node sends 0 when omitted; count + offset ≤ 10,000). Example: 0.
Number. Optional. Required for list-bounces.

type

list-bounces filter by bounce type. Example: HardBounce.
Text. Optional. Used by list-bounces.

inactive

list-bounces filter: true = only addresses Postmark deactivated, false = only active; omit for both. Example: true.
Text. Optional. Used by list-bounces.

email_filter

list-bounces filter by recipient email address (query emailFilter). Example: ada@example.com.
Text. Optional. Used by list-bounces.

message_id

list-bounces filter by message ID (query messageID). Example: 2c1b63fe-43f2-4db5-91b0-8bdfa44a9316.
Text. Optional. Used by list-bounces.

from_date

list-bounces start of range, inclusive, Eastern Time (query fromdate). Format YYYY-MM-DDTHH:MM:SS. Example: 2026-01-01T00:00:00.
Text. Optional. Used by list-bounces.

to_date

list-bounces end of range, inclusive, Eastern Time (query todate). Format YYYY-MM-DDTHH:MM:SS. Example: 2026-01-31T23:59:59.
Text. Optional. Used by list-bounces.

Output port: output

This port is required. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP success. EXACT: ok.
Text. Optional.

http_status

Upstream HTTP status. Example: 200.
Number. Optional. Default: 0.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Object. Optional.

Settings

Operation

Default operation when INPUT omits operation. EXACT: send-email, send-template, send-batch, get-bounce, list-bounces, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: send-email. Allowed values: send-email, send-template, send-batch, get-bounce, list-bounces, listen.

Server token

Postmark Server API token. Header X-Postmark-Server-Token. StudioQuack secret. Account token is not used here. Never log. Never put on INPUT.
Stored as server_token. Required. Secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
