Openverse

What this node is for

Official Openverse API v1 (anonymous). search_images, search_audio. thumbnail is per-work on the result (no separate host switch).

How it works

The node calls https://api.openverse.org/v1.

This node does not send an API key. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. search_images sends GET /images/. Query fields: q, license, license_type, page, page_size. search_audio sends GET /audio/. Query fields: q, license, license_type, page, page_size. thumbnail sends GET /images/{identifier}/thumb/. Required fields: identifier.

Input port: input

This port is required. Per-invoke fields for Openverse. Do not put secrets here. Example: {"operation":"search_images"}.

operation

Overrides config operation. EXACT: search_images, search_audio, thumbnail. Example: 'search_images'.
Text. Optional. Default: search_images.

q

Search query. Example: sunflower.
Text. Optional. Used by search_images, search_audio.

license

CC licence filter. Example: by,by-sa.
Text. Optional. Used by search_images, search_audio.

license_type

all, all-cc, commercial. Example: commercial.
Text. Optional. Used by search_images, search_audio.

page

1-based. Example: 1.
Number. Optional. Used by search_images, search_audio. Default: 0.

page_size

Page size. Example: 20.
Number. Optional. Used by search_images, search_audio. Default: 0.

identifier

thumbnail REQUIRED Openverse id. Example: (uuid from search).
Text. Optional. Required for thumbnail.

Output port: output

This port is required. this node result: {status,http_status,data} on 2xx. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. EXACT: 'ok'. Absent on failure. Example: 'ok'.
Text. Optional.

http_status

HTTP status from the provider. Example: 200.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). this node places the provider payload here. Example: provider object.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: search_images, search_audio, thumbnail. Example: 'search_images'.
Stored as operation. Required. Choice. Default: search_images. Allowed values: search_images, search_audio, thumbnail.

Timeout Seconds

Connect+read timeout seconds. Default 25. <=0 falls back to 25. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

this node result: {status,http_status,data} on 2xx. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
