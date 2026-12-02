ERPNEXT

What this node is for
This node uses the official Frappe REST /api/resource/{Doctype}. Docs:
https://docs.frappe.io/framework/user/en/api/rest. ERPNext . Frappe REST
/api/resource/{Doctype}.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the Base URL
setting. The node sends Api Key in the Authorization header, after token. A successful call
returns status ok, the HTTP status, and the provider body in data. The Frappe page, which
ERPNext uses, documents Authorization token, then the API key, a colon, and the API secret. This
node sends the token prefix from its definition. List calls default to 20 names unless you ask
for fields, filters, or a page size.

Operations

resource_get
The node sends GET /api/resource/doctype/name. Required: doctype, name.

resource_list
The node sends GET /api/resource/doctype. Required: doctype.

resource_create
The node sends POST /api/resource/doctype. Required: doctype, doc.

resource_update
The node sends PUT /api/resource/doctype/name. Required: doctype, name, doc.

resource_delete
The node sends DELETE /api/resource/doctype/name. Required: doctype, name.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: resource_get, resource_list, resource_create,
resource_update, resource_delete. trigger is ingress (an incoming message), not HTTP.
Optional. Text.
Allowed values: resource_get, resource_list, resource_create, resource_update, resource_delete.

doctype
URL path parameter doctype for operations: resource_get, resource_list, resource_create,
resource_update, resource_delete. Required by: resource_get, resource_list, resource_create,
resource_update, resource_delete. Required for resource_get, resource_list, resource_create,
resource_update, resource_delete. If you set this, it overrides the setting with the same name.
Optional. Text.

name
URL path parameter name for operations: resource_get, resource_update, resource_delete. Required
by: resource_get, resource_update, resource_delete. Required for resource_get, resource_update,
resource_delete.
Optional. Text.

doc
Frappe document fields merged at the JSON root for resource_create (POST
/api/resource/{doctype}) and resource_update (PUT /api/resource/{doctype}/{name}). Keys are the
DocType's fieldnames; doctype/name stay on the path. Example: {"description":"Follow up"}.
https://docs.frappe.io/framework/user/en/api/rest Required for resource_create, resource_update.
Optional. An object.

fields
resource_list query fields: JSON array string of fieldnames. Example: ["name","status"]. Used by
resource_list.
Optional. Text.

filters
resource_list query filters: JSON array string. Example: [["status","=","Open"]]. Used by
resource_list.
Optional. Text.

limit_page_length
Sent with the call as limit page length. Used by resource_list.
Optional. A number.

or_filters
resource_list or_filters JSON array string. Used by resource_list.
Optional. Text.

limit_start
resource_list offset. Official limit_start. Used by resource_list.
Optional. A number.

order_by
resource_list order_by, e.g. modified desc. Used by resource_list.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
ok on HTTP 2xx.
Optional. Text.

http_status
Upstream HTTP status.
Optional. A number.

data
Parsed JSON body. Never secrets or PAN.
Optional. An object.

Settings

Operation
HTTP verb to run. Accepted values: resource_get, resource_list, resource_create,
resource_update, resource_delete. Default resource_get. operation=trigger is kind:ingress . Use
a workflow message start / catch / boundary event; StudioQuack webhook ingress correlates onto
those events. There is no Webhook node.
Required. A choice.
Allowed values: resource_get, resource_list, resource_create, resource_update, resource_delete.

Api Key
ERPNext credential (header Authorization). StudioQuack secret. Never INPUT, never logged. Pack
Frappe token as api_key:api_secret (engine sends Authorization: token {api_key}). Store this as
a secret. Do not send it on the input.
Required. A secret.

base_url
ERPNext / Frappe site origin, no trailing slash. Example: https://erp.example.com.
Required. Text.
Default: https://erp.example.com.

doctype
Default DocType when INPUT doctype is empty. Example: ToDo. The input value overrides this when
both are set.
Optional. Text.

Timeout Seconds
Connect+read timeout seconds. Default 25.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
