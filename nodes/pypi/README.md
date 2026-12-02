PyPI

What this node is for

Docs: https://docs.pypi.org/api/. Operations: project_get, version_get, files_list, upload. search is removed: XML-RPC search is permanently disabled (https://warehouse.pypa.io/api-reference/xml-rpc/); use project_get or https://pypi.org/search in a browser.

How it works

The node calls https://pypi.org. The node signs in with HTTP basic authentication. The password stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. project_get sends GET /pypi/{name}/json. Required fields: name. version_get sends GET /pypi/{name}/{version}/json. Required fields: name, version. files_list sends GET /pypi/{name}/json. Required fields: name. upload sends POST /legacy/. Required fields: name, version, file. Body fields: name, version, file, filetype, pyversion, md5_digest, sha256_digest, metadata_version, summary, author, description, action, protocol_version.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Path params such as id match api_spec.json placeholders.

operation

Which official API call to run. EXACT values: project_get, version_get, files_list, upload. search was removed (XML-RPC search retired). Prefer the instance config operation select. listen/trigger are ingress: they do not call HTTP, use a BPMN message event. Example: 'project_get'.
Text. Optional. Default: project_get.

name

Project/distribution name.
Text. Optional. Required for project_get, version_get, files_list, upload.

version

Version string.
Text. Optional. Required for version_get, upload.

content

upload wheel/sdist file (Warehouse multipart part content). Required on upload. Example: a platform file block.
File. Optional.

filetype

upload. EXACT: sdist, bdist_wheel. Example: bdist_wheel.
Text. Optional. Used by upload.

pyversion

upload Python tag, e.g. py3 or source. Example: py3.
Text. Optional. Used by upload.

md5_digest

upload hex MD5 of the file. Example: d41d8cd98f00b204e9800998ecf8427e.
Text. Optional. Used by upload.

sha256_digest

upload hex SHA-256 of the file (preferred).
Text. Optional. Used by upload.

metadata_version

upload Metadata-Version. Common: 2.1, 2.3. Example: 2.3.
Text. Optional. Used by upload.

summary

upload one-line summary.
Text. Optional. Used by upload.

author

upload author name.
Text. Optional. Used by upload.

description

upload long description (README).
Text. Optional. Used by upload.

action

upload form :action. Default file_upload. Example: file_upload.
Text. Optional. Used by upload.

protocol_version

upload protocol_version. Default 1. Example: 1.
Text. Optional. Used by upload.

file

Distribution content for PyPI upload (multipart). Example: platform file ref.
File. Optional. Required for upload.

Output port: output

This port is required. Success {status:ok, http_status, data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body from the official API, or raw text.
Object. Optional.

Settings

Operation

Official API operation. EXACT: project_get, version_get, files_list, upload. search was removed (XML-RPC search retired). listen is BPMN ingress, not a socket.
Stored as operation. Required. Choice. Default: project_get. Allowed values: project_get, version_get, files_list, upload.

Token

PyPI API token for upload (__token__ as username). Public JSON GET does not need it.
Stored as token. Required. Secret.

File

Distribution content for PyPI upload (multipart). Example: platform file ref.
Stored as file. Optional. File.

PyPI Basic User

Fixed Warehouse basic-auth username for API tokens. Always __token__. Not user-facing.
Stored as pypi_basic_user. Optional. Text. Default: __token__.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success {status:ok, http_status, data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
