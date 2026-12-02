Telegram

What this node is for

Telegram via the official Telegram Bot API. Base Canonical messaging node; social-media.md is discovery only. Same folder nodes/telegram. Receives setWebhook HTTPS push deliveries verified with X-Telegram-Bot-Api-Secret-Token (getUpdates long-poll is not opened). This node (the operation list). OUTPUT is {status,http_status,data} or {error}. Attachments use type file (ref-id). Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification secret (secret_token) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.telegram.org. The node does not use an Authorization scheme. The bot_token setting is applied in the path, the body, or the form, depending on the operation.

Telegram documents the bot token inside the request path. For sendMessage, text is from 1 to 4096 characters. This node places the bot token from the setting into the path.

Operations

send-message

Sends POST to /bot{bot_token}/sendMessage. Required input: chat_id, text. Body fields: chat_id, text, parse_mode, reply_to_message_id. Body format: application/json.

send-photo

Sends POST to /bot{bot_token}/sendPhoto. Required input: chat_id. Body fields: chat_id, photo, caption. Body format: application/json.

send-document

Sends POST to /bot{bot_token}/sendDocument. Required input: chat_id. Body fields: chat_id, document, caption. Body format: application/json.

send-audio

Sends POST to /bot{bot_token}/sendAudio. Required input: chat_id. Body fields: chat_id, audio, caption. Body format: application/json.

send-video

Sends POST to /bot{bot_token}/sendVideo. Required input: chat_id. Body fields: chat_id, video, caption. Body format: application/json.

send-animation

Sends POST to /bot{bot_token}/sendAnimation. Required input: chat_id. Body fields: chat_id, animation, caption. Body format: application/json.

send-sticker

Sends POST to /bot{bot_token}/sendSticker. Required input: chat_id. Body fields: chat_id, sticker. Body format: application/json.

send-location

Sends POST to /bot{bot_token}/sendLocation. Required input: chat_id, latitude, longitude. Body fields: chat_id, latitude, longitude. Body format: application/json.

send-media-group

Sends POST to /bot{bot_token}/sendMediaGroup. Required input: chat_id, media. Body fields: chat_id, media. Body format: application/json.

send-chat-action

Sends POST to /bot{bot_token}/sendChatAction. Required input: chat_id, action. Body fields: chat_id, action. Body format: application/json.

edit-message

Sends POST to /bot{bot_token}/editMessageText. Required input: text. Body fields: chat_id, message_id, inline_message_id, text, parse_mode. Body format: application/json.

delete-message

Sends POST to /bot{bot_token}/deleteMessage. Required input: chat_id, message_id. Body fields: chat_id, message_id. Body format: application/json.

pin-message

Sends POST to /bot{bot_token}/pinChatMessage. Required input: chat_id, message_id. Body fields: chat_id, message_id. Body format: application/json.

unpin-message

Sends POST to /bot{bot_token}/unpinChatMessage. Required input: chat_id. Body fields: chat_id, message_id. Body format: application/json.

get-file

Sends GET to /bot{bot_token}/getFile. Required input: file_id. Query fields: file_id. Body format: application/json.

get-chat

Sends GET to /bot{bot_token}/getChat. Required input: chat_id. Query fields: chat_id. Body format: application/json.

get-chat-administrators

Sends GET to /bot{bot_token}/getChatAdministrators. Required input: chat_id. Query fields: chat_id. Body format: application/json.

get-chat-member

Sends GET to /bot{bot_token}/getChatMember. Required input: chat_id, user_id. Query fields: chat_id, user_id. Body format: application/json.

leave-chat

Sends POST to /bot{bot_token}/leaveChat. Required input: chat_id. Body fields: chat_id. Body format: application/json.

set-chat-title

Sends POST to /bot{bot_token}/setChatTitle. Required input: chat_id, title. Body fields: chat_id, title. Body format: application/json.

set-chat-description

Sends POST to /bot{bot_token}/setChatDescription. Required input: chat_id. Body fields: chat_id, description. Body format: application/json.

answer-callback-query

Sends POST to /bot{bot_token}/answerCallbackQuery. Required input: callback_query_id. Body fields: callback_query_id, text, show_alert. Body format: application/json.

answer-inline-query

Sends POST to /bot{bot_token}/answerInlineQuery. Required input: inline_query_id, results. Body fields: inline_query_id, results. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One Telegram operation. Set operation plus the fields that operation needs. Do not put secrets on this port. File payloads are type file. Example: {"operation":"send-message"}.

