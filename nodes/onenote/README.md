OneNote

What this node is for

Official Graph OneNote. Notes.ReadWrite. page_create body is HTML (presentation).

How it works

The node calls https://graph.microsoft.com/v1.0. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. notebook_create sends POST /me/onenote/notebooks. Body fields: displayName. notebook_get sends GET /me/onenote/notebooks/{notebook_id}. Required fields: notebook_id. section_create sends POST /me/onenote/notebooks/{notebook_id}/sections. Required fields: notebook_id. Body fields: displayName. section_get sends GET /me/onenote/sections/{section_id}. Required fields: section_id. page_create sends POST /me/onenote/sections/{section_id}/pages. Required fields: section_id, html. Body fields: html. page_get sends GET /me/onenote/pages/{page_id}. Required fields: page_id. page_copy sends POST /me/onenote/pages/{page_id}/copyToSection. Required fields: page_id. Body fields: id. page_delete sends DELETE /me/onenote/pages/{page_id}. Required fields: page_id. page_content sends GET /me/onenote/pages/{page_id}/content. Required fields: page_id. file_download sends GET /me/onenote/pages/{page_id}/content. Required fields: page_id.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. One OneNote official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in api_spec.json. Do not put secrets on this port. Example: {"operation":"notebook_create"}.

operation

Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'notebook_create', 'notebook_get', 'section_create', 'section_get', 'page_create', 'page_get', 'page_copy', 'page_delete', 'page_content', 'file_download', 'listen'. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'notebook_create'.
Text. Optional. Default: notebook_create.

displayName

Notebook or section display name for notebook_create / section_create. Example: Project notes.
Text. Optional. Used by notebook_create, section_create.

notebook_id

OneNote notebook id for notebook_get and section_create.
Text. Optional. Required for notebook_get, section_create.

section_id

OneNote section id for section_get and page_create.
Text. Optional. Required for section_get, page_create.

title

Page title belongs in the html document's (Graph create-page is text/html, not JSON). Not sent as a sibling field. Example: A page with rendered HTML.
Text. Optional.

html

page_create raw body: well-formed XHTML/HTML sent as Content-Type text/html to POST /me/onenote/sections/{section_id}/pages. Include in the document. Example: NotesHi. https://learn.microsoft.com/en-us/graph/api/section-post-pages
Text. Optional. Required for page_create.

page_id

OneNote page id for page_get / page_copy / page_delete / page_content / file_download.
Text. Optional. Required for page_get, page_copy, page_delete, page_content, file_download.

id

Destination section id for page_copy (copyToSection body id).
Text. Optional. Used by page_copy.

Output port: output

This port is required. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Text. Optional.

http_status

Provider HTTP status code. Example: 200.
Number. Optional. Default: 0.

data

Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Object. Optional.

Settings

Operation

Default official API call for this instance when input.operation is blank. EXACT accepted values: notebook_create, notebook_get, section_create, section_get, page_create, page_get, page_copy, page_delete, page_content, file_download, listen. Default: notebook_create. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (client_state), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: notebook_create.
Stored as operation. Required. Choice. Default: notebook_create. Allowed values: notebook_create, notebook_get, section_create, section_get, page_create, page_get, page_copy, page_delete, page_content, file_download, listen.

Access Token

Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Stored as access_token. Required. Secret.

Timeout (seconds)

Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

Graph Client State

Microsoft Graph subscription clientState verified against inbound value[].clientState. Never logged.
Stored as client_state. Optional. Secret.

When the call fails

Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
