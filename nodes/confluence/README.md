CONFLUENCE

What this node is for

Confluence Cloud REST v2 via this node. https://developer.atlassian.com/cloud/confluence/rest/v2/intro/ Basic auth: Atlassian email + API token.

How it works

Calls go to https://api.atlassian.com/ex/confluence. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

page_create
POST /{cloud_id}/wiki/api/v2/pages. Requires cloud_id, spaceId, and title. Also sends body, status, parentId, representation, and value. Representation is sent as body.representation. Value is sent as body.value.

page_get
GET /{cloud_id}/wiki/api/v2/pages/{id}. Requires cloud_id and id. Query fields: body-format.

page_update
PUT /{cloud_id}/wiki/api/v2/pages/{id}. Requires cloud_id, id, and title. Also sends version, body, status, representation, value, version_number, and version_message. Representation is sent as body.representation. Value is sent as body.value. Version_number is sent as version.number. Version_message is sent as version.message.

page_delete
DELETE /{cloud_id}/wiki/api/v2/pages/{id}. Requires cloud_id and id.

blog_create
POST /{cloud_id}/wiki/api/v2/blogposts. Requires cloud_id, spaceId, and title. Also sends body, status, representation, and value. Representation is sent as body.representation. Value is sent as body.value.

blog_get
GET /{cloud_id}/wiki/api/v2/blogposts/{id}. Requires cloud_id and id. Query fields: body-format.

blog_delete
DELETE /{cloud_id}/wiki/api/v2/blogposts/{id}. Requires cloud_id and id.

space_get
GET /{cloud_id}/wiki/api/v2/spaces/{id}. Requires cloud_id and id.

search
GET /{cloud_id}/wiki/api/v2/pages. Requires cloud_id. Query fields: title, space-id, limit, status, and body-format.

attach_file
POST /{cloud_id}/wiki/rest/api/content/{id}/child/attachment. Requires cloud_id and id. Also sends file.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. One Confluence official API call. Do not put secrets on this port.

operation
Official Confluence Cloud REST v2 verb. EXACT: page_create, page_get, page_update, page_delete, blog_create, blog_get, blog_delete, space_get, search, attach_file, listen. Example: page_create.
Optional.
Allowed values: text.

cloud_id
Atlassian cloud id (UUID) for /{cloud_id}/wiki/…. Optional on INPUT when instance configurationParameters.cloud_id is set; otherwise required per HTTP operation. Example: 11111111-2222-3333-4444-555555555555.
Optional on the form. Required for page_create, page_get, page_update, page_delete, blog_create, blog_get, and 4 more.
Allowed values: text.

spaceId
page_create / blog_create required space id (numeric string). Example: 123456.
Optional on the form. Required for page_create and blog_create.
Allowed values: text.

status
page_create / page_update / blog_create body status. EXACT: current, draft. search query filter.
Optional.
Also sent on page_create, page_update, blog_create, and search.
Allowed values: text.

title
Page or blog title. Required for page_create, page_update, blog_create. search query title.
Optional on the form. Required for page_create, page_update, and blog_create.
Also sent on page_create, page_update, blog_create, and search.
Allowed values: text.

body
Confluence body envelope escape hatch for page_create/update and blog_create. Purpose fields representation/value merge as body. via bodyMap.
Optional.
Also sent on page_create, page_update, and blog_create.
Allowed values: an object.

parentId
page_create parent page id. Example: 789.
Optional.
Also sent on page_create.
Allowed values: text.

id
Page, blog, space, or attachment parent content id (path {id}).
Optional on the form. Required for page_get, page_update, page_delete, blog_get, blog_delete, space_get, and attach_file.
Allowed values: text.

body-format
page_get / blog_get / search query body-format. EXACT: storage, atlas_doc_format. Example: storage.
Optional.
Also sent on page_get, blog_get, and search.
Allowed values: text.

version
Page version envelope escape hatch for page_update. Purpose fields version_number/version_message merge as version. via bodyMap.
Optional.
Also sent on page_update.
Allowed values: an object.

space-id
search query space-id. Example: 123456.
Optional.
Also sent on search.
Allowed values: text.

limit
search query limit (1 to 250). Example: 25.
Optional.
Also sent on search.
Allowed values: a number.

file
attach_file multipart part file. Platform file ref-id. v1 attachments API.
Optional.
Also sent on attach_file.
Allowed values: a file reference. The file bytes stay in the file store.

representation
Official body.representation. EXACT: storage, atlas_doc_format, wiki. Example: storage.
Optional.
Also sent on page_create, page_update, and blog_create.
Allowed values: text.

value
Official body.value (storage HTML, ADF JSON, or wiki markup matching representation). Example: p Hello /p.
Optional.
Also sent on page_create, page_update, and blog_create.
Allowed values: text.

version_number
page_update required version.number (must be current version + 1). Example: 2.
Optional.
Also sent on page_update.
Allowed values: a number.

version_message
page_update version.message. Example: Fix steps.
Optional.
Also sent on page_update.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Handler result object. Success: status='ok', http_status, data (parsed JSON).

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Optional.
Also sent on page_create, page_update, blog_create, and search.
Allowed values: text.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: page_create, page_get, page_update, page_delete, blog_create, blog_get, blog_delete, space_get, search, attach_file, listen. Default: page_create.
Required.
Default: page_create.
Allowed values: page_create:Page Create, page_get:Page Get, page_update:Page Update, page_delete:Page Delete, blog_create:Blog Create, blog_get:Blog Get, blog_delete:Blog Delete, space_get:Space Get, search:Search, attach_file:Attach File, listen:Listen (Incoming):listen.

Api Token
Provider credential for auth.type=basic (configKey api_token). REQUIRED secret. StudioQuack secret binding only; never put this on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Email
Basic-auth username field (email). Atlassian account email for API-token basic auth. Example: 'ops@example.com'.
Required.
Allowed values: text.

Cloud Id
Atlassian cloud id (UUID) interpolated into every HTTP path as /{cloud_id}/wiki/…. Required for HTTP operations; may be omitted on INPUT when set here. Example: '11111111-2222-3333-4444-555555555555'.
Required.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative to 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
