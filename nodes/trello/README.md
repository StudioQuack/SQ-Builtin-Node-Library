TRELLO

What this node is for

Official Trello REST. Auth is query key+token (token is the secret; key is a config
string on every op via queryFrom). Atlassian developer terms. Official docs:
https://developer.atlassian.com/cloud/trello/rest/. OUTPUT is {status, http_status,
data} or {error}. Secrets never appear on OUTPUT.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.trello.com/1. The Token setting is sent as the query parameter
token. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings. A listen or trigger operation does not call the vendor. The input port is not
used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

board_create

POST https://api.trello.com/1/boards. Requires name. Query fields: key, name, desc, and
idOrganization.

board_get

GET https://api.trello.com/1/boards/{id}. Requires id. Path fields: id. Query fields:
key.

board_update

PUT https://api.trello.com/1/boards/{id}. Requires id. Path fields: id. Query fields:
key, name, desc, and closed.

board_delete

DELETE https://api.trello.com/1/boards/{id}. Requires id. Path fields: id. Query fields:
key.

list_create

POST https://api.trello.com/1/lists. Requires name and idBoard. Query fields: key, name,
idBoard, and pos.

list_get

GET https://api.trello.com/1/lists/{id}. Requires id. Path fields: id. Query fields:
key.

list_cards

GET https://api.trello.com/1/lists/{id}/cards. Requires id. Path fields: id. Query
fields: key.

list_update

PUT https://api.trello.com/1/lists/{id}. Requires id. Path fields: id. Query fields:
key, name, and closed.

list_archive

PUT https://api.trello.com/1/lists/{id}/closed. Requires id. Path fields: id. Query
fields: key and value.

card_create

POST https://api.trello.com/1/cards. Requires idList and name. Query fields: key,
idList, name, desc, due, pos, idMembers, and idLabels.

card_get

GET https://api.trello.com/1/cards/{id}. Requires id. Path fields: id. Query fields:
key.

card_update

PUT https://api.trello.com/1/cards/{id}. Requires id. Path fields: id. Query fields:
key, name, desc, idList, due, closed, pos, and idMembers.

card_delete

DELETE https://api.trello.com/1/cards/{id}. Requires id. Path fields: id. Query fields:
key.

comment_create

POST https://api.trello.com/1/cards/{id}/actions/comments. Requires id. Path fields: id.
Query fields: key and text.

comment_update

PUT https://api.trello.com/1/cards/{id}/actions/{idAction}/comments. Requires id and
idAction. Path fields: id and idAction. Query fields: key and text.

comment_delete

DELETE https://api.trello.com/1/cards/{id}/actions/{idAction}/comments. Requires id and
idAction. Path fields: id and idAction. Query fields: key.

checklist_create

POST https://api.trello.com/1/cards/{id}/checklists. Requires id. Path fields: id. Query
fields: key and name.

checklist_get

GET https://api.trello.com/1/checklists/{id}. Requires id. Path fields: id. Query
fields: key.

checklist_delete

DELETE https://api.trello.com/1/checklists/{id}. Requires id. Path fields: id. Query
fields: key.

label_create

POST https://api.trello.com/1/boards/{id}/labels. Requires id. Path fields: id. Query
fields: key, name, and color.

label_add

POST https://api.trello.com/1/cards/{id}/idLabels. Requires id and idLabel. Path fields:
id. Query fields: key, idLabel, and value.

label_remove

DELETE https://api.trello.com/1/cards/{id}/idLabels/{idLabel}. Requires id and idLabel.
Path fields: id and idLabel. Query fields: key.

attachment_add

POST https://api.trello.com/1/cards/{id}/attachments. Requires id. Path fields: id.
Query fields: key, url, and name.

attachment_list

GET https://api.trello.com/1/cards/{id}/attachments. Requires id. Path fields: id. Query
fields: key.

attachment_delete

DELETE https://api.trello.com/1/cards/{id}/attachments/{idAttachment}. Requires id and
idAttachment. Path fields: id and idAttachment. Query fields: key.

member_add

PUT https://api.trello.com/1/boards/{id}/members. Requires id. Path fields: id. Query
fields: key, email, and type.

member_remove

