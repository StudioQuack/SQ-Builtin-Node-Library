AZURE DOCUMENT INTELLIGENCE

What this node is for

Azure AI Document Intelligence v4.0 (2024-11-30). Official API https://learn.microsoft.com/en-us/azure/ai-services/document-intelligence/.

How it works

Calls go to https://{endpoint}/documentintelligence. A name in braces is filled from the setting with that name. The node sends the header Ocp-Apim-Subscription-Key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

prebuilt_invoice
POST /documentModels/prebuilt-invoice:analyze. Also sends urlSource. Query fields: api-version.

prebuilt_receipt
POST /documentModels/prebuilt-receipt:analyze. Also sends urlSource. Query fields: api-version.

prebuilt_id
POST /documentModels/prebuilt-idDocument:analyze. Also sends urlSource. Query fields: api-version.

prebuilt_layout
POST /documentModels/prebuilt-layout:analyze. Also sends urlSource. Query fields: api-version.

custom_analyze
POST /documentModels/{modelId}:analyze. Requires modelId. Also sends urlSource. Query fields: api-version.

get_result
GET /documentModels/{modelId}/analyzeResults/{resultId}. Requires modelId and resultId. Query fields: api-version.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: prebuilt_invoice, prebuilt_receipt, prebuilt_id, prebuilt_layout, custom_analyze, get_result.
Optional.
Allowed values: text.

api-version
Document Intelligence api-version. Example: 2024-11-30.
Optional.
Also sent on prebuilt_invoice, prebuilt_receipt, prebuilt_id, prebuilt_layout, custom_analyze, and get_result.
Allowed values: text.

modelId
Custom model id for custom_analyze / get_result. Example: my-invoice-model.
Optional on the form. Required for custom_analyze and get_result.
Allowed values: text.

resultId
Analyze result id for get_result (from Operation-Location).
Optional on the form. Required for get_result.
Allowed values: text.

urlSource
HTTPS URL of the document for prebuilt_ and custom_analyze. Example: https://example.com/invoice.pdf.
Optional.
Also sent on prebuilt_invoice, prebuilt_receipt, prebuilt_id, prebuilt_layout, and custom_analyze.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status, http_status, data, file?}. Secrets redacted.

status
ok on success.
Required.
Allowed values: text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number.

data
Parsed JSON body or text.
Optional.
Allowed values: an object.

file
Downloaded or converted bytes. Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a file reference. The file bytes stay in the file store.

Settings

Operation
Official HTTP verb for this invoke. listen/webhook_listen are ingress. use a workflow message event.
Required.
Default: prebuilt_invoice.
Allowed values: prebuilt_invoice, prebuilt_receipt, prebuilt_id, prebuilt_layout, custom_analyze, get_result.

Api Key
Document Intelligence subscription key sent as Ocp-Apim-Subscription-Key. StudioQuack secret binding. Never log.
Required.
Allowed values: a secret value. It is never logged.

Endpoint
Regional endpoint, e.g. https:// resource.cognitiveservices.azure.com
Optional.
Allowed values: text.

Urlsource
HTTPS URL of the document for prebuilt_ and custom_analyze. Example: https://example.com/invoice.pdf.
Optional.
Allowed values: text.

Api-version
Document Intelligence api-version. Example: 2024-11-30.
Optional.
Allowed values: text.

Modelid
Custom model id for custom_analyze / get_result. Example: my-invoice-model.
Optional.
Allowed values: text.

Resultid
Analyze result id for get_result (from Operation-Location).
Optional.
Allowed values: text.

Timeout Seconds
Connect+read timeout seconds. Default 120.
Optional.
Default: 120.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
