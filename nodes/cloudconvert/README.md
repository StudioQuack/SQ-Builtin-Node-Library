CLOUDCONVERT

What this node is for

CloudConvert API v2. Official API https://cloudconvert.com/docs/getting-started/introduction.

How it works

Calls go to https://{sandbox}.cloudconvert.com/v2. A name in braces is filled from the setting with that name. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

convert
POST /convert. Also sends input, input_format, output_format, filename, and engine.

capture_website
POST /capture-website. Also sends url, output_format, pages, and zoom.

archive_create
POST /archive. Also sends input and output_format.

job_create
POST /jobs. Also sends tasks.

job_get
GET /jobs/{job_id}. Requires job_id.

job_delete
DELETE /jobs/{job_id}. Requires job_id.

task_cancel
POST /tasks/{task_id}/cancel. Requires task_id.

task_delete
DELETE /tasks/{task_id}. Requires task_id.

file_download
GET /tasks/{id}. Requires id.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: convert, capture_website, archive_create, job_create, job_get, job_delete, task_cancel, task_delete, file_download, listen.
Optional.
Allowed values: text.

input
input goes in the request body for convert, archive_create.
Optional.
Also sent on convert and archive_create.
Allowed values: text.

input_format
input_format goes in the request body for convert.
Optional.
Also sent on convert.
Allowed values: text.

output_format
output_format goes in the request body for convert, capture_website, archive_create.
Optional.
Also sent on convert, capture_website, and archive_create.
Allowed values: text.

url
url goes in the request body for capture_website.
Optional.
Also sent on capture_website.
Allowed values: text.

tasks
tasks goes in the request body for job_create.
Optional.
Also sent on job_create.
Allowed values: text.

id
URL path parameter id for operations: job_get, job_delete, task_cancel, task_delete, file_download. Required by: job_get, job_delete, task_cancel, task_delete, file_download.
Optional on the form. Required for file_download.
Allowed values: text.

filename
convert optional output filename. Example: out.pdf.
Optional.
Also sent on convert.
Allowed values: text.

engine
convert engine override. Example: office.
Optional.
Also sent on convert.
Allowed values: text.

pages
capture_website page range. Example: 1-3.
Optional.
Also sent on capture_website.
Allowed values: text.

zoom
capture_website zoom factor. Example: 1.0.
Optional.
Also sent on capture_website.
Allowed values: a number.

job_id
CloudConvert job id for job_get/job_delete.
Optional on the form. Required for job_get and job_delete.
Allowed values: text.

task_id
CloudConvert task id for task_cancel/task_delete.
Optional on the form. Required for task_cancel and task_delete.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status, http_status, data, file?}. Inbound webhook events (:listen) emit normalized event data on output.

status
ok on success.
Required.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body or text.
Optional.
Allowed values: an object.

file
Downloaded or converted bytes. Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

Settings

Operation
Official HTTP verb for this invoke.
Required.
Default: convert.
Allowed values: convert:Convert, capture_website:Capture Website, archive_create:Archive Create, job_create:Job Create, job_get:Job Get, job_delete:Job Delete, task_cancel:Task Cancel, task_delete:Task Delete, file_download:File Download, listen:Listen (Incoming):listen.

Api Token
CloudConvert API token. StudioQuack secret binding. Never log.
Required.
Allowed values: a secret value. It is never logged.

Sandbox
Host prefix before.cloudconvert.com. Live: api. Sandbox: sandbox.api.
Optional.
Default: api.
Allowed values: text.

Job ID
CloudConvert job id for job_get/job_delete.
Optional.
Allowed values: text.

Task ID
CloudConvert task id for task_cancel/task_delete.
Optional.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 120.
Optional.
Default: 120.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
