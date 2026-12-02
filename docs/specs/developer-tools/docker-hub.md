DOCKER HUB

What this node is for

This node is for Docker Hub. Docker Hub HTTP API.
Docs: https://docs.docker.com/reference/api/hub/latest/.
Operations: repo_get, repo_list, tag_list, tag_delete, webhook_set, listen.
Auth: exchange username+PAT at POST /v2/auth/token and send the JWT as Authorization: Bearer (PAT is not a bearer; /v2/users/login is deprecated).
Auth secret access_token is instance config only (never on INPUT, never logged).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://hub.docker.com/v2.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

repo_get
GET https://hub.docker.com/v2/namespaces/{namespace}/repositories/{name}
Required fields: namespace, name.

repo_list
GET https://hub.docker.com/v2/namespaces/{namespace}/repositories
Required fields: namespace.
Query fields: page, page_size.

tag_list
GET https://hub.docker.com/v2/namespaces/{namespace}/repositories/{name}/tags
Required fields: namespace, name.
Query fields: page, page_size, name.

tag_delete
DELETE https://hub.docker.com/v2/repositories/{namespace}/{name}/tags/{tag}
Required fields: namespace, name, tag.

webhook_set
POST https://hub.docker.com/v2/webhooks/{namespace}/{name}/
Required fields: namespace, name, webhook_url.
Body fields: name, webhook_url, expect_final_callback.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'repo_get'.
Allowed values: repo_get (Repo Get), repo_list (Repo List), tag_list (Tag List), tag_delete (Tag Delete), webhook_set (Webhook Set), or listen (Listen (Incoming)).

namespace
Optional. Text. Hub namespace / org.
Allowed values: text. Leave it empty to omit it.
Required when the operation is repo_get, repo_list, tag_list, tag_delete, or webhook_set.

name
Optional. Text. Repository name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is repo_get, tag_list, tag_delete, or webhook_set.

tag
Optional. Text. Tag name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is tag_delete.

page
Optional. A number. Query-string parameter page for operations: repo_list, tag_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on repo_list as query, tag_list as query.

page_size
Optional. A number. Query-string parameter page_size for operations: repo_list, tag_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on repo_list as query, tag_list as query.

webhook_url
Optional. Text. Request-body parameter webhook_url for operation: webhook_set.
Allowed values: text. Leave it empty to omit it.
Required when the operation is webhook_set.

expect_final_callback
Optional. Yes or no. webhook_set expect_final_callback.
Allowed values: yes or no.
Stored default: no.
Also sent on webhook_set as body.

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
Allowed values: repo_get (Repo Get), repo_list (Repo List), tag_list (Tag List), tag_delete (Tag Delete), webhook_set (Webhook Set), or listen (Listen (Incoming)).
Default: repo_get.
Choosing listen waits for an incoming webhook and does not use the input port.

Access Token
Required. Secret text. Docker Hub JWT from POST https://hub.docker.com/v2/auth/token (identifier + PAT/OAT secret). Do not send a PAT as Bearer. /v2/users/login is deprecated. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

namespace
Optional. Text. Default Docker Hub namespace / org when INPUT namespace is empty.
Allowed values: text, unless the description above names a tighter set.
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
