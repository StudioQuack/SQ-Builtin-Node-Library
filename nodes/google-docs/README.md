GOOGLE DOCS

What this node is for

This node creates a Google Doc, reads it, and applies a batch of updates. Copying or exporting the file is done on the Google Drive node. Supply a minted OAuth access token (the connector is bearer-only).

How it works

The node calls https://docs.googleapis.com/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

create
Sends POST https://docs.googleapis.com/v1/documents. No input field is required beyond the settings.

get
Sends GET https://docs.googleapis.com/v1/documents/{documentId}. You must send documentId.

batch_update
Sends POST https://docs.googleapis.com/v1/documents/{documentId}:batchUpdate. You must send documentId.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Google Docs official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'create', 'get', 'batch_update', 'listen'. listen/trigger/webhook_listen never open a socket, they return an error telling you to use a workflow message event. Example: 'create'.
Optional. Text.
Allowed values: create, get, batch_update, or listen.

title
The title. The node sends it in the JSON body for create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

documentId
The node sends it in the URL path for get or batch_update. Leave it blank to omit it.
Optional. Text. Required when you run get or batch_update.
Allowed values: Text this field accepts. Leave it empty to omit it.

requests
The node sends it in the JSON body for batch_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

includeTabsContent
documents.get includeTabsContent. get. true returns all tab contents.
Optional. Yes or no.
Allowed values: Yes or no.

suggestionsViewMode
documents.get suggestionsViewMode. EXACT: DEFAULT_FOR_CURRENT_ACCESS or SUGGESTIONS_INLINE or PREVIEW_SUGGESTIONS_ACCEPTED or PREVIEW_WITHOUT_SUGGESTIONS.
Optional. Text.
Allowed values: DEFAULT_FOR_CURRENT_ACCESS or SUGGESTIONS_INLINE or PREVIEW_SUGGESTIONS_ACCEPTED or PREVIEW_WITHOUT_SUGGESTIONS.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: create, get, batch_update, listen. Default: create. Example: create.
Required. Choice. Default is create.
Allowed values: create, get, batch_update, or listen.

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Title
The title. The node sends it in the JSON body for create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Suggestions view
documents.get suggestionsViewMode. EXACT: DEFAULT_FOR_CURRENT_ACCESS or SUGGESTIONS_INLINE or PREVIEW_SUGGESTIONS_ACCEPTED or PREVIEW_WITHOUT_SUGGESTIONS.
Optional. Text.
Allowed values: DEFAULT_FOR_CURRENT_ACCESS or SUGGESTIONS_INLINE or PREVIEW_SUGGESTIONS_ACCEPTED or PREVIEW_WITHOUT_SUGGESTIONS.

Documentid
Stored as documentId. The node sends it in the URL path for get or batch_update. Leave it blank to omit it.
Optional. Text. Required when you run get or batch_update.
Allowed values: Text this field accepts. Leave it empty to omit it.

Include tabs
documents.get includeTabsContent. get. true returns all tab contents.
Optional. Yes or no.
Allowed values: Yes or no.

Requests
Stored as requests. The node sends it in the JSON body for batch_update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
