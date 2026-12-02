Pinterest

What this node is for

Official Pinterest API v5 on https://api.pinterest.com/v5. Organic pins, boards, and the authenticated user account. access_token is never logged or returned.

How it works

The node calls https://api.pinterest.com/v5. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. pin_create sends POST /pins. Required fields: board_id, media_source. Body fields: board_id, board_section_id, title, description, link, alt_text, media_source, dominant_color. pin_get sends GET /pins/{pin_id}. Required fields: pin_id. board_create sends POST /boards. Required fields: name. Body fields: name, description, privacy. board_list sends GET /boards. Query fields: page_size, bookmark, privacy. user_get sends GET /user_account.

trigger does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Do not put access_token here. Example: {"operation":"pin_create","board_id":"123","title":"Idea","link":"https://example.com"}.

operation

Overrides config operation when non-blank. EXACT: pin_create, pin_get, board_create, board_list, user_get, trigger.
Text. Optional. Default: pin_create.

board_id

pin_create destination board id (required).
Text. Optional. Required for pin_create.

title

pin_create title.
Text. Optional. Used by pin_create.

description

pin_create or board_create description. May contain PII, do not log.
Text. Optional. Used by pin_create, board_create.

link

pin_create destination URL.
Text. Optional. Used by pin_create.

media_source

pin_create required. {source_type, url} or {source_type, data, content_type}. source_type EXACT: image_url, image_base64, video_id, multiple_image_urls, multiple_image_base64, pin_url. Example: {"source_type":"image_url","url":"https://example.com/a.jpg"}.
Object. Optional. Required for pin_create.

alt_text

pin_create alt text. Example: Red chair.
Text. Optional. Used by pin_create.

board_section_id

pin_create optional board section id.
Text. Optional. Used by pin_create.

dominant_color

pin_create dominant color hex. Example: FFFFFF.
Text. Optional. Used by pin_create.

pin_id

pin_get path {pin_id}.
Text. Optional. Required for pin_get.

name

board_create name (required).
Text. Optional. Required for board_create.

privacy

board_create privacy as documented (PUBLIC / SECRET).
Text. Optional. Used by board_create, board_list.

page_size

board_list query page_size.
Number. Optional. Used by board_list. Default: 0.

bookmark

board_list pagination cursor.
Text. Optional. Used by board_list.

Output port: output

This port is required. Success: status=ok, http_status, data. trigger is ingress (poll via BPMN timer + pin list is not this HTTP map). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON (pin, board, boards list, or user_account).
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. trigger does not open a socket.
Stored as operation. Required. Choice. Default: pin_create. Allowed values: pin_create, pin_get, board_create, board_list, user_get, trigger.

Access token

Pinterest OAuth 2 user token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Stored as access_token. Required. Secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 to 25. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: status=ok, http_status, data. trigger is ingress (poll via BPMN timer + pin list is not this HTTP map). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