DELETE https://api.trello.com/1/boards/{id}/members/{idMember}. Requires id and
idMember. Path fields: id and idMember. Query fields: key.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Trello
official API call. Do not put secrets on this port. Example:
{"operation":"board_create"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. Accepted
values: 'board_create', 'board_get', 'board_update', 'board_delete', 'list_create',
'list_get', 'list_cards', 'list_update', 'list_archive', 'card_create', 'card_get',
'card_update', 'card_delete', 'comment_create', 'comment_update', 'comment_delete',
'checklist_create', 'checklist_get', 'checklist_delete', 'label_create', 'label_add',
'label_remove', 'attachment_add', 'attachment_list', 'attachment_delete', 'member_add',
'member_remove', 'listen'. Example: 'board_create'. Optional.
Allowed values: board_create, board_get, board_update, board_delete, list_create, list_get, list_cards, list_update, list_archive, card_create, card_get, card_update, card_delete, comment_create, comment_update, comment_delete, checklist_create, checklist_get, checklist_delete, label_create, label_add, label_remove, attachment_add, attachment_list, attachment_delete, member_add, member_remove, and listen.

name

Name. Board_create requires it as a query parameter. board_update can send it as a query
parameter. list_create requires it as a query parameter. list_update can send it as a
query parameter. card_create requires it as a query parameter. card_update can send it
as a query parameter. checklist_create can send it as a query parameter. label_create
can send it as a query parameter. 1 more operations also use it. Optional here. Required
for board_create, list_create, and card_create.
Allowed values: text.

key

Key. Board_create can send it as a query parameter. board_get can send it as a query
parameter. board_update can send it as a query parameter. board_delete can send it as a
query parameter. list_create can send it as a query parameter. list_get can send it as a
query parameter. list_cards can send it as a query parameter. list_update can send it as
a query parameter. 19 more operations also use it. Optional.
Allowed values: text.

desc

Desc. Board_create can send it as a query parameter. board_update can send it as a query
parameter. card_create can send it as a query parameter. card_update can send it as a
query parameter. Optional.
Allowed values: text.

idOrganization

IdOrganization. Board_create can send it as a query parameter. Optional.
Allowed values: text.

id

Id. Board_get requires it in the URL path. board_update requires it in the URL path.
board_delete requires it in the URL path. list_get requires it in the URL path.
list_cards requires it in the URL path. list_update requires it in the URL path.
list_archive requires it in the URL path. card_get requires it in the URL path. 16 more
operations also use it. Optional here. Required for board_get, board_update,
board_delete, list_get, list_cards, list_update, list_archive, and card_get.
Allowed values: text.

closed

Closed. Board_update can send it as a query parameter. list_update can send it as a
query parameter. card_update can send it as a query parameter. Optional.
Allowed values: text.

idBoard

IdBoard. List_create requires it as a query parameter. Optional here. Required for
list_create.
Allowed values: text.

value

Value. List_archive can send it as a query parameter. label_add can send it as a query
parameter. Optional.
Allowed values: text.

idList

IdList. Card_create requires it as a query parameter. card_update can send it as a query
parameter. Optional here. Required for card_create.
Allowed values: text.

text

Text. Comment_create can send it as a query parameter. comment_update can send it as a
query parameter. Optional.
Allowed values: text.

idAction

IdAction. Comment_update requires it in the URL path. comment_delete requires it in the
URL path. Optional here. Required for comment_update and comment_delete.
Allowed values: text.

color

Color. Label_create can send it as a query parameter. Optional.
Allowed values: text.

idLabel

IdLabel. Label_add requires it as a query parameter. label_remove requires it in the URL
path. Optional here. Required for label_add and label_remove.
Allowed values: text.

url

Url. Attachment_add can send it as a query parameter. Optional.
Allowed values: text.

idAttachment

IdAttachment. Attachment_delete requires it in the URL path. Optional here. Required for
attachment_delete.
Allowed values: text.

email

Email. Member_add can send it as a query parameter. Optional.
Allowed values: text.

type

Type. Member_add can send it as a query parameter. Optional.
Allowed values: text.

idMember

IdMember. Member_remove requires it in the URL path. Optional here. Required for
member_remove.
Allowed values: text.

due

Card due datetime ISO8601. card_create / card_update. Example: 2026-01-20T17:00:00.000Z.
https://developer.atlassian.com/cloud/trello/rest/api-group-cards/ Optional.
Allowed values: text.

pos

Position on the list/board. card_create/update and list_create. Accepted: top or bottom
or a positive number. Example: top. Optional.
Allowed values: top and bottom.

idMembers

Comma-separated member ids to assign. card_create / card_update. Example: 51e5.,51e6.
Optional.
Allowed values: text.

idLabels

Comma-separated label ids to attach on card_create. Example: 51e5. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. node result object. Success: status='ok',
http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}.
Inbound webhook events (:listen) emit normalized event data on output. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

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
values: board_create, board_get, board_update, board_delete, list_create, list_get,
list_cards, list_update, list_archive, card_create, card_get, card_update, card_delete,
comment_create, comment_update, comment_delete, checklist_create, checklist_get,
checklist_delete, label_create, label_add, label_remove, attachment_add,
attachment_list, attachment_delete, member_add, member_remove, listen. Default:
board_create. Example: board_create. Required.
Allowed values: board_create, board_get, board_update, board_delete, list_create, list_get, list_cards, list_update, list_archive, card_create, card_get, card_update, card_delete, comment_create, comment_update, comment_delete, checklist_create, checklist_get, checklist_delete, label_create, label_add, label_remove, attachment_add, attachment_list, attachment_delete, member_add, member_remove, and listen.
Default: board_create.

Token

Provider credential for auth.type=query (configKey token). REQUIRED secret, StudioQuack
secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Store this as a credential. Do not send it on the input.
Allowed values: a secret.

Key

Trello API key (query param key). Required with token. Example: 'a1b2c3…'. Optional.
Allowed values: text.

Timeout (seconds)

Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative →
25. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. node result object.
Success: status='ok', http_status, data (parsed JSON). Example:
{"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit
normalized event data on output. Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.
