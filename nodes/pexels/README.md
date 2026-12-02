Pexels

What this node is for

Official Pexels API. Authorization header is the raw API key. search_photos, search_videos, curated, photo_get.

How it works

The node calls https://api.pexels.com. The secret is sent in the Authorization header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. search_photos sends GET /v1/search. Required fields: query. Query fields: query, orientation, size, color, locale, page, per_page. search_videos sends GET /v1/videos/search. Required fields: query. Query fields: query, orientation, size, locale, page, per_page. curated sends GET /v1/curated. Query fields: page, per_page. photo_get sends GET /v1/photos/{id}. Required fields: id.

Input port: input

This port is required. Per-invoke fields for Pexels. Do not put secrets here. Example: {"operation":"search_photos"}.

operation

Overrides config operation. EXACT: search_photos, search_videos, curated, photo_get. Example: 'search_photos'.
Text. Optional. Default: search_photos.

query

Search keyword. Example: ocean.
Text. Optional. Required for search_photos, search_videos.

orientation

landscape, portrait, square. Example: landscape.
Text. Optional. Used by search_photos, search_videos.

size

large, medium, small. Example: large.
Text. Optional. Used by search_photos, search_videos.

color

Color filter. Example: red.
Text. Optional. Used by search_photos.

locale

Locale. Example: en-US.
Text. Optional. Used by search_photos, search_videos.

page

1-based. Example: 1.
Number. Optional. Used by search_photos, search_videos, curated. Default: 0.

per_page

Max 80. Example: 15.
Number. Optional. Used by search_photos, search_videos, curated. Default: 0.

id

photo_get REQUIRED. Example: 2014422.
Text. Optional. Required for photo_get.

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

Default operation when input.operation is blank. EXACT: search_photos, search_videos, curated, photo_get. Example: 'search_photos'.
Stored as operation. Required. Choice. Default: search_photos. Allowed values: search_photos, search_videos, curated, photo_get.

Api Key

Pexels API key. Header Authorization: YOUR_API_KEY. https://www.pexels.com/api/
Stored as api_key. Required. Secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. <=0 falls back to 25. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

this node result: {status,http_status,data} on 2xx. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
