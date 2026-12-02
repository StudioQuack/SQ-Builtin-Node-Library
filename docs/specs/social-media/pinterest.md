Pinterest

What this node is for

Pinterest, API v5 pins, boards, user. Official Pinterest API v5 on https://api.pinterest.com/v5. Trial pins/boards are sandbox-only.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.pinterest.com/v5. Do not scrape pinterest.com. Customer owns the Pinterest app.

The calls you can run

pin_create
Pin create. Method POST. Path /pins. The call requires board_id and media_source. Body fields: board_id, board_section_id, title, description, link, alt_text, media_source, and dominant_color.

pin_get
Pin get. Method GET. Path /pins/{pin_id}. The call requires pin_id.

board_create
Board create. Method POST. Path /boards. The call requires name. Body fields: name, description, and privacy.

board_list
Board list. Method GET. Path /boards. Query fields: page_size, bookmark, and privacy.

user_get
User get. Method GET. Path /user_account.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Example: {"operation":"pin_create","board_id":"123","title":"Idea","link":"https://example.com"}.

operation
When this is not empty, it overrides the setting. Accepted values: pin_create, pin_get, board_create, board_list, user_get, trigger.
Optional.
Allowed values: pin_create, pin_get, board_create, board_list, user_get, or trigger. Default is pin_create.

board_id
Pin_create destination board id (required).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Pin_create title.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

description
Pin_create or board_create description. May contain PII, do not log.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

link
Pin_create destination URL.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media_source
Pin_create required. {source_type, url} or {source_type, data, content_type}. source_type  Example: {"source_type":"image_url","url":"https://example.com/a.jpg"}.
Optional.
Allowed values: image_url, image_base64, video_id, multiple_image_urls, multiple_image_base64, or pin_url. Default is an empty object.

alt_text
Pin_create alt text. Example: Red chair.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

board_section_id
Pin_create optional board section id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

dominant_color
Pin_create dominant color hex. Example: FFFFFF.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

pin_id
Pin_get path {pin_id}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Board_create name (required).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

privacy
Board_create privacy as documented (PUBLIC / SECRET).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page_size
Board_list query page_size.
Optional.
Allowed values: a number. Default is 0.

bookmark
Board_list pagination cursor.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. trigger is ingress (poll via workflow timer + pin list is not this HTTP map). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (pin, board, boards list, or user_account).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. trigger does not open its own listener.
Required.
Allowed values: pin_create, pin_get, board_create, board_list, user_get, or trigger. Default is pin_create.

Access token
Pinterest OAuth 2 user token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Example: 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
