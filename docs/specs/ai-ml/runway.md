RUNWAY

What this node is for
Official Runway Dev Tasks API at https://api.dev.runwayml.com. generate_video = POST
/v1/text_to_video.

How it works
image_to_video = POST /v1/image_to_video. Poll get_task = GET /v1/tasks/{id}. this node.
Auth: StudioQuack secret api_key as Bearer. Header X-Runway-Version: 2024-11-06. Docs:
https://docs.dev.runwayml.com/api/. Never log api_key. The usual host is
https://api.dev.runwayml.com. The api_key setting is sent in the Authorization header as
a bearer token. If timeout_seconds is empty, the call waits 60 seconds. Each operation
does one call. The public Runway API starts a video task and lets you read the task.
This node calls the text-to-video, image-to-video, and get-task operations at
https://api.dev.runwayml.com.

generate_video
Sends POST https://api.dev.runwayml.com/v1/text_to_video. This call needs model,
promptText.

image_to_video
Sends POST https://api.dev.runwayml.com/v1/image_to_video. This call needs model.

get_task
Sends GET https://api.dev.runwayml.com/v1/tasks/{id}. This call needs id.

Input port: input
This port is required. generate_video: model + promptText (+ ratio/duration as required
by that model). image_to_video: model + promptImage (HTTPS URL or type file resolved to
URL). get_task: id. Do not put api_key here. Example:
{"model":"gen4.5","promptText":"clouds flying by","ratio":"1280:720","duration":5}.

contentModeration
Official contentModeration object for generate_video / image_to_video, e.g.
{"publicFigureThreshold":"auto"}. Omit for defaults.
This field is optional. The default is an empty object.
Allowed values: an object.

outputFormat
Output container for generate_video / image_to_video. EXACT: mp4, webm, gif, prores
(text_to_video + proresProfile).
This field is optional.
Allowed values: any text.

proresProfile
ProRes profile when outputFormat=prores on generate_video. Official values such as
422HQ.
This field is optional.
Allowed values: any text.

promptText
Text prompt. Required for generate_video (gen4.5 max 1000 UTF-16 units). Optional extra
prompt on image_to_video. Example: clouds flying over a coastline.
This field is optional.
Allowed values: any text.

promptImage
Start-frame image for image_to_video. Platform file block or HTTPS URL string. Never
inline multi-MB base64.
This field is optional.
Allowed values: a file.

id
Task id from create for get_task (GET /v1/tasks/{id}). Status PENDING, THROTTLED,
RUNNING, SUCCEEDED, FAILED, CANCELLED.
This field is optional.
Allowed values: any text.

ratio
Frame ratio for generate_video / image_to_video. Model-specific, e.g. 1280:720, 16:9,
9:16.
This field is optional.
Allowed values: any text.

duration
Clip length in seconds for generate_video / image_to_video. Integer as required by the
model (gen4.5: 2 to 10). Example: 5.
This field is optional. The default is 0.
Allowed values: a number.

seed
Integer seed for generate_video / image_to_video. Same seed + prompt reproduces the
clip. Example: 42.
This field is optional. The default is 0.
Allowed values: a number.

audio
When true, generate_video / image_to_video request native audio. Official boolean, not a
file. Example: true.
This field is optional.
Allowed values: yes or no.

negativePrompt
Things to avoid in generate_video / image_to_video. Example: blurry, text overlay.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Create returns {id}. get_task returns status and output[] URLs on
SUCCEEDED. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx (task may still be PENDING).
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (id, status, output, failure, failureCode).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: generate_video, image_to_video, get_task. Create does not return the video, poll
get_task. Do not poll tighter than every 5s.
This setting is required. The default is generate_video.
Allowed values: generate_video, image_to_video, or get_task.

API Key
Stored name: api_key. Runway developer secret (RUNWAYML_API_SECRET). Sent as
Authorization: Bearer. StudioQuack secret. Never logged. Portal:
https://dev.runwayml.com
This setting is required.
Allowed values: a secret value.

Model
Default model id for create. Live list: https://docs.dev.runwayml.com/guides/models.md.
Text or image to video: gen4.5, seedance2, seedance2_5, seedance2_fast, seedance2_mini,
veo3.1, veo3.1_fast, grok_imagine_1_5, hailuo3, happyhorse_1_0, gemini_omni_flash.
Image-only: gen4_turbo. Put model on INPUT so it is sent in the JSON body. Do not invent
retired ids (gen3a_turbo). aleph2 is video-to-video (not this node's ops).
This setting is optional. The default is gen4.5.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. Per-HTTP-call timeout (create or get_task). Default 60.
Floor 1. Do not wait for the video in one call, poll get_task.
This setting is optional. The default is 60.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
