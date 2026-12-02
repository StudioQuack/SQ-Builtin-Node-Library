UNSPLASH

What this node is for

Official Unsplash API v1. Client-ID header. search_photos, photo_get, random,
download_trigger (/photos/{id}/download), user_get. Hotlink urls; attribution required.
No scrape.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.unsplash.com. The Access Key setting is sent in the Authorization
header after the prefix Client-ID. On success the output has status ok, the HTTP status,
and data with the parsed body. Leave optional fields blank when you are not using them.
Keep credentials in the settings. Public calls use Authorization: Client-ID and the
access key. The vendor also accepts client_id as a query parameter. This node sends the
header form. Demo applications are limited to 50 requests per hour. Hotlink the image
URLs, and credit the photographer and Unsplash. List pages default to 10 items and the
vendor caps a page at 30.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

search_photos

GET https://api.unsplash.com/search/photos. Requires query. Query fields: query, page,
per_page, orientation, color, and order_by.

photo_get

GET https://api.unsplash.com/photos/{id}. Requires id. Path fields: id.

random

GET https://api.unsplash.com/photos/random. No input field is marked required. Query
fields: query, count, and orientation.

download_trigger

GET https://api.unsplash.com/photos/{id}/download. Requires id. Path fields: id.

user_get

GET https://api.unsplash.com/users/{username}. Requires username. Path fields: username.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-invoke
fields for Unsplash. Do not put secrets here. Example: {"operation":"search_photos"}.

operation

Overrides config operation. Accepted values: search_photos or photo_get or random or
download_trigger or user_get. Example: 'search_photos'. Optional.
Allowed values: search_photos, photo_get, random, download_trigger, and user_get.

query

Search text. Required on search_photos; optional on random. Example: office. Optional
here. Required for search_photos.
Allowed values: text.

page

1-based. Example: 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

per_page

1 to 30. Example: 10. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

orientation

Accepted values: landscape or portrait or squarish. search_photos / random. Optional.
Allowed values: landscape, portrait, and squarish.

id

photo_get / download_trigger REQUIRED. Example: LBI7cgqUqM8. Optional here. Required for
photo_get and download_trigger.
Allowed values: text.

count

random count. Example: 1. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

username

user_get REQUIRED. Example: anniespratt. Optional here. Required for user_get.
Allowed values: text.

color

search_photos color filter. Accepted values: black_and_white or black or white or yellow
or orange or red or purple or magenta or green or teal or blue.
https://unsplash.com/documentation Optional.
Allowed values: black_and_white, black, white, yellow, orange, red, purple, magenta, green, teal, and blue.

order_by

search_photos sort. Accepted values: relevant or latest. Default relevant. Optional.
Allowed values: relevant and latest.

Output port: output

The node returns one object on this port. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. Accepted values: 'ok'. Absent on failure. Example: 'ok'. Optional.
Allowed values: ok.

http_status

HTTP status from the provider. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Example: provider object. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: search_photos or
photo_get or random or download_trigger or user_get. Example: 'search_photos'. Required.
Allowed values: search_photos, photo_get, random, download_trigger, and user_get.
Default: search_photos.

Access Key

Unsplash Access Key. Header Authorization: Client-ID. Demo 50 req/h; production 1000
req/h after approval. https://unsplash.com/documentation/ Store this as a credential. Do
not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. =0 falls back to 25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Errors raise a workflow
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP
status code, REQUEST_FAILED); secrets are redacted.
