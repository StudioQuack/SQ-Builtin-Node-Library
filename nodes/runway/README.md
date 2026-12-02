Runway

What this node is for

Official Runway Dev Tasks API at generate_video = POST /v1/text_to_video. Image_to_video = POST /v1/image_to_video. Poll get_task = GET /v1/tasks/{id}. Auth: StudioQuack secret api_key as Bearer. Header X-Runway-Version: 2024-11-06. Never log api_key.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.dev.runwayml.com. The node sends the api_key setting as a bearer token in the Authorization header. The node also sends these headers: X-Runway-Version set to 2024-11-06.

Runway requires the header X-Runway-Version. This node sends 2024-11-06. A generation returns a task, and you read the finished result with the get task operation.

Operations

generate_video

Sends POST to /v1/text_to_video. Required input: model, promptText. Body fields: model, promptText, ratio, duration, seed, audio, negativePrompt, contentModeration, outputFormat, proresProfile.

image_to_video

Sends POST to /v1/image_to_video. Required input: model. Body fields: model, promptText, promptImage, ratio, duration, seed, audio, negativePrompt, contentModeration, outputFormat.

get_task

Sends GET to /v1/tasks/{id}. Required input: id.

Input port: input

This port is required. Send one object. generate_video: model + promptText (+ ratio/duration as required by that model). image_to_video: model + promptImage (HTTPS URL or type file resolved to URL). get_task: id. Do not put api_key here. Example: {"model":"gen4.5","promptText":"clouds flying by","ratio":"1280:720","duration":5}.

contentModeration
Official contentModeration object for generate_video / image_to_video, e.g. {"publicFigureThreshold":"auto"}. Omit for defaults.
Optional.
Allowed values: an object.

outputFormat
Output container for generate_video / image_to_video.
Optional.
Allowed values: mp4, webm, gif, or prores.

proresProfile
ProRes profile when outputFormat=prores on generate_video. Official values such as 422HQ.
Optional.
Allowed values: text.

promptText
Text prompt. Required for generate_video (gen4.5 max 1000 UTF-16 units). Optional extra prompt on image_to_video. Example: clouds flying over a coastline.
Optional.
Allowed values: text.

promptImage
Start-frame image for image_to_video. Platform file block or HTTPS URL string. Never inline multi-MB base64.
Optional.
Allowed values: a file.

id
Task id from create for get_task (GET /v1/tasks/{id}). Status PENDING or THROTTLED or RUNNING or SUCCEEDED or FAILED or CANCELLED.
Optional.
Allowed values: text.

ratio
Frame ratio for generate_video / image_to_video. Model-specific, e.g. 1280:720 or 16:9 or 9:16.
Optional.
Allowed values: text.

duration
Clip length in seconds for generate_video / image_to_video. Integer as required by the model (gen4.5: 2, 10). Example: 5.
Optional.
Allowed values: a number.

seed
Integer seed for generate_video / image_to_video. Same seed + prompt reproduces the clip. Example: 42.
Optional.
Allowed values: a number.

audio
When true, generate_video / image_to_video request native audio. Official boolean, not a file. Example: true.
Optional.
Allowed values: true or false.

negativePrompt
Things to avoid in generate_video / image_to_video. Example: blurry, text overlay.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Create returns {id}. get_task returns status and output[] URLs on SUCCEEDED. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (id, status, output, failure, failureCode).
Optional.
Allowed values: an object.

Settings

Operation
Create does not return the video. poll get_task. Do not poll tighter than every 5s.
Required.
Default: generate_video.
Allowed values: generate_video, image_to_video, or get_task.

API Key
Runway developer secret (RUNWAYML_API_SECRET). Sent as Authorization: Bearer. StudioQuack secret. Never logged. Portal:.
Required.
Allowed values: a secret. Do not put this value on the input port.

Model
Default model id for create. Live list: Text or image to video: gen4.5, seedance2, seedance2_5, seedance2_fast, seedance2_mini, veo3.1, veo3.1_fast, grok_imagine_1_5, hailuo3, happyhorse_1_0, gemini_omni_flash. Image-only: gen4_turbo. Put model on INPUT so it is sent in the JSON body. Do not invent retired ids (gen3a_turbo). aleph2 is video-to-video (not this node's ops).
Optional.
Default: gen4.5.
Allowed values: text.

Timeout (seconds)
Per-HTTP-call timeout (create or get_task). Default 60. Floor 1. Do not wait for the video in one call. poll get_task.
Optional.
Default: 60.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
