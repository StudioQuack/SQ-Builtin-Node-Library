LUMA

What this node is for

This node creates and checks Luma Dream Machine videos. Use it to start a generation, then read
that generation until it finishes or fails.

How it works

Poll get_generation = GET /generations/{id} until state completed/failed. Image keyframes use
HTTPS URLs (type file must be published to a URL Luma can fetch). The node sends api_key on the
Authorization header, using the prefix Bearer. Calls go to
https://api.lumalabs.ai/dream-machine/v1. Choose the operation in settings, or send operation on
the input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

generate_video
The call is POST /generations. Required on this operation: prompt. Body fields: prompt, model,
resolution, duration, aspect_ratio, loop, keyframes, concepts, callback_url.

get_generation
The call is GET /generations/{id}. Required on this operation: id.

Input port: input

This port is required. Send one object. generate_video requires prompt. Optional model,
resolution, duration, aspect_ratio, loop, keyframes, concepts. Image-to-video: keyframes.frame0
= {type:"image", url:"https://..."}. get_generation requires id. Do not put api_key here.
Example: {"prompt":"an old lady laughing
underwater","model":"ray-2","resolution":"720p","duration":"5s"}.

prompt
Text prompt for generate_video. Official prompt.
Optional. Text.
Allowed values: text, as described above.

keyframes
Official keyframes {frame0:{type,url}, frame1:{type,url}} for image-to-video.
Optional. An object.
Allowed values: an object, as described above.

id
Generation id path for get_generation.
Optional. Text.
Allowed values: text, as described above.

resolution
Official resolution. Typical: 720p or 1080p.
Optional. Text.
Allowed values: text, as described above.

duration
Official duration. Typical: 5s or 9s.
Optional. Text.
Allowed values: text, as described above.

aspect_ratio
Official aspect_ratio. Typical: 16:9 or 9:16 or 1:1.
Optional. Text.
Allowed values: text, as described above.

loop
Official loop.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

concepts
Official concepts [{key}].
Optional. A list.
Allowed values: a list, as described above.

callback_url
Official callback_url webhook for generate_video.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Create returns id + state (often dreaming). get_generation
returns assets.video when completed. A failed call raises an error the workflow can catch on an
error boundary.

status
Exact 'ok' on HTTP 2xx (generation may still be dreaming).
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code. Create is often 201.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (id, state, assets.video, failure_reason).
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Accepted values: generate_video or get_generation. Default
generate_video = POST /generations. Poll get_generation; do not treat create as the finished
video.
Required. A choice. The stored default is generate_video.
Allowed values: generate_video, get_generation.

API Key
The stored name is api_key. Luma API key from https://platform.lumalabs.ai/. Sent as
Authorization: Bearer. a secret stored on the node. Never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Model
The stored name is model. Default model id. Official docs list ray-2 and ray-flash-2. Put model
on input so it is sent in the JSON body.
Optional. Text. The stored default is ray-2.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-HTTP-call timeout. Default 60. Floor 1. Poll
get_generation for completion.
Optional. A number. The stored default is 60.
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
