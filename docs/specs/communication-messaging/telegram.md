TELEGRAM

What this node is for

Telegram uses the Telegram Bot API. Canonical messaging node; social-media.md is
discovery only, same folder nodes/telegram. Attachments use type file (ref-id).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node does not send an authorization header for the bot_token. That value is placed
where each operation lists it, such as the path or the body.

Calls go to https://api.telegram.org.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Inbound calls are checked against the shared secret in settings. The secret is read from
the x-telegram-bot-api-secret-token header.

Operations

send-message
Text. chat_id + text (1, 4096). The node calls POST
https://api.telegram.org/bot{bot_token}/sendMessage. Text in braces is filled from the
setting or the input field with that name. Required: chat_id and text. The body also
includes parse_mode and reply_to_message_id when those values are set. The body is JSON.

send-photo
Photo. photo = file ref-id or Telegram file_id string. The node calls POST
https://api.telegram.org/bot{bot_token}/sendPhoto. Text in braces is filled from the
setting or the input field with that name. Required: chat_id. The body also includes
photo and caption when those values are set. The body is JSON.

send-document
General file. The node calls POST https://api.telegram.org/bot{bot_token}/sendDocument.
Text in braces is filled from the setting or the input field with that name. Required:
chat_id. The body also includes document and caption when those values are set. The body
is JSON.

send-audio
Music (tags, duration). The node calls POST
https://api.telegram.org/bot{bot_token}/sendAudio. Text in braces is filled from the
setting or the input field with that name. Required: chat_id. The body also includes
audio and caption when those values are set. The body is JSON.

send-video
Video. The node calls POST https://api.telegram.org/bot{bot_token}/sendVideo. Text in
braces is filled from the setting or the input field with that name. Required: chat_id.
The body also includes video and caption when those values are set. The body is JSON.

send-animation
GIF/H.264 without sound. The node calls POST
https://api.telegram.org/bot{bot_token}/sendAnimation. Text in braces is filled from the
setting or the input field with that name. Required: chat_id. The body also includes
animation and caption when those values are set. The body is JSON.

send-sticker
WebP/TGS/WEBM sticker. The node calls POST
https://api.telegram.org/bot{bot_token}/sendSticker. Text in braces is filled from the
setting or the input field with that name. Required: chat_id. The body also includes
sticker when those values are set. The body is JSON.

send-location
latitude, longitude. The node calls POST
https://api.telegram.org/bot{bot_token}/sendLocation. Text in braces is filled from the
setting or the input field with that name. Required: chat_id, latitude, and longitude.
The body is JSON.

send-media-group
2, 10 items (InputMedia). Each media is file or file_id. The node calls POST
https://api.telegram.org/bot{bot_token}/sendMediaGroup. Text in braces is filled from
the setting or the input field with that name. Required: chat_id and media. The body is
JSON.

send-chat-action
Typing/upload indicators. The node calls POST
https://api.telegram.org/bot{bot_token}/sendChatAction. Text in braces is filled from
the setting or the input field with that name. Required: chat_id and action. The body is
JSON.

edit-message
Edit bot messages. The node calls POST
https://api.telegram.org/bot{bot_token}/editMessageText. Text in braces is filled from
the setting or the input field with that name. Required: text. The body also includes
chat_id, message_id, inline_message_id, and parse_mode when those values are set. The
body is JSON.

delete-message
Delete. The node calls POST https://api.telegram.org/bot{bot_token}/deleteMessage. Text
in braces is filled from the setting or the input field with that name. Required:
chat_id and message_id. The body is JSON.

pin-message
Pin. The node calls POST https://api.telegram.org/bot{bot_token}/pinChatMessage. Text in
braces is filled from the setting or the input field with that name. Required: chat_id
and message_id. The body is JSON.

unpin-message
Unpin one and all. The node calls POST
https://api.telegram.org/bot{bot_token}/unpinChatMessage. Text in braces is filled from
the setting or the input field with that name. Required: chat_id. The body also includes
message_id when those values are set. The body is JSON.

