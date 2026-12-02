LUMA

What this node is for
Official Luma Dream Machine API at https://api.lumalabs.ai/dream-machine/v1.
generate_video = POST /generations (returns generation id).

How it works
Poll get_generation = GET /generations/{id} until state completed/failed. this node.
Auth is StudioQuack secret api_key as Authorization Bearer. Image keyframes use HTTPS
URLs (type file must be published to a URL Luma can fetch). Docs:
https://docs.lumalabs.ai/docs/video-generation. Terms: https://lumalabs.ai/legal/tos.
Never log api_key. Video URL is on assets.video when completed. The usual host is
https://api.lumalabs.ai/dream-machine/v1. The api_key setting is sent in the
Authorization header as a bearer token. If timeout_seconds is empty, the call waits 60
seconds. Each operation does one call. The public Luma video page also documents camera
concepts, listing generations, and deleting a generation, and it points at a newer Luma
Agents API. This node calls Dream Machine generate and get generation.

generate_video
Sends POST https://api.lumalabs.ai/dream-machine/v1/generations. This call needs prompt.

get_generation
Sends GET https://api.lumalabs.ai/dream-machine/v1/generations/{id}. This call needs id.

Input port: input
This port is required. generate_video requires prompt. Optional model, resolution,
duration, aspect_ratio, loop, keyframes, concepts. Image-to-video: keyframes.frame0 =
{type:"image", url:"https://..."}. get_generation requires id. Do not put api_key here.
Example: {"prompt":"an old lady laughing
underwater","model":"ray-2","resolution":"720p","duration":"5s"}.

prompt
Text prompt for generate_video. Official prompt. Required.
This field is optional.
Allowed values: any text.

keyframes
Official keyframes {frame0:{type,url}, frame1:{type,url}} for image-to-video.
This field is optional. The default is an empty object.
Allowed values: an object.

id
Generation id path for get_generation.
This field is optional.
Allowed values: any text.

resolution
Official resolution. Typical: 720p, 1080p.
This field is optional.
Allowed values: any text.

duration
Official duration. Typical: 5s, 9s.
This field is optional.
Allowed values: any text.

aspect_ratio
Official aspect_ratio. Typical: 16:9, 9:16, 1:1.
This field is optional.
Allowed values: any text.

loop
Official loop.
This field is optional. The default is false.
Allowed values: yes or no.

concepts
Official concepts [{key}].
This field is optional. The default is an empty list.
Allowed values: a list.

callback_url
Official callback_url webhook for generate_video.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Create returns id + state (often dreaming). get_generation
returns assets.video when completed. Errors raise a BPMN error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets
are redacted.

status
Exact 'ok' on HTTP 2xx (generation may still be dreaming).
This field is optional.
Allowed values: any text.

http_status
Upstream status code. Create is often 201.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (id, state, assets.video, failure_reason).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: generate_video, get_generation. Default generate_video = POST /generations. Poll
get_generation; do not treat create as the finished video.
This setting is required. The default is generate_video.
Allowed values: generate_video or get_generation.

API Key
Stored name: api_key. Luma API key from https://platform.lumalabs.ai/. Sent as
Authorization: Bearer. StudioQuack secret. Never logged.
This setting is required.
Allowed values: a secret value.

Model
Default model id. Official docs list ray-2 and ray-flash-2. Put model on INPUT so it is
sent in the JSON body.
This setting is optional. The default is ray-2.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. Per-HTTP-call timeout. Default 60. Floor 1. Poll
get_generation for completion.
This setting is optional. The default is 60.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
