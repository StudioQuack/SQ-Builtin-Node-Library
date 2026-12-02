TRAVIS CI

What this node is for

https://docs.travis-ci.com/user/developer/ and https://developer.travis-ci.com/.
Operations: build_get, build_list, build_cancel, build_restart, build_trigger. V3 sends
header Travis-API-Version: 3 via extraHeaders
(https://docs.travis-ci.com/user/triggering-builds. Auth secret api_token is instance
config only (never on INPUT, never logged). listen/trigger are kind:ingress, use a
workflow message start/catch/boundary event. Failures are output.error.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.travis-ci.com. The Api Token setting is sent in the Authorization
header after the prefix token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. Every call also sends Travis-API-Version set from 3.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

build_get

GET https://api.travis-ci.com/build/{build_id}. Requires build_id. Path fields:
build_id.

build_list

GET https://api.travis-ci.com/repo/{slug}/builds. Requires slug. Path fields: slug.
Query fields: limit, offset, state, event_type, branch, and sort_by.

build_cancel

POST https://api.travis-ci.com/build/{build_id}/cancel. Requires build_id. Path fields:
build_id.

build_restart

POST https://api.travis-ci.com/build/{build_id}/restart. Requires build_id. Path fields:
build_id.

build_trigger

POST https://api.travis-ci.com/repo/{slug}/requests. Requires slug. Path fields: slug.
Body fields: branch, sha, message, config, and merge_mode. Field placement: branch is
sent as request.branch, sha is sent as request.sha, message is sent as request.message,
config is sent as request.config, and merge_mode is sent as request.merge_mode.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets here.

operation

Which official API call to run. Accepted values: build_get or build_list or build_cancel
or build_restart or build_trigger. Prefer the instance config operation select.
listen/trigger are ingress: they do not call HTTP, use a workflow message event.
Example: 'build_get'. Optional.
Allowed values: build_get, build_list, build_cancel, build_restart, and build_trigger.

build_id

Travis build id for build_get, build_cancel, build_restart. Example: 123456789. Optional
here. Required for build_get, build_cancel, and build_restart.
Allowed values: text.

slug

Repository slug owner/name, URL-encoded as owner%2Fname in the path. Required for
build_list and build_trigger. Example: travis-ci%2Ftravis-core. Optional here. Required
for build_list and build_trigger.
Allowed values: text.

limit

build_list page size (Travis v3 limit). Positive integer. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

offset

build_list offset for pagination. Non-negative integer. Example: 0. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

branch

Git branch to build (build_trigger) or filter (build_list). Example: master. Nested as
request.branch on trigger. https://docs.travis-ci.com/user/triggering-builds/ Optional.
Allowed values: text.

sha

Commit SHA to build on build_trigger. Omit to use the branch tip. Example:
bf944c952724dd2f00ff0c466a5e217d10f73bea. Nested as request.sha. Optional.
Allowed values: text.

message

Commit/request message override on build_trigger. Example: API build. Nested as
request.message. Optional.
Allowed values: text.

config

Travis job config overlay on build_trigger (env, script, …). Keys override.travis.yml.
Example: {"script":"echo FOO"}. Nested as request.config. Optional.
Allowed values: an object.

merge_mode

How request.config merges with.travis.yml on build_trigger. Accepted values:
deep_merge_append or deep_merge or merge or replace. Example: deep_merge. Optional.
Allowed values: deep_merge_append, deep_merge, merge, and replace.

state

build_list filter. Accepted: created or started or passed or failed or canceled or
errored. Example: passed. Optional.
Allowed values: created, started, passed, failed, and canceled.

event_type

build_list filter. Accepted: push or pull_request or api or cron. Example: api.
Optional.
Allowed values: push, pull_request, and api.

sort_by

build_list sort. Example: id:desc. Official Travis v3 collection sort_by. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success {status:ok, http_status, data}. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or raw text. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Official API operation. Accepted values: build_get, build_list, build_cancel,
build_restart, build_trigger. listen is workflow ingress, not a socket. Required.
Allowed values: build_get, build_list, build_cancel, build_restart, and build_trigger.
Default: build_get.

Api Token

Travis CI API token. Authorization: token. Header Travis-API-Version: 3 is sent via
extraHeaders. travis-ci.com (org is legacy). Store this as a credential. Do not send it
on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status:ok,
http_status, data}. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