get-file
Metadata + optional download to platform file. The node calls GET
https://api.telegram.org/bot{bot_token}/getFile. Text in braces is filled from the
setting or the input field with that name. Required: file_id. The query string includes
file_id.

get-chat
Chat object. The node calls GET https://api.telegram.org/bot{bot_token}/getChat. Text in
braces is filled from the setting or the input field with that name. Required: chat_id.
The query string includes chat_id.

get-chat-administrators
Admins. The node calls GET
https://api.telegram.org/bot{bot_token}/getChatAdministrators. Text in braces is filled
from the setting or the input field with that name. Required: chat_id. The query string
includes chat_id.

get-chat-member
One member. The node calls GET https://api.telegram.org/bot{bot_token}/getChatMember.
Text in braces is filled from the setting or the input field with that name. Required:
chat_id and user_id. The query string includes chat_id and user_id.

leave-chat
Bot leaves. The node calls POST https://api.telegram.org/bot{bot_token}/leaveChat. Text
in braces is filled from the setting or the input field with that name. Required:
chat_id. The body is JSON.

set-chat-title
Title. The node calls POST https://api.telegram.org/bot{bot_token}/setChatTitle. Text in
braces is filled from the setting or the input field with that name. Required: chat_id
and title. The body is JSON.

set-chat-description
Description. The node calls POST
https://api.telegram.org/bot{bot_token}/setChatDescription. Text in braces is filled
from the setting or the input field with that name. Required: chat_id. The body also
includes description when those values are set. The body is JSON.

answer-callback-query
ACK inline button. The node calls POST
https://api.telegram.org/bot{bot_token}/answerCallbackQuery. Text in braces is filled
from the setting or the input field with that name. Required: callback_query_id. The
body also includes text and show_alert when those values are set. The body is JSON.

answer-inline-query
Inline mode results. The node calls POST
https://api.telegram.org/bot{bot_token}/answerInlineQuery. Text in braces is filled from
the setting or the input field with that name. Required: inline_query_id and results.
The body is JSON.

listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
One Telegram operation. Set operation plus the fields that operation needs.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: send-message (Send Message), send-photo (Send Photo), send-document
(Send Document), send-audio (Send Audio), send-video (Send Video), send-animation (Send
Animation), send-sticker (Send Sticker), send-location (Send Location), send-media-group
(Send Media Group), send-chat-action (Send Chat Action), edit-message (Edit Message),
delete-message (Delete Message), pin-message (Pin Message), unpin-message (Unpin
Message), get-file (Get File), get-chat (Get Chat), get-chat-administrators (Get Chat
Administrators), get-chat-member (Get Chat Member), leave-chat (Leave Chat),
set-chat-title (Set Chat Title), set-chat-description (Set Chat Description),
answer-callback-query (Answer Callback Query), answer-inline-query (Answer Inline
Query), listen (Listen (Incoming)). Default is send-message.

chat_id
Chat id or @username. Bots cannot DM users who have not started them. Integer id, -100.
groups, or @channelusername. Chat id. Required for send-message, send-photo,
send-document, send-audio, send-video, send-animation, send-sticker, send-location,
send-media-group, send-chat-action, delete-message, pin-message, unpin-message,
get-chat, get-chat-administrators, get-chat-member, leave-chat, set-chat-title, and
set-chat-description.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

text
Message text (send-message and edit-message). 1, 4096 chars. New text. Toast. Required
for send-message and edit-message.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

message_id
Message id for edit/delete/pin/unpin. Integer as Telegram requires. Required for
delete-message and pin-message.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

file_id
Telegram file_id for get-file. Reuse a Telegram file_id (no re-upload). From a Message.
Telegram file_id for reuse. Required for get-file.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

latitude
Latitude for send-location. Required for send-location.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

longitude
Longitude for send-location. Required for send-location.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

parse_mode
HTML, Markdown, MarkdownV2. Markdown (legacy). Used when the operation is send-message
and edit-message.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

