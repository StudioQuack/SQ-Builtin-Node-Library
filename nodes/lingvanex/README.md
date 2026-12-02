LINGVANEX

What this node is for

This node translates text with LingvaNex. The Authorization header is the API key itself.

How it works

POST https://api-b2b.backenster.com/b1/api/v3/translate. Auth: Authorization header = API key
(no Bearer prefix). The node sends api_key on the Authorization header. Calls go to
https://api-b2b.backenster.com/b1/api/v3. Choose the operation in settings, or send operation on
the input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

translate
The call is POST /translate. Required on this operation: to, data. Body fields: platform, from,
to, data, translateMode, enableTransliteration.

translate
The call is POST /translate. Required on this operation: to, data. Body fields: platform, from,
to, data, translateMode, enableTransliteration.

Input port: input

This port is required. Send one object. Official translate JSON. to and data are required.
platform must be api. Do not put api_key here. Example:
{"platform":"api","from":"en_GB","to":"es_ES","data":"Hello"}.

platform
Official platform. Typical: api. translate.
Optional. Text.
Allowed values: text, as described above.

from
Source language code. Official from. Empty = auto-detect. Example: en.
Optional. Text.
Allowed values: text, as described above.

to
Target language code. Official to. Required. Example: es.
Optional. Text.
Allowed values: text, as described above.

data
Text to translate. Official data. Required. Example: Hello world.
Optional. Text.
Allowed values: text, as described above.

translateMode
Official translateMode. Typical: html or text.
Optional. Text.
Allowed values: text, as described above.

enableTransliteration
Official enableTransliteration.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (translated result).
A failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (translated result).
Optional. An object.
Allowed values: an object, as described above.

Settings

API key
The stored name is api_key. LingvaNex Dashboard API key. Sent as Authorization (raw key, no
Bearer). a secret stored on the node. Never on input. Never logged. Account:
https://account.lingvanex.com/registration/
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. HTTP timeout. Default 25. Floor 1.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
