ZAMZAR

What this node is for

Zamzar File Conversion API. Official API https://developers.zamzar.com/. One node; pick
operation. Credit-based conversion. File retention window is in the vendor terms.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.zamzar.com/v1. The call uses HTTP basic authentication. The
username is Api Key. The password is Api Key. On success the output has status ok, the
HTTP status, and data with the parsed body. Leave optional fields blank when you are not
using them. Keep credentials in the settings. When a file comes back, the file field is
a file reference, not the raw bytes.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

job_create

POST https://api.zamzar.com/v1/jobs. No input field is marked required. Body fields:
source_file, target_format, and source_url. The body is sent as multipart.

job_get

GET https://api.zamzar.com/v1/jobs/{job_id}. Requires job_id. Path fields: job_id.

file_download

GET https://api.zamzar.com/v1/files/{id}/content. Requires id. Path fields: id.

format_list

GET https://api.zamzar.com/v1/formats. No input field is marked required.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets on this port. File bytes are type file.

operation

Overrides config operation. Accepted: job_create, job_get, file_download, format_list.
Optional.
Allowed values: job_create, job_get, file_download, and format_list.

source_file

Local file to convert. job_create. Platform file block. Multipart field source_file.
Optional.
Allowed values: a file reference from the platform.

target_format

Target format extension. job_create. Example: pdf. Optional.
Allowed values: text.

id

File id for file_download (/files/{id}/content). Optional here. Required for
file_download.
Allowed values: text.

job_id

Job id for job_get (/jobs/{job_id}). Example: 123456. Optional here. Required for
job_get.
Allowed values: text.

source_url

Remote file URL alternative to source_file on job_create. Example:
https://example.com/a.docx. https://developers.zamzar.com/docs Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success {status, http_status, data, file?}.
Secrets redacted. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

ok on success. Required.
Allowed values: text.

http_status

Upstream HTTP status. Optional.
Allowed values: a number.

data

Parsed JSON body or text. Optional.
Allowed values: an object.

file

Downloaded or converted bytes. Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file reference from the platform.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow
message event. Required.
Allowed values: job_create, job_get, file_download, and format_list.
Default: job_create.

Api Key

Zamzar API key (Basic username). StudioQuack secret binding. Never log. Store this as a
credential. Do not send it on the input. Required.
Allowed values: a secret.

Job Id

Job id for job_get. Optional here. Required for job_get.
Allowed values: text.

Timeout Seconds

Connect+read timeout seconds. Default 120. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 120.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status,
http_status, data, file?}. Secrets redacted. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
