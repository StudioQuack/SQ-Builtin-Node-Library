ILOVEPDF

What this node is for

This node merges, splits, compresses, converts, unlocks, protects, rotates, repairs, or watermarks PDFs with iLovePDF. Upload, process and download are separate signed calls the engine cannot chain.

How it works

The node calls https://api.ilovepdf.com/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

merge
Sends GET https://api.ilovepdf.com/v1/start/merge. No input field is required beyond the settings.

split
Sends GET https://api.ilovepdf.com/v1/start/split. No input field is required beyond the settings.

compress
Sends GET https://api.ilovepdf.com/v1/start/compress. No input field is required beyond the settings.

pdfjpg
Sends GET https://api.ilovepdf.com/v1/start/pdfjpg. No input field is required beyond the settings.

imagepdf
Sends GET https://api.ilovepdf.com/v1/start/imagepdf. No input field is required beyond the settings.

unlock
Sends GET https://api.ilovepdf.com/v1/start/unlock. No input field is required beyond the settings.

protect
Sends GET https://api.ilovepdf.com/v1/start/protect. No input field is required beyond the settings.

rotate
Sends GET https://api.ilovepdf.com/v1/start/rotate. No input field is required beyond the settings.

repair
Sends GET https://api.ilovepdf.com/v1/start/repair. No input field is required beyond the settings.

watermark
Sends GET https://api.ilovepdf.com/v1/start/watermark. No input field is required beyond the settings.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: merge, split, compress, pdfjpg, imagepdf, unlock, protect, rotate, repair, watermark.
Optional. Text.
Allowed values: merge, split, compress, pdfjpg, imagepdf, unlock, protect, rotate, repair, or watermark.

ranges
Page ranges for split when split_mode=ranges. Example: 1-3,5.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

password
Password for protect (required) or unlock (encrypted file password).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

rotate
Per-file rotation for rotate op (degrees in files[]). Example: 90.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

text
Watermark text when mode=text. Required for text watermarks.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

files
Files array for merge/process (multiple server_filenames). Example: [{"server_filename":"..."}].
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Returned with the result.
Present on success. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body or text.
Present when the result includes it. Object.
Allowed values: One object.

file
Downloaded or converted bytes. a stored file reference (a stored file reference a stored file reference). Never inline bytes or base64 as the stored type.
Present when the result includes it. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes.

Settings

Operation
Stored as operation. Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow message event.
Required. Choice. Default is merge.
Allowed values: merge, split, compress, pdfjpg, imagepdf, unlock, protect, rotate, repair, or watermark.

Public Key
Stored as public_key. Bearer JWT minted outside StudioQuack (POST /v1/auth with the project public key, or a self-signed JWT). Not the raw public key. StudioQuack secret binding. Never log.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Ranges
Page ranges for split when split_mode=ranges. Example: 1-3,5.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Password
Password for protect (required) or unlock (encrypted file password). Store this as a secret. Keep it off the input.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Rotate
Per-file rotation for rotate op (degrees in files[]). Example: 90.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Text
Watermark text when mode=text. Required for text watermarks.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Files
Stored as files. Files array for merge/process (multiple server_filenames). Example: [{"server_filename":"..."}].
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 120.
Optional. Number. Default is 120.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
