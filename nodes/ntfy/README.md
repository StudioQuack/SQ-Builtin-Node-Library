ntfy

What this node is for
This node publishes a notification to an ntfy topic on ntfy.sh. It can also be the target of an inbound message event.

How it works
Publish sends POST https://ntfy.sh/{topic} with a JSON body. The access token is sent as a bearer token and stays on the node. There is no server address setting. This node always uses https://ntfy.sh. It does not call a server you host yourself.

The topic can be set on the input or on the node. Public topics on ntfy.sh are easy to guess. Use a token and a hard-to-guess topic when the message is private.

ntfy also accepts the same fields as HTTP headers. This node sends them in the JSON body: title, message, priority, tags, click, and attach.

listen does not open a live subscription. It is an inbound message event. Choose it when a message should start or catch the workflow. It does not stream notifications on this node.

Input port: input
This port is required. Send one object. Do not put the token here.

operation
Which call to run. Required on the input.
Default: publish.
Allowed values: publish, listen.
listen does not call ntfy over HTTP. Use a message event for inbound notifications.

topic
The topic name, used as the URL path. Text. Required for publish, either here or in the topic setting. Example: backups. Prefer a name that is hard to guess.

message
The notification text. Text. Optional. Example: Backup finished.

title
The notification title. Text. Optional. ntfy expects UTF-8. If a client shows question marks, the title has characters that client could not carry. This node sends JSON, which can carry those characters.

priority
How urgently the phone notifies. Number. Optional.
Default: 3.
Allowed values: a number from 1 to 5.
1 is the minimum, with no vibration and the notice folded away. 2 is low, with no vibration or sound. 3 is the normal notice. 4 is high, with a long vibration and a pop-over. 5 is the maximum, with a longer vibration and a pop-over. ntfy also accepts words such as min, low, default, high, and urgent. This field is a number, so send 1 through 5.

tags
Comma-separated tags. Text. Optional. Example: warning,loudspeaker. A tag that matches an emoji short name can show as an emoji. Other tags are listed under the notification.

click
A URL opened when the person taps the notification. Text. Optional.

attach
A URL of a file to attach. Text. Optional. This field is a link, not the file bytes.

Output port: output
You receive this object when ntfy returns a successful HTTP status. On failure the node raises an error instead. The token is never included.

status
Text. The word ok on HTTP success.

http_status
Number. The HTTP status from ntfy. Example: 200.

data
Object. The parsed JSON body, or the raw text when the body is not JSON.

Settings

Operation
Required. The call used when the input does not set operation.
Default: publish.
Allowed values: publish, listen.
listen tells you to use a message event. It does not subscribe by holding a connection open.

Access token
Required. Stored as access_token. An ntfy bearer token. Store it as a secret. The node text says a blank token is only for a public topic you intend anyone to write. This setting is required, so set a token. Do not put it on the input.

topic
Optional. Stored as topic. The default topic when the input does not send one. Public topics on ntfy.sh can be guessed. Use a token.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a blank value also uses 25.
Allowed values: a positive number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means publish has no topic on the input or on the node. AUTH_FAILED means the token was rejected or the topic is reserved. RATE_LIMITED means ntfy throttled the topic. An error named HTTP_ and a status code means ntfy returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A priority outside 1 through 5, or a click or attach value that is not a URL, is rejected by ntfy. listen does not deliver a stream of messages on the output by itself. Wire a message event if you need inbound notifications.
