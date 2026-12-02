IMGUR

What this node is for

This node uploads an image, fetches an image or album, and searches the gallery. The credential is sent as Authorization with the Client-ID prefix, which matches Imgur's anonymous client authentication.

How it works

The node calls https://api.imgur.com. The credential in settings is sent in the Authorization header, with the prefix Client-ID. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

image_upload
Sends POST https://api.imgur.com/3/image. You must send image.

image_get
Sends GET https://api.imgur.com/3/image/{id}. You must send id.

album_get
Sends GET https://api.imgur.com/3/album/{id}. You must send id.

gallery_search
Sends GET https://api.imgur.com/3/gallery/search/{sort}/{window}/{page}. You must send q, sort, window, and page.

Input port: input

This port is required. Send one object. Per-invoke fields for Imgur. Do not put secrets here. Example: {"operation":"image_upload"}.

operation
Overrides config operation. EXACT: image_upload or image_get or album_get or gallery_search. Example: 'image_upload'.
Optional. Text.
Allowed values: image_upload, image_get, album_get, or gallery_search.

image
image_upload REQUIRED. HTTPS image URL (not inline bytes). Example: https://example.com/pic.png.
Optional. Text. Required when you run image_upload.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
url when sending a URL. Example: url.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Optional title. Example: diagram.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

description
Optional description.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

id
image_get / album_get REQUIRED. Example: abc123.
Optional. Text. Required when you run image_get or album_get.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
gallery_search REQUIRED. Example: cats.
Optional. Text. Required when you run gallery_search.
Allowed values: Text this field accepts. Leave it empty to omit it.

sort
time or viral or top. Default via path. Example: time.
Optional. Text. Required when you run gallery_search.
Allowed values: Text this field accepts. Leave it empty to omit it.

window
day or week or month or year or all. Example: week.
Optional. Text. Required when you run gallery_search.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
Page index. Example: 0.
Optional. Text. Required when you run gallery_search.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. the connector result: {status,http_status,data} on 2xx. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT: 'ok'. Absent on failure. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
HTTP status from the provider. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body (or raw text if not JSON). the connector places the provider payload here. Example: provider object.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: image_upload or image_get or album_get or gallery_search. Example: 'image_upload'.
Required. Choice. Default is image_upload.
Allowed values: image_upload, image_get, album_get, or gallery_search.

Client Id
Imgur client_id. Header Authorization: Client-ID. Free tier non-commercial. Commercial: RapidAPI https://apidocs.imgur.com/ Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Gallery sort
Path default for gallery_search. EXACT: time or viral or top. Overridable from input.sort. Example: time.
Optional. Text. Default is time. Required when you run gallery_search.
Allowed values: time or viral or top.

Gallery window
Path default for gallery_search when sort=top. EXACT: day or week or month or year or all. Overridable from input.window. Example: all.
Optional. Text. Default is all. Required when you run gallery_search.
Allowed values: day or week or month or year or all.

Gallery page
Path default for gallery_search. 0-based page. Overridable from input.page. Example: 0.
Optional. Number. Default is 0. Required when you run gallery_search.
Allowed values: A number. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25. <=0 falls back to 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