operation
Which official call to run. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
Required.
Allowed values: send-message, send-photo, send-document, send-audio, send-video, send-animation, send-sticker, send-location, send-media-group, send-chat-action, edit-message, delete-message, pin-message, unpin-message, get-file, get-chat, get-chat-administrators, get-chat-member, leave-chat, set-chat-title, set-chat-description, answer-callback-query, answer-inline-query, or listen.

chat_id
Chat id or @username. Bots cannot DM users who have not started them. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

text
Message text (send-message / edit-message). Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

message_id
Message id for edit/delete/pin/unpin. Integer as Telegram requires.
Optional.
Allowed values: a number.

file_id
Telegram file_id for get-file. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

latitude
Latitude for send-location. Purpose: operation input. Omit when unused.
Optional.
Allowed values: a number.

longitude
Longitude for send-location. Purpose: operation input. Omit when unused.
Optional.
Allowed values: a number.

parse_mode
HTML or Markdown or MarkdownV2. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

callback_query_id
Callback query id to answer. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

inline_query_id
Inline query id to answer. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

reply_to_message_id
send-message reply_to_message_id (integer message id).
Optional.
Allowed values: a number.

photo
Request-body parameter photo for operation: send-photo.
Optional.
Allowed values: text.

caption
Request-body parameter caption for operations: send-photo, send-document, send-audio, send-video, send-animation.
Optional.
Allowed values: text.

document
Request-body parameter document for operation: send-document.
Optional.
Allowed values: an object.

audio
Request-body parameter audio for operation: send-audio.
Optional.
Allowed values: a file.

video
Request-body parameter video for operation: send-video.
Optional.
Allowed values: a file.

animation
Request-body parameter animation for operation: send-animation.
Optional.
Allowed values: text.

sticker
Request-body parameter sticker for operation: send-sticker.
Optional.
Allowed values: text.

media
JSON array of 2, 10 InputMedia objects for send-media-group (required). Each item: {type: photo or video or document or audio, media: file_id or HTTPS URL, caption?}. Example: [{"type":"photo","media":".
Optional.
Allowed values: an object.

action
Chat action for send-chat-action (required). Example: typing.
Optional.
Allowed values: typing, upload_photo, record_video, upload_video, record_voice, upload_voice, upload_document, choose_sticker, find_location, record_video_note, or upload_video_note.

inline_message_id
Request-body parameter inline_message_id for operation: edit-message.
Optional.
Allowed values: text.

user_id
Target user ID for get-chat-member (required). Example: 123456789.
Optional.
Allowed values: text.

title
New chat title for set-chat-title (required), 1, 128 characters. Example: Release Team.
Optional.
Allowed values: text.

description
Request-body parameter description for operation: set-chat-description.
Optional.
Allowed values: text.

show_alert
answer-callback-query show_alert. true shows a popup instead of a toast.
Optional.
Allowed values: true or false.

results
JSON array of up to 50 InlineQueryResult objects for answer-inline-query (required). Example: [{"type":"article","id":"1","title":"Hi","input_message_content":{"message_text":"Hello"}}].
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (secret_token), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: send-message.
Allowed values: send-message:Send Message, send-photo:Send Photo, send-document:Send Document, send-audio:Send Audio, send-video:Send Video, send-animation:Send Animation, send-sticker:Send Sticker, send-location:Send Location, send-media-group:Send Media Group, send-chat-action:Send Chat Action, edit-message:Edit Message, delete-message:Delete Message, pin-message:Pin Message, unpin-message:Unpin Message, get-file:Get File, get-chat:Get Chat, get-chat-administrators:Get Chat Administrators, get-chat-member:Get Chat Member, leave-chat:Leave Chat, set-chat-title:Set Chat Title, set-chat-description:Set Chat Description, answer-callback-query:Answer Callback Query, answer-inline-query:Answer Inline Query, or listen:Listen (Incoming):listen.

bot_token
Bot token from BotFather (123:ABC). Path /bot{bot_token}/…. StudioQuack secret.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (./runtime/message-events/) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional.
Allowed values: a webhook key for this environment.

Webhook Secret Token
Provider webhook secret verified in constant time against inbound header X-Telegram-Bot-Api-Secret-Token. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
