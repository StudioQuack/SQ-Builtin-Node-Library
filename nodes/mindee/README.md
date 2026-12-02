MINDEE

What this node is for

Use Mindee for V2 inference, extraction models. POST /v2/products/extraction/enqueue with JSON
{model_id, url or file_base64} (multipart file also official; this node JSON-encodes type file
refs).

How it works

Authorization header is the raw API key (not Bearer, not Token). Identity docs = PII. The node
sends api_key on the Authorization header. Calls go to https://api-v2.mindee.net. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

predict
The call is POST /v2/products/extraction/enqueue. Required on this operation: model_id. Body
fields: model_id, url, file, file_base64, filename, alias, raw_text, polygon, confidence, rag,
text_context.

invoice
The call is POST /v2/products/extraction/enqueue. Required on this operation: model_id. Body
fields: model_id, url, file, file_base64, filename, alias.

receipt
The call is POST /v2/products/extraction/enqueue. Required on this operation: model_id. Body
fields: model_id, url, file, file_base64, filename, alias.

passport
The call is POST /v2/products/extraction/enqueue. Required on this operation: model_id. Body
fields: model_id, url, file, file_base64, filename, alias.

get_job
The call is GET /v2/jobs/{job_id}. Required on this operation: job_id.

get_result
The call is GET /v2/products/extraction/results/{inference_id}. Required on this operation:
inference_id.

Input port: input

This port is required. Send one object. Enqueue an extraction inference (model_id + url or
file), then poll it with job_id (get_job) or fetch it with inference_id (get_result). model_id
is the account model UUID. Provide url (HTTPS) or file (platform ref-id). Do not put api_key
here. Example: {"model_id":"from 11111111 to 2222-from 4333 to
8444-555555555555","url":"https://example.com/invoice.pdf"}.

operation
Overrides settings operation. Accepted values: predict or invoice or receipt or passport or
get_job or get_result. The first four POST the same V2 extraction enqueue (async); the model_id
selects Invoice vs Receipt vs Passport vs custom schema. get_job polls job_id; get_result
fetches inference_id.
Optional. Text. The stored default is predict.
Allowed values: predict or invoice or receipt or passport or get_job or get_result.

model_id
Mindee v2 model id for every enqueue. Example: my-invoice-model.
Optional. Text.
Allowed values: text, as described above.

file
Document file (platform file list) for predict / invoice / receipt / passport.
Optional. A file.
Allowed values: a file, as described above.

url
HTTPS document URL alternative to file.
Optional. Text.
Allowed values: text, as described above.

file_base64
Base64 document alternative to file.
Optional. Text.
Allowed values: text, as described above.

filename
Original file name when sending file_base64.
Optional. Text.
Allowed values: text, as described above.

alias
Optional document alias.
Optional. Text.
Allowed values: text, as described above.

raw_text
predict: return raw text. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

polygon
predict: return polygons. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

confidence
predict: return confidence scores. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

rag
predict: enable RAG. Example: true.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

text_context
predict extra text context string.
Optional. Text.
Allowed values: text, as described above.

job_id
Job UUID returned by any enqueue operation (response job.id) for operation get_job (GET
/v2/jobs/{job_id}). Returns the job status while Processing; once Processed the server redirects
and the node returns the extraction result. Example: from 12345678 to 1234-from 4123 to
8123-123456789abc.
Optional. Text.
Allowed values: text, as described above.

inference_id
Inference UUID of a processed job (job.result_url tail or inference.id) for operation get_result
(GET /v2/products/extraction/results/{inference_id}). Example: from 87654321 to 4321-from 4321
to 8321-cba987654321.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Enqueue returns HTTP 202 with job (id, polling_url,
status). this node does not poll. Retrieve via GET job.result_url when Processed. A failed call
raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx (including 202 Accepted).
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (job.id, polling_url, result_url).
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Designer intent. Accepted values: predict or invoice or receipt or
passport or get_job or get_result. predict / invoice / receipt / passport POST
/v2/products/extraction/enqueue (async, returns job.id); bind the matching catalog model UUID as
input.model_id. get_job = GET /v2/jobs/{job_id} (status, or the result once Processed).
get_result = GET /v2/products/extraction/results/{inference_id}.
Required. A choice. The stored default is predict.
Allowed values: predict, invoice, receipt, passport, get_job, get_result.

API key
The stored name is api_key. Mindee V2 API key (starts with md_). Authorization header value is
the key only, not Bearer and not Token (V1). V1 and V2 keys are not interchangeable. a secret
stored on the node. Never logged.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. HTTP timeout for enqueue. Default 60. Floor 1. Inference
itself is async (up to 590s server-side).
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
