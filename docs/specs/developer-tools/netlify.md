NETLIFY

What this node is for

This node is for Netlify. Netlify API.
Docs: https://docs.netlify.com/api-and-cli-guides/api-guides/get-started-with-api/.
Operations: deploy_create, deploy_get, deploy_list, deploy_cancel, site_get, site_list, site_delete, listen.
Auth secret token is instance config only (never on INPUT, never logged).
Failures are output.error.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.netlify.com/api/v1.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

deploy_create
POST https://api.netlify.com/api/v1/sites/{site_id}/deploys
Required fields: site_id.
Body fields: files, draft.

deploy_get
GET https://api.netlify.com/api/v1/deploys/{deploy_id}
Required fields: deploy_id.

deploy_list
GET https://api.netlify.com/api/v1/sites/{site_id}/deploys
Required fields: site_id.

deploy_cancel
POST https://api.netlify.com/api/v1/deploys/{deploy_id}/cancel
Required fields: deploy_id.

site_get
GET https://api.netlify.com/api/v1/sites/{site_id}
Required fields: site_id.

site_list
GET https://api.netlify.com/api/v1/sites
Required fields: none.

site_delete
DELETE https://api.netlify.com/api/v1/sites/{site_id}
Required fields: site_id.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'deploy_create'.
Allowed values:
deploy_create (Deploy Create)
deploy_get (Deploy Get)
deploy_list (Deploy List)
deploy_cancel (Deploy Cancel)
site_get (Site Get)
site_list (Site List)
site_delete (Site Delete)
listen (Listen (Incoming))

site_id
Optional. Text. Netlify site id for deploy_ and site_. Example: 1d01c82b-xxxx.
Allowed values: text. Leave it empty to omit it.
Required when the operation is deploy_create, deploy_list, site_get, or site_delete.

deploy_id
Optional. Text. Deploy id for deploy_get / deploy_cancel.
Allowed values: text. Leave it empty to omit it.
Required when the operation is deploy_get or deploy_cancel.

files
Optional. An object. deploy_create files map {path: sha1}. Official digest deploy.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on deploy_create as body.

draft
Optional. Yes or no. deploy_create draft flag. Example: true.
Allowed values: yes or no.
Stored default: no.
Also sent on deploy_create as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or raw text.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
deploy_create (Deploy Create)
deploy_get (Deploy Get)
deploy_list (Deploy List)
deploy_cancel (Deploy Cancel)
site_get (Site Get)
site_list (Site List)
site_delete (Site Delete)
listen (Listen (Incoming))
Default: deploy_create.
Choosing listen waits for an incoming webhook and does not use the input port.

Token
Required. Secret text. Netlify personal access token. Authorization: Bearer.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
