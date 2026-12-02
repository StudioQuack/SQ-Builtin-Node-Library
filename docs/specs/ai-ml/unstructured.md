UNSTRUCTURED

What this node is for
Official Unstructured legacy Partition Endpoint (POST /general/v0/general) at
https://api.unstructuredapp.io. partition extracts elements; chunk is the same HTTP call
with chunking_strategy.

How it works
this node. Auth is StudioQuack secret api_key as header unstructured-api-key. File
payloads use type file. SaaS sends bytes off-host. Docs:
https://docs.unstructured.io/api-reference/legacy-api/partition/overview (Unstructured
recommends Pipeline / local-file jobs for production). Prefer local Docling when bytes
must stay on the daemon. Never log api_key. The usual host is
https://api.unstructuredapp.io. The api_key setting is sent in the unstructured-api-key
header. If timeout_seconds is empty, the call waits 180 seconds. Each operation does one
call. The public Unstructured docs describe the partition endpoint as a legacy
prototyping API and recommend the Pipelines API for production. This node calls POST
/general/v0/general.

partition
Sends POST https://api.unstructuredapp.io/general/v0/general. This call needs files.

chunk
Sends POST https://api.unstructuredapp.io/general/v0/general. This call needs files,
chunking_strategy.

Input port: input
This port is required. files (type file) required. chunk also requires
chunking_strategy: basic, by_title, by_page, by_similarity. Do not put api_key here.
Example: {"files":"<file-ref>","strategy":"auto"}.

operation
Which call to run. EXACT: partition, chunk. Overrides config. chunk requires
chunking_strategy. Example: partition.
https://docs.unstructured.io/api-reference/legacy-api/partition/overview
This field is optional. The default is partition.
Allowed values: any text.

files
Platform file ref-id of the document to partition. Never inline bytes. One file per
request on this endpoint.
This field is required.
Allowed values: a file.

chunking_strategy
Required for operation=chunk. EXACT: basic, by_title, by_page, by_similarity. Omit on
partition to return elements unchunked.
This field is optional.
Allowed values: any text.

strategy
Partition strategy for PDF/image: auto, vlm, hi_res, fast, ocr_only. Default auto.
This field is optional.
Allowed values: any text.

content_type
Request-body parameter content_type for operations: partition, chunk.
This field is optional.
Allowed values: any text.

languages
Request-body parameter languages for operation: partition.
This field is optional.
Allowed values: any text.

output_format
Request-body parameter output_format for operations: partition, chunk.
This field is optional.
Allowed values: any text.

coordinates
Request-body parameter coordinates for operation: partition.
This field is optional.
Allowed values: any text.

include_page_breaks
Request-body parameter include_page_breaks for operation: partition.
This field is optional.
Allowed values: yes or no.

unique_element_ids
Request-body parameter unique_element_ids for operation: partition.
This field is optional.
Allowed values: a list.

skip_infer_table_types
Request-body parameter skip_infer_table_types for operation: partition.
This field is optional.
Allowed values: any text.

starting_page_number
Request-body parameter starting_page_number for operation: partition.
This field is optional.
Allowed values: a number.

vlm_model
Request-body parameter vlm_model for operation: partition.
This field is optional.
Allowed values: any text.

vlm_model_provider
Request-body parameter vlm_model_provider for operation: partition.
This field is optional.
Allowed values: any text.

xml_keep_tags
Request-body parameter xml_keep_tags for operation: partition.
This field is optional.
Allowed values: any text.

max_characters
Request-body parameter max_characters for operation: chunk.
This field is optional.
Allowed values: any text.

new_after_n_chars
Request-body parameter new_after_n_chars for operation: chunk.
This field is optional.
Allowed values: any text.

combine_under_n_chars
Request-body parameter combine_under_n_chars for operation: chunk.
This field is optional.
Allowed values: any text.

overlap
Request-body parameter overlap for operation: chunk.
This field is optional.
Allowed values: any text.

overlap_all
Request-body parameter overlap_all for operation: chunk.
This field is optional.
Allowed values: any text.

multipage_sections
Request-body parameter multipage_sections for operation: chunk.
This field is optional.
Allowed values: any text.

include_orig_elements
Request-body parameter include_orig_elements for operation: chunk.
This field is optional.
Allowed values: yes or no.

similarity_threshold
Request-body parameter similarity_threshold for operation: chunk.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (element or chunk JSON
array). Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed JSON elements/chunks. Do not log full text (may be PHI).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
EXACT: partition, chunk. Both POST /general/v0/general. chunk requires
input.chunking_strategy.
This setting is required. The default is partition.
Allowed values: partition or chunk.

API Key
Stored name: api_key. Unstructured platform API key. Sent as header
unstructured-api-key. StudioQuack secret. Never logged. Dashboard:
https://platform.unstructured.io
This setting is required.
Allowed values: a secret value.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 180. Floor 1. Large PDFs can take
minutes.
This setting is optional. The default is 180.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
