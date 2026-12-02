WECOM

What this node is for

WeCom via the official WeChat Work (企业微信) API. Base https://qyapi.weixin.qq.com/cgi-bin.
https://developer.work.weixin.qq.com/document/path/90664. Not WeChat Official Account /
personal WeChat. China-region endpoints. Operator supplies a minted access_token
(query). Corp secrets are high privilege. OUTPUT is {status,http_status,data} or
{error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://qyapi.weixin.qq.com/cgi-bin. The Access token setting is sent as the
query parameter access_token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event. WeCom
calls are HTTPS JSON on qyapi.weixin.qq.com. The vendor says a response failed when
errcode is present and not 0, even if the HTTP status is 200. Check data.errcode when a
call looks empty or wrong.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

send-app-message

POST https://qyapi.weixin.qq.com/cgi-bin/message/send. No input field is marked
required. Body fields: touser, toparty, totag, msgtype, agentid, text, and content.
Query fields: access_token. Field placement: content is sent as text.content.

send-group-robot

POST https://qyapi.weixin.qq.com/cgi-bin/webhook/send. No input field is marked
required. Body fields: msgtype, text, markdown, and content. Query fields: key. Field
placement: content is sent as text.content.

get-user

GET https://qyapi.weixin.qq.com/cgi-bin/user/get. No input field is marked required.
Query fields: userid.

list-users

GET https://qyapi.weixin.qq.com/cgi-bin/user/simplelist. No input field is marked
required. Query fields: department_id and fetch_child.

create-user

POST https://qyapi.weixin.qq.com/cgi-bin/user/create. Requires userid and name. Body
fields: userid, name, department, mobile, and email.

update-user

POST https://qyapi.weixin.qq.com/cgi-bin/user/update. Requires userid. Body fields:
userid, name, department, mobile, and email.

delete-user

GET https://qyapi.weixin.qq.com/cgi-bin/user/delete. No input field is marked required.
Query fields: userid.

list-departments

GET https://qyapi.weixin.qq.com/cgi-bin/department/list. No input field is marked
required. Query fields: id.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One WeCom
operation. Set operation plus the fields that operation needs. Do not put secrets on
this port. Example: {"operation":"send-app-message"}.

operation

Which official call to run. Accepted values: send-app-message or send-group-robot or
get-user or list-users or create-user or update-user or delete-user or list-departments
or listen. Example: first verb. Required.
Allowed values: send-app-message, send-group-robot, get-user, list-users, create-user, update-user, delete-user, list-departments, and listen.

touser

Userids, pipe-separated, or @all. send-app-message. Example: User1 or User2. Optional.
Allowed values: User1 and User2.

msgtype

Accepted values: text or markdown or image or file or textcard or news. send-app-message
/ send-group-robot. Example: text. Optional.
Allowed values: text, markdown, image, file, textcard, and news.

userid

Corp member userid: required by create-user / update-user, query value for get-user /
delete-user. 1 to 64 characters. Example: zhangsan. Optional here. Required for
create-user and update-user.
Allowed values: text.

department_id

Department id. List-users can send it as a query parameter. Optional.
Allowed values: text.

key

Key. Send-group-robot can send it as a query parameter. Optional.
Allowed values: text.

toparty

Toparty. Send-app-message can send it in the JSON body. Optional.
Allowed values: text.

totag

Totag. Send-app-message can send it in the JSON body. Optional.
Allowed values: text.

agentid

Application agentid. send-app-message. Example: 1000002. Optional.
Allowed values: text.

text

Text payload object {content} for msgtype=text (send-app-message / send-group-robot).
Escape hatch; prefer content. Example: {"content":"Hello"}. Optional.
Allowed values: text.

content

Message text for msgtype=text on send-app-message / send-group-robot, sent as
text.content (required by WeCom for text messages; max 2048 bytes). Example: Hello team.
Optional.
Allowed values: text.

markdown

Markdown. Send-group-robot can send it in the JSON body. Optional.
Allowed values: text.

fetch_child

Fetch child. List-users can send it as a query parameter. Optional.
Allowed values: text.

name

Member name for create-user (required) / update-user, 1 to 64 characters. Example: Zhang
San. Optional here. Required for create-user.
Allowed values: text.

department

Department. Create-user can send it in the JSON body. update-user can send it in the
JSON body. Optional.
Allowed values: text.

mobile

Member mobile number for create-user / update-user. create-user needs mobile or email.
Example: 13800000000. Optional.
Allowed values: text.

email

Member email for create-user / update-user. create-user needs mobile or email. Example:
zhangsan@example.com. Optional.
Allowed values: text.

id

Id. List-departments can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Result object. Success: {status:'ok',
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Secrets never appear. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Present on HTTP success. Accepted values: ok. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when INPUT omits operation. Accepted values: send-app-message,
send-group-robot, get-user, list-users, create-user, update-user, delete-user,
list-departments, listen. Required.
Allowed values: send-app-message, send-group-robot, get-user, list-users, create-user, update-user, delete-user, list-departments, and listen.
Default: send-app-message.

Access token

Minted WeCom access_token (from corpid+corpsecret). Query access_token. StudioQuack
secret. Do not store corpsecret on INPUT. Never log. Never put on INPUT. Store this as a
credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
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
times out, raise the timeout setting or send a smaller request. Result object. Success:
{status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event
data on output. Secrets never appear. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
