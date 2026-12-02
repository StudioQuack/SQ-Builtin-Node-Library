WHIMSICAL

What this node is for

Official Whimsical API is limited beta, read-only, OAuth 2.1, support approval required.
Catalog card_create/card_update are not on the published surface, omitted. Endpoints are
RPC-style POST. Official docs: https://whimsical.com/learn/integrations/api. OUTPUT is
{status, http_status, data} or {error}. Secrets never appear on OUTPUT.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://whimsical.com/api/v1. The Access Token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. The published Whimsical API is a limited read-only beta and
uses OAuth 2.1. The published calls are POST /users.get, POST /teams.list, POST
/files.list, and POST /files.get. This node runs only the operations listed below.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

board_get

POST https://whimsical.com/api/v1/files.get. No input field is marked required. Body
fields: id.

board_list

POST https://whimsical.com/api/v1/files.list. No input field is marked required. Body
fields: parentId.

users_get

POST https://whimsical.com/api/v1/users.get. No input field is marked required. Body
fields: id.

teams_list

POST https://whimsical.com/api/v1/teams.list. No input field is marked required.

comments_list

POST https://whimsical.com/api/v1/comments.list. No input field is marked required. Body
fields: itemId.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Whimsical
official API call. Do not put secrets on this port. Example: {"operation":"board_get"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted
values: 'board_get', 'board_list', 'users_get', 'teams_list', 'comments_list'.
listen/trigger/webhook_listen never open a socket, they return an error telling you to
use a workflow message event. Example: 'board_get'. Optional.
Allowed values: board_get, board_list, users_get, teams_list, and comments_list.

id

File or user id. board_get / users_get. Example: a Whimsical file id. Optional.
Allowed values: text.

parentId

Parent folder id for board_list. Omit for the workspace root. Optional.
Allowed values: text.

itemId

Item id for comments_list. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. node result object. Success: status='ok',
http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. Accepted values: 'ok'. Example: 'ok'. Optional.
Allowed values: ok.

http_status

Provider HTTP status code. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default official API call for this instance when input.operation is blank. Accepted
values: board_get, board_list, users_get, teams_list, comments_list. Default: board_get.
Example: board_get. Required.
Allowed values: board_get, board_list, users_get, teams_list, and comments_list.
Default: board_get.

Access Token

Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret,
StudioQuack secret binding only; never put this on INPUT. Never logged. Example:
'redacted-token'. Store this as a credential. Do not send it on the input.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative →
25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. node result object.
Success: status='ok', http_status, data (parsed JSON). Example:
{"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
