DOCKER HUB

What this node is for
Docs: https://docs.docker.com/reference/api/hub/latest/. Operations: repo_get, repo_list,
tag_list, tag_delete, webhook_set, listen. Docker Hub HTTP API.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://hub.docker.com/v2. The node sends Access Token in the Authorization header, after
Bearer. A successful call returns status ok, the HTTP status, and the provider body in data.
Listen or trigger operations wait for an incoming event instead of calling out.

Operations

repo_get
The node sends GET /namespaces/namespace/repositories/name. Required: namespace, name.

repo_list
The node sends GET /namespaces/namespace/repositories. Required: namespace.

tag_list
The node sends GET /namespaces/namespace/repositories/name/tags. Required: namespace, name.

tag_delete
The node sends DELETE /repositories/namespace/name/tags/tag. Required: namespace, name, tag.

webhook_set
The node sends POST /webhooks/namespace/name/. Required: namespace, name, webhook_url.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: repo_get, repo_list, tag_list, tag_delete,
webhook_set, listen. Prefer the instance config operation select. Example: 'repo_get'.
Optional. Text.
Allowed values: repo_get (Repo Get), repo_list (Repo List), tag_list (Tag List), tag_delete (Tag
Delete), webhook_set (Webhook Set), listen (Listen (Incoming)).

namespace
Hub namespace / org. Required for repo_get, repo_list, tag_list, tag_delete, webhook_set. If you
set this, it overrides the setting with the same name.
Optional. Text.

name
Repository name. Required for repo_get, tag_list, tag_delete, webhook_set.
Optional. Text.

tag
Tag name. Required for tag_delete.
Optional. Text.

page
Sent with the call as page. Used by repo_list, tag_list.
Optional. A number.

page_size
Sent with the call as page size. Used by repo_list, tag_list.
Optional. A number.

webhook_url
Sent with the call as webhook url. Required for webhook_set.
Optional. Text.

expect_final_callback
webhook_set expect_final_callback. Used by webhook_set.
Optional. Yes or no.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: repo_get, repo_list, tag_list, tag_delete, webhook_set,
listen.
Required. A choice.
Allowed values: repo_get (Repo Get), repo_list (Repo List), tag_list (Tag List), tag_delete (Tag
Delete), webhook_set (Webhook Set), listen (Listen (Incoming)).
Default: repo_get.

Access Token
Docker Hub JWT from POST https://hub.docker.com/v2/auth/token (identifier + PAT/OAT secret). Do
not send a PAT as Bearer. /v2/users/login is deprecated. Never logged. Store this as a secret.
Do not send it on the input.
Required. A secret.

namespace
Default Docker Hub namespace / org when INPUT namespace is empty. The input value overrides this
when both are set.
Optional. Text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine stateful budget (~300s).
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
