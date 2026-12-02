UNSTRUCTURED

What this node is for

Official Unstructured legacy Partition Endpoint (POST /general/v0/general) at
https://api.unstructuredapp.io. partition extracts elements; chunk is the same HTTP call
with chunking_strategy. Auth is StudioQuack secret api_key as header
unstructured-api-key. File payloads use type file. SaaS sends bytes off-host.
https://docs.unstructured.io/api-reference/legacy-api/partition/overview (Unstructured
recommends Pipeline / local-file jobs for production). Prefer local Docling when bytes
must stay on the daemon. Never log api_key.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.unstructuredapp.io. The API Key setting is sent in the
unstructured-api-key header. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

partition

POST https://api.unstructuredapp.io/general/v0/general. Requires files. Body fields:
files, strategy, content_type, languages, output_format, coordinates,
include_page_breaks, unique_element_ids, skip_infer_table_types, starting_page_number,
vlm_model, vlm_model_provider, and xml_keep_tags. The body is sent as multipart.

chunk

POST https://api.unstructuredapp.io/general/v0/general. Requires files and
chunking_strategy. Body fields: files, chunking_strategy, strategy, max_characters,
new_after_n_chars, combine_under_n_chars, overlap, overlap_all, multipage_sections,
include_orig_elements, similarity_threshold, content_type, and output_format. The body
is sent as multipart.

Input port: input

This port is required. Send one object. Do not put secrets on this port. files (type
file) required. chunk also requires chunking_strategy: basic or by_title or by_page or
by_similarity. Do not put api_key here. Example: {"files":"","strategy":"auto"}.

operation

Which call to run. Accepted values: partition or chunk. Overrides config. chunk requires
chunking_strategy. Example: partition.
https://docs.unstructured.io/api-reference/legacy-api/partition/overview Optional.
Allowed values: partition and chunk.

files

a file reference of the document to partition. Never inline bytes. One file per request
on this endpoint. Required.
Allowed values: a file reference from the platform.

chunking_strategy

Required for operation=chunk. Accepted values: basic or by_title or by_page or
by_similarity. Omit on partition to return elements unchunked. Optional here. Required
for chunk.
Allowed values: basic, by_title, by_page, and by_similarity.

strategy

Partition strategy for PDF/image: auto or vlm or hi_res or fast or ocr_only. Default
auto. Optional.
Allowed values: auto, vlm, hi_res, fast, and ocr_only.

content_type

Content type. Partition can send it in the JSON body. chunk can send it in the JSON
body. Optional.
Allowed values: text.

languages

Languages. Partition can send it in the JSON body. Optional.
Allowed values: text.

output_format

Output format. Partition can send it in the JSON body. chunk can send it in the JSON
body. Optional.
Allowed values: text.

coordinates

Coordinates. Partition can send it in the JSON body. Optional.
Allowed values: text.

include_page_breaks

Include page breaks. Partition can send it in the JSON body. Optional.
Allowed values: true or false.

unique_element_ids

Unique element ids. Partition can send it in the JSON body. Optional.
Allowed values: a list.

skip_infer_table_types

Skip infer table types. Partition can send it in the JSON body. Optional.
Allowed values: text.

starting_page_number

Starting page number. Partition can send it in the JSON body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

vlm_model

Vlm model. Partition can send it in the JSON body. Optional.
Allowed values: text.

vlm_model_provider

Vlm model provider. Partition can send it in the JSON body. Optional.
Allowed values: text.

xml_keep_tags

Xml keep tags. Partition can send it in the JSON body. Optional.
Allowed values: text.

max_characters

Max characters. Chunk can send it in the JSON body. Optional.
Allowed values: text.

new_after_n_chars

New after n chars. Chunk can send it in the JSON body. Optional.
Allowed values: text.

combine_under_n_chars

Combine under n chars. Chunk can send it in the JSON body. Optional.
Allowed values: text.

overlap

Overlap. Chunk can send it in the JSON body. Optional.
Allowed values: text.

overlap_all

Overlap all. Chunk can send it in the JSON body. Optional.
Allowed values: text.

multipage_sections

Multipage sections. Chunk can send it in the JSON body. Optional.
Allowed values: text.

include_orig_elements

Include orig elements. Chunk can send it in the JSON body. Optional.
Allowed values: true or false.

similarity_threshold

Similarity threshold. Chunk can send it in the JSON body. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data (element
or chunk JSON array). Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Parsed JSON elements/chunks. Do not log full text (may be PHI). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Accepted values: partition or chunk. Both POST /general/v0/general. chunk requires
input.chunking_strategy. Required.
Allowed values: partition and chunk.
Default: partition.

API Key

Unstructured platform API key. Sent as header unstructured-api-key. StudioQuack secret.
Never logged. Dashboard: https://platform.unstructured.io Store this as a credential. Do
not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

HTTP timeout. Default 180. Floor 1. Large PDFs can take minutes. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 180.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (element or chunk JSON array). Errors raise a workflow error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
