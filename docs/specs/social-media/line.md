LINE

What this node is for

LINE, LINE Messaging API. LINE via the official LINE Messaging API. Base https://api.line.me/v2.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting channel_access_token is sent as Authorization Bearer. The service address starts at https://api.line.me/v2. Docs: https://developers.line.biz/en/reference/messaging-api/. LINE Notify ended 2025-04-01, do not implement Notify. Canonical vs social-media.md Line row, same node. the engine (the operation list). OUTPUT is {status,http_status,data} or {error}. LINE Notify is retired. This node uses the LINE Messaging API only.

The calls you can run

push-message
Push Message. Method POST. Path /bot/message/push. The call requires to. Body fields: to, messages, and notificationDisabled. The body is sent as application/json.

reply-message
Reply Message. Method POST. Path /bot/message/reply. The call requires replyToken. Body fields: replyToken, messages, and notificationDisabled. The body is sent as application/json.

multicast
Multicast. Method POST. Path /bot/message/multicast. The call requires to. Body fields: to, messages, and notificationDisabled. The body is sent as application/json.

broadcast
Broadcast. Method POST. Path /bot/message/broadcast. Body fields: messages and notificationDisabled. The body is sent as application/json.

get-profile
Get Profile. Method GET. Path /bot/profile/{userId}. The call requires userId. The body is sent as application/json.

get-content
Get Content. Method GET. Path /bot/message/{messageId}/content. The call requires messageId. The body is sent as application/json.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One LINE operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"push-message"}.

operation
Which official call to run. Accepted values: push-message, reply-message, multicast, broadcast, get-profile, get-content, listen. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: first verb.
Required.
Allowed values: push-message (Push Message), reply-message (Reply Message), multicast, broadcast, get-profile (Get Profile), get-content (Get Content), or listen (Listen (Incoming)). Default is push-message.

to
User, group, or room id for push-message; list of user ids for multicast. Official to.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

replyToken
Webhook reply token for reply-message. Official replyToken. Single use.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

messages
LINE Messaging API messages [{type, text, …}]. type Accepted typical: text, image, video, audio, sticker, location, flex. Max 5.
Optional.
Allowed values: a list. Default is an empty list.

userId
User id path for get-profile.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

messageId
Message id path for get-content.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

notificationDisabled
Official notificationDisabled. Suppresses device notification on push/reply/multicast/broadcast.
Optional.
Allowed values: yes or no. Default is no.

Output port: output

This port is required. You receive one object. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events () emit normalized event data on output. Secrets never appear. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when INPUT omits operation. Accepted values: push-message, reply-message, multicast, broadcast, get-profile, get-content, listen. Selecting listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: push-message (Push Message), reply-message (Reply Message), multicast, broadcast, get-profile (Get Profile), get-content (Get Content), or listen (Listen (Incoming)). Default is push-message.

Channel access token
LINE channel access token. Header Authorization: Bearer. StudioQuack secret. Never log. Never put on INPUT.
Required.
Allowed values: the secret value.

Channel Secret
LINE channel secret for listen webhook x-line-signature verification (StudioQuack secret). Never log. Never put on INPUT.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
