ABBYY

What this node is for

ABBYY Cloud OCR / Vantage. Official API https://support.abbyy.com/hc/en-us/articles/360017269420-API-reference.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The settings application_id and password are sent as HTTP Basic authentication. The service address starts at https://{endpoint}. One node; pick operation. Upload/download/convert/sign payloads use type file (a platform file Never inline bytes or base64 as the stored type.) the engine + the operation list. Commercial Cloud OCR. Partner/contract required. ABBYY Cloud OCR documents more methods, including business cards and MRZ, and more export formats, including pdfa and pptx. This node only runs process image, process document, and task status, on the v2 JSON paths. The export formats it accepts are pdfSearchable, txt, rtf, docx, xlsx, and xml.

The calls you can run

process_image
Process image. Method POST. Path /v2/processImage. Query fields: language and exportFormat. The body is sent as application/json.

process_document
Process document. Method POST. Path /v2/processDocument. The call requires task_id. Query fields: task_id. The body is sent as application/json.

get_task
Get task. Method GET. Path /v2/getTaskStatus. The call requires task_id. Query fields: task_id. The body is sent as application/json.

get_result
Get result. Method GET. Path /v2/getTaskStatus. The call requires task_id. Query fields: task_id. The body is sent as application/json.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: process_image, process_document, get_task, get_result.
Optional.
Allowed values: process_image, process_document, get_task, or get_result. Default is process_image.

language
OCR language for process_image (English,French,…). Example: English.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

exportFormat
Process_image exportFormat.
Optional.
Allowed values: pdfSearchable, txt, rtf, docx, xlsx, or xml. Leave it empty when you do not need it.

taskId
Task id for process_document / get_task / get_result.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

task_id
ABBYY task id (query parameter taskId) for get_task, get_result, process_document.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Secrets redacted. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on success.
Required.
Allowed values: any text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body or text.
Optional.
Allowed values: an object. Default is an empty object.

file
Downloaded or converted bytes. a platform file Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Settings

operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress, use a workflow message event.
Required.
Allowed values: process_image, process_document, get_task, or get_result. Default is process_image.

password
Cloud OCR SDK application password. StudioQuack secret binding. Never log.
Required.
Allowed values: the secret value.

Application Id
Cloud OCR SDK application id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

endpoint
Cloud OCR processing location host. Official: cloud-eu.ocrsdk.com (EU) or cloud-westus.ocrsdk.com (US). No scheme.
Optional.
Allowed values: any text. Default is cloud-eu.ocrsdk.com.

Task ID
ABBYY task id (query parameter taskId) for get_task, get_result, process_document.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout Seconds
Connect+read timeout seconds. Default 120.
Optional.
Allowed values: a number. Default is 120.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
