PUSHOVER

What this node is for

Pushover uses the Pushover Message API v1. Emergency priority has extra cost and quota.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Application token as a query parameter named token.

Calls go to https://api.pushover.net/1.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Pushover documents a message of at most 1024 characters and a title of at most 250
characters. Priority 2 is an emergency and requires retry and expire. The vendor also
accepts HTML styling, a time to live, attachments, and receipt polling. This node does
not send those. It sends message, title, priority, retry, expire, sound, device, and
url, and it does not poll receipts.

Operations

push
Send a notification to a user or group. The node calls POST
https://api.pushover.net/1/messages.json. Required: message. The body also includes
token, user, title, priority, retry, expire, sound, device, and url when those values
are set. The query string includes token. The body is JSON.

list-sounds
Sounds the app token may send (built-in + custom uploads). The node calls GET
https://api.pushover.net/1/sounds.json. The query string includes token.

Input port: input

This port is required. Send one object.
One Pushover operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: push and list-sounds. Default is push.

message
Notification body (required for push). Body, max 1024 UTF-8 characters.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Optional title. Title, max 250 characters (else the application name). Used when the
operation is push.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

priority
from -2 to 2. Emergency (2) requires retry at least 30 and expire at most 10800. -2
lowest, -1 low, 0 normal (default), 1 high, 2 emergency. Used when the operation is
push.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

retry
Emergency retry seconds (min 30). Seconds between emergency retries. Minimum 30. Used
when the operation is push.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

expire
Emergency expire seconds (max 10800). Seconds to keep retrying. Maximum 10800. Cap 50
retries regardless. Used when the operation is push.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

sound
Sound name from list-sounds. Sound key from list-sounds (or blank for the user's
default). Used when the operation is push.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

url
Request-body parameter url for operation: push. Supplementary URL, max 512 characters.
Used when the operation is push.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success.
Returned with the result. The value is text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when INPUT omits operation. listen/send-and-wait instruct the operator
to use message events.
Required. The value is one of the listed choices.
Allowed values: push and list-sounds. Default is push.

Application token
Stored as token. Pushover application API token. Query/body token. Do not put it on the
input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

user
Recipient user or group key (30 chars). Form/query user. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

device
Optional default device name. Optional default device name(s), comma-separated, max 25
chars each [A-Za-z0-9_-]. Override config device. Ignored when the user setting is a
non-Team group or a comma-separated multi-user list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. Blank or 0 uses 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.
