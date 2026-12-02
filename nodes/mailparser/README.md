MAILPARSER

What this node is for

Use Mailparser for Mailparser.io API. One node; pick operation.

How it works

Downloaded payloads may appear as output file. Inbound email parsing SaaS. The node sends
api_key as a query parameter. Calls go to https://api.mailparser.io/v1. Choose the operation in
settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input. The listen operation is
different. The node waits for the vendor to call in, and that callback starts the workflow. Set
the webhook key for that mode.

Operations

inbox_list
The call is GET /inboxes. This operation does not mark an extra required field beyond the
credential and the operation name.

webhook_listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

parsed_mail_get
The call is GET /inbox/{inbox_id}/parsed_mails/{parsed_email_id}. Required on this operation:
inbox_id, parsed_email_id.

parsed_mail_list
The call is GET /inbox/{inbox_id}/parsed_mails. Required on this operation: inbox_id.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.
File bytes are type file.

operation
Overrides settings operation. Accepted: inbox_list, webhook_listen, parsed_mail_get,
parsed_mail_list. webhook_listen (:listen role) is configured on the node via webhook_key (the
webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is inbox_list.
Allowed values: text, as described above.

parsed_email_id
Parsed email id for parsed_mail_get (/inbox/{inbox_id}/parsed_mails/{parsed_email_id}).
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success {status, http_status, data, file?}. Inbound webhook
events (:listen) emit normalized event data on output. Secrets redacted. A failed call raises an
error the workflow can catch on an error boundary.

status
ok on success.
Required. Text.
Allowed values: text, as described above.

http_status
Upstream HTTP status.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body or text.
Optional. An object.
Allowed values: an object, as described above.

file
Downloaded or converted bytes. Platform file ref-id (sq-file: / sq-ref:gridfs:). Never inline
bytes or base64 as the stored type.
Optional. A file.
Allowed values: a file, as described above.

Settings

Operation
The stored name is operation. Official HTTP verb for this invoke. Selecting webhook_listen
(:listen role) reveals webhook_key (the webhook key), blocks the canvas input port, and starts
the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is inbox_list.
Allowed values: inbox_list, webhook_listen (Listen (Webhook)), parsed_mail_get,
parsed_mail_list.

Api Key
The stored name is api_key. Mailparser API key (query auth). a secret stored on the node
binding. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Inbox Id
The stored name is inbox_id. Default inbox id.
Optional. Text.
Allowed values: text, as described above.

Parsed Email Id
The stored name is parsed_email_id. Parsed email id for parsed_mail_get.
Optional. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 60.
Optional. A number. The stored default is 60.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is webhook_listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. When
the operation produces a file, the file field is set. A failed call raises an error the workflow
can catch on an error boundary. Look for INVALID_INPUT when a required field is missing or a
value is not allowed, AUTH_FAILED when the credential was rejected, RATE_LIMITED when the
service is throttling, HTTP_ followed by the status when the service returned an error status,
REQUEST_FAILED when the call could not be completed. The error does not include secrets. Check
the operation, the required fields for that operation, the credential, and the identifiers the
call needs, such as an id or a host. If the service returns a message inside data, read that
message before you retry. If the status is unauthorized or forbidden, replace the credential in
settings. Do not paste it into the input.