callback_query_id
Callback query id to answer. From Update. Required for answer-callback-query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

inline_query_id
Inline query id to answer. From Update. Required for answer-inline-query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reply_to_message_id
send-message reply_to_message_id (integer message id). Used when the operation is
send-message.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

photo
Request-body parameter photo for operation: send-photo. Used when the operation is
send-photo.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

caption
Request-body parameter caption for operations: send-photo, send-document, send-audio,
send-video, send-animation. 0, 1024. New caption. Used when the operation is send-photo,
send-document, send-audio, send-video, and send-animation.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

document
Request-body parameter document for operation: send-document. Used when the operation is
send-document.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

audio
Request-body parameter audio for operation: send-audio. Used when the operation is
send-audio.
Optional. The value is a file.
Allowed values: a file. Leave it empty to omit it.

video
Request-body parameter video for operation: send-video. Used when the operation is
send-video.
Optional. The value is a file.
Allowed values: a file. Leave it empty to omit it.

animation
Request-body parameter animation for operation: send-animation. Used when the operation
is send-animation.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sticker
Request-body parameter sticker for operation: send-sticker. Used when the operation is
send-sticker.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

media
JSON array of 2, 10 InputMedia objects for send-media-group (required). Each item:
{type: photo, video, document, audio, media: file_id or HTTPS URL, caption?}. Example:
[{"type":"photo", "media":"https://example.com/a.jpg"}, {"type":"photo",
"media":"https://example.com/b.jpg"}]. Required for send-media-group.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

action
Chat action for send-chat-action (required). Example: typing. Required for
send-chat-action.
Optional. The value is text.
Allowed values: typing, upload_photo, record_video, upload_video, record_voice,
upload_voice, upload_document, choose_sticker, find_location, record_video_note,
upload_video_note. Leave it empty to omit it.

inline_message_id
Request-body parameter inline_message_id for operation: edit-message. Alternative to
chat_id+message_id. Used when the operation is edit-message.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

user_id
Target user ID for get-chat-member (required). Example: 123456789. Required for
get-chat-member.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
New chat title for set-chat-title (required), 1, 128 characters. Example: Release Team.
Required for set-chat-title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

description
Request-body parameter description for operation: set-chat-description. Used when the
operation is set-chat-description.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

show_alert
answer-callback-query show_alert. true shows a popup instead of a toast. Used when the
operation is answer-callback-query.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

results
JSON array of up to 50 InlineQueryResult objects for answer-inline-query (required).
Example: [{"type":"article", "id":"1", "title":"Hi",
"input_message_content":{"message_text":"Hello"}}]. Required for answer-inline-query.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success.
Returned with the result. The value is text.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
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
Default operation when INPUT omits operation. Selecting listen reveals webhook_key (the
webhook key) and provider verification fields (secret_token), blocks the input port, and
compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: send-message (Send Message), send-photo (Send Photo), send-document
(Send Document), send-audio (Send Audio), send-video (Send Video), send-animation (Send
Animation), send-sticker (Send Sticker), send-location (Send Location), send-media-group
(Send Media Group), send-chat-action (Send Chat Action), edit-message (Edit Message),
delete-message (Delete Message), pin-message (Pin Message), unpin-message (Unpin
Message), get-file (Get File), get-chat (Get Chat), get-chat-administrators (Get Chat
Administrators), get-chat-member (Get Chat Member), leave-chat (Leave Chat),
set-chat-title (Set Chat Title), set-chat-description (Set Chat Description),
answer-callback-query (Answer Callback Query), answer-inline-query (Answer Inline
Query), listen (Listen (Incoming)). Default is send-message.

bot_token
Bot token from BotFather (123:ABC). Path /bot{bot_token}/. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for each official HTTPS call. Positive
integer. Default 25. Blank or 0 uses 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Webhook Secret Token
Stored as secret_token. Provider webhook secret verified in constant time against
inbound header X-Telegram-Bot-Api-Secret-Token. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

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

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
