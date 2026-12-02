GIPHY

What this node is for
This node uses the official GIPHY API v1 GIFs only. search, trending, translate, random,
gif_get. GIPHY GIF API.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.giphy.com.
The node sends Api Key as a query parameter. A successful call returns status ok, the HTTP
status, and the provider body in data.

Operations

search
The node sends GET /v1/gifs/search. Required: q.

trending
The node sends GET /v1/gifs/trending. No extra field is required.

translate
The node sends GET /v1/gifs/translate. Required: s.

random
The node sends GET /v1/gifs/random. No extra field is required.

gif_get
The node sends GET /v1/gifs/gif_id. Required: gif_id.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: search, trending, translate, random, gif_get.
Example: 'search'.
Optional. Text.
Allowed values: search, trending, translate, random, gif_get.

q
search REQUIRED. Max 50 chars. Example: cheeseburgers. Required for search.
Optional. Text.

s
translate REQUIRED phrase. Example: excited. Required for translate.
Optional. Text.

limit
Page size. Example: 25. Used by search, trending.
Optional. A number.

offset
Offset. Example: 0. Used by search, trending.
Optional. A number.

rating
g, pg, pg-13, r. Example: g. Used by search, trending, translate, random.
Optional. Text.

lang
ISO from 639 to 1. Example: en. Used by search.
Optional. Text.

tag
random optional tag. Example: cats. Used by random.
Optional. Text.

gif_id
gif_get REQUIRED. Example: xT4uQulxzV39haRFjG. Required for gif_get.
Optional. Text.

bundle
search bundle. Accepted values: messaging_non_clips, sticker_layering, clips_grid_picker. Used
by search.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP 2xx. Accepted values: 'ok'. Absent on failure. Example: 'ok'.
Optional. Text.

http_status
HTTP status from the provider. Example: 200.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Example: provider object.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: search, trending, translate,
random, gif_get. Example: 'search'.
Required. A choice.
Allowed values: search, trending, translate, random, gif_get.

Api Key
GIPHY api_key query param. https://developers.giphy.com/ Store this as a secret. Do not send it
on the input.
Required. A secret.

Timeout Seconds
Connect+read timeout seconds. Default 25. 0 or less falls back to 25. Example: 25.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
