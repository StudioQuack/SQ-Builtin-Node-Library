TRAVIS CI

What this node is for

This node is for Travis CI. Travis CI API v3.
Docs: https://docs.travis-ci.com/user/developer/ and https://developer.travis-ci.com/.
Operations: build_get, build_list, build_cancel, build_restart, build_trigger.
V3 sends header Travis-API-Version: 3 via extraHeaders (https://docs.travis-ci.com/user/triggering-builds/).
Auth secret api_token is instance config only (never on INPUT, never logged).
Failures are output.error.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_token is sent on the Authorization header after token.
The base address is https://api.travis-ci.com.
Every request also sends Travis-API-Version set to 3.

Operations

build_get
GET https://api.travis-ci.com/build/{build_id}
Required fields: build_id.

build_list
GET https://api.travis-ci.com/repo/{slug}/builds
Required fields: slug.
Query fields: limit, offset, state, event_type, branch, sort_by.

build_cancel
POST https://api.travis-ci.com/build/{build_id}/cancel
Required fields: build_id.

build_restart
POST https://api.travis-ci.com/build/{build_id}/restart
Required fields: build_id.

build_trigger
POST https://api.travis-ci.com/repo/{slug}/requests
Required fields: slug.
Body fields: branch, sha, message, config, merge_mode.
branch is sent as request.branch.
sha is sent as request.sha.
message is sent as request.message.
config is sent as request.config.
merge_mode is sent as request.merge_mode.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'build_get'.
Allowed values: build_get, build_list, build_cancel, build_restart, or build_trigger.

build_id
Optional. Text. Travis build id for build_get, build_cancel, build_restart. Example: 123456789.
Allowed values: text. Leave it empty to omit it.
Required when the operation is build_get, build_cancel, or build_restart.

slug
Optional. Text. Repository slug owner/name, URL-encoded as owner%2Fname in the path. Required for build_list and build_trigger. Example: travis-ci%2Ftravis-core.
Allowed values: text. Leave it empty to omit it.
Required when the operation is build_list or build_trigger.

limit
Optional. A number. build_list page size (Travis v3 limit). Positive integer. Example: 25.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on build_list as query.

offset
Optional. A number. build_list offset for pagination. Non-negative integer. Example: 0.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on build_list as query.

branch
Optional. Text. Git branch to build (build_trigger) or filter (build_list). Example: master. Nested as request.branch on trigger.
Allowed values: text. Leave it empty to omit it.
Also sent on build_list as query, build_trigger as body.

sha
Optional. Text. Commit SHA to build on build_trigger. Omit to use the branch tip. Example: bf944c952724dd2f00ff0c466a5e217d10f73bea.
Allowed values: text. Leave it empty to omit it.
Also sent on build_trigger as body.

message
Optional. Text. Commit/request message override on build_trigger. Example: API build. Nested as request.message.
Allowed values: text. Leave it empty to omit it.
Also sent on build_trigger as body.

config
Optional. An object. Travis job config overlay on build_trigger (env, script, and similar values). Keys override.travis.yml. Example: {"script":"echo FOO"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on build_trigger as body.

merge_mode
Optional. Text. How request.config merges with.travis.yml on build_trigger. Example: deep_merge.
Allowed values: deep_merge_append, deep_merge, merge, or replace.
Also sent on build_trigger as body.

state
Optional. Text. build_list filter. Accepted: created or started or passed or failed or canceled or errored. Example: passed.
Allowed values: text. Leave it empty to omit it.
Also sent on build_list as query.

event_type
Optional. Text. build_list filter. Accepted: push or pull_request then a vertical bar then api then a vertical bar then cron. Example: api.
Allowed values: text. Leave it empty to omit it.
Also sent on build_list as query.

sort_by
Optional. Text. build_list sort. Example: id:desc. Official Travis v3 collection sort_by.
Allowed values: text. Leave it empty to omit it.
Also sent on build_list as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.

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
Required. A choice. Official API operation.
Allowed values: build_get, build_list, build_cancel, build_restart, or build_trigger.
Default: build_get.

Api Token
Required. Secret text. Travis CI API token. Authorization: token the token. Header Travis-API-Version: 3 is sent via extraHeaders. travis-ci.com (org is legacy).
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
