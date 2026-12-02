GOOGLE VISION OCR

What this node is for

This node reads text from an image and can detect labels with Cloud Vision. The image is a stored file reference. Never inline bytes or base64 as the stored type.) connector + the operation list.

How it works

The node calls https://vision.googleapis.com/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

text_detection
Sends POST https://vision.googleapis.com/v1/images:annotate. No input field is required beyond the settings.

document_text_detection
Sends POST https://vision.googleapis.com/v1/images:annotate. No input field is required beyond the settings.

label_detection
Sends POST https://vision.googleapis.com/v1/images:annotate. No input field is required beyond the settings.

Input port: input

This port is required. Send one object. Per-operation fields (operation, requests). Do not put secrets on this port. Images go in requests[].image (gs:// or Vision content).

operation
Overrides config operation. Accepted: text_detection, document_text_detection, label_detection.
Optional. Text.
Allowed values: text_detection, document_text_detection, or label_detection.

requests
One AnnotateImageRequest object escape hatch merged into requests[0]. Named content/imageUri/type win. Example: {"image":{"content":"base64"},"features":[{"type":"TEXT_DETECTION"}]}. On text_detection, the node writes it to requests[0]. On document_text_detection, the node writes it to requests[0]. On label_detection, the node writes it to requests[0].
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

content
images:annotate image.content (base64). Wired to requests[0].image.content. Prefer a platform file elsewhere; this is Vision's wire encoding. On text_detection, the node writes it to requests[0].image.content. On document_text_detection, the node writes it to requests[0].image.content. On label_detection, the node writes it to requests[0].image.content.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

imageUri
images:annotate image.source.imageUri (gs:// or https). Wired to requests[0].image.source.imageUri. Example: gs://bucket/img.jpg. On text_detection, the node writes it to requests[0].image.source.imageUri. On document_text_detection, the node writes it to requests[0].image.source.imageUri. On label_detection, the node writes it to requests[0].image.source.imageUri.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
images:annotate features[0].type. EXACT: TEXT_DETECTION or DOCUMENT_TEXT_DETECTION or LABEL_DETECTION. Match the operation. Example: TEXT_DETECTION. On text_detection, the node writes it to requests[0].features[0].type. On document_text_detection, the node writes it to requests[0].features[0].type. On label_detection, the node writes it to requests[0].features[0].type.
Optional. Text.
Allowed values: TEXT_DETECTION or DOCUMENT_TEXT_DETECTION or LABEL_DETECTION.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Returned with the result.
Present on success. Text.
Allowed values: Text this field accepts.

http_status
Upstream HTTP status.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body or text.
Present when the result includes it. Object.
Allowed values: One object.

file
Downloaded or converted bytes. a stored file reference (a stored file reference a stored file reference). Never inline bytes or base64 as the stored type.
Present when the result includes it. File reference.
Allowed values: A file reference the product already stores, not the raw file bytes.

Settings

Operation
Stored as operation. Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow message event.
Required. Choice. Default is text_detection.
Allowed values: text_detection, document_text_detection, or label_detection.

Access Token
Stored as access_token. OAuth access token minted outside StudioQuack (cloud-platform scope). StudioQuack secret binding. Never log.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 60.
Optional. Number. Default is 60.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
