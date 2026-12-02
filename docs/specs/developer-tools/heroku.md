HEROKU

What this node is for

This node is for Heroku. Heroku Platform API.
Heroku Platform API v3 at https://api.heroku.com.
Accept: application/vnd.heroku+json; version=3.
Auth: Bearer api_key (Heroku API token).
config_set sends a flat JSON map as the whole body.
Docs: https://devcenter.heroku.com/articles/platform-api-reference.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Authorization header as Bearer, then the token.
The base address is https://api.heroku.com.
Every request also sends Accept set to application/vnd.heroku+json; version=3.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

app_get
GET https://api.heroku.com/apps/{app_id_or_name}
Required fields: app_id_or_name.

app_list
GET https://api.heroku.com/apps
Required fields: none.

app_create
POST https://api.heroku.com/apps
Required fields: none.
Body fields: name, region, stack.

dyno_create
POST https://api.heroku.com/apps/{app_id_or_name}/dynos
Required fields: app_id_or_name.
Body fields: command, attach, size, type, env, time_to_live.

dyno_restart
DELETE https://api.heroku.com/apps/{app_id_or_name}/dynos
Required fields: app_id_or_name.

config_get
GET https://api.heroku.com/apps/{app_id_or_name}/config-vars
Required fields: app_id_or_name.

config_set
PATCH https://api.heroku.com/apps/{app_id_or_name}/config-vars
Required fields: app_id_or_name, config_vars.
Body fields: config_vars.
config_vars is sent as $.

release_list
GET https://api.heroku.com/apps/{app_id_or_name}/releases
Required fields: app_id_or_name.

build_create
POST https://api.heroku.com/apps/{app_id_or_name}/builds
Required fields: app_id_or_name.
Body fields: source_blob.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'app_get'.
Allowed values:
app_get (App Get)
app_list (App List)
app_create (App Create)
dyno_create (Dyno Create)
dyno_restart (Dyno Restart)
config_get (Config Get)
config_set (Config Set)
release_list (Release List)
build_create (Build Create)
listen (Listen (Incoming))

app_id_or_name
Optional. Text. App uuid or name.
Allowed values: text. Leave it empty to omit it.
Required when the operation is app_get, dyno_create, dyno_restart, config_get, config_set, release_list, or build_create.

name
Optional. Text. Request-body parameter name for operation: app_create.
Allowed values: text. Leave it empty to omit it.
Also sent on app_create as body.

region
Optional. Text. Request-body parameter region for operation: app_create.
Allowed values: text. Leave it empty to omit it.
Also sent on app_create as body.

stack
Optional. Text. Request-body parameter stack for operation: app_create.
Allowed values: text. Leave it empty to omit it.
Also sent on app_create as body.

command
Optional. Text. Request-body parameter command for operation: dyno_create.
Allowed values: text. Leave it empty to omit it.
Also sent on dyno_create as body.

attach
Optional. Yes or no. dyno_create attach. true attaches this request to the dyno (one-off). Default false.
Allowed values: yes or no.
Stored default: no.
Also sent on dyno_create as body.

source_blob
Optional. An object. build_create source_blob {url, checksum?, version?}. url is a gzip tarball URL. Example: {"url":"https:// and similar values/source.tgz"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on build_create as body.

config_vars
Optional. An object. PATCH /apps/{app}/config-vars whole-body map of NAME→value (bodyMap $). Set a value to null to delete. config_set.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is config_set.

size
Optional. Text. dyno_create size.
Allowed values:
standard-1x
standard-2x
performance-m
performance-l
eco
basic
private-s
private-m
private-l
and similar values
Also sent on dyno_create as body.

type
Optional. Text. dyno_create type (process type). Example: web or worker or run.
Allowed values: text. Leave it empty to omit it.
Also sent on dyno_create as body.

env
Optional. An object. dyno_create env overlay (NAME→value) for this one-off only.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on dyno_create as body.

time_to_live
Optional. A number. dyno_create time_to_live, seconds until the one-off is killed. Example: 1800.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on dyno_create as body.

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
app_get (App Get)
app_list (App List)
app_create (App Create)
dyno_create (Dyno Create)
dyno_restart (Dyno Restart)
config_get (Config Get)
config_set (Config Set)
release_list (Release List)
build_create (Build Create)
listen (Listen (Incoming))
Default: app_get.
Choosing listen waits for an incoming webhook and does not use the input port.

Api Key
Required. Secret text. Heroku API key. Authorization: Bearer. Accept: application/vnd.heroku+json; version=3 is sent on every request via extraHeaders.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Default app
Optional. Text. Stored name: app_id_or_name. Default Heroku app uuid or name when INPUT app_id_or_name is empty.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Region
Optional. Text. Request-body parameter region for operation: app_create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Stack
Optional. Text. Request-body parameter stack for operation: app_create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Name
Optional. Text. Request-body parameter name for operation: app_create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

TTL seconds
Optional. A number. Stored name: time_to_live. dyno_create time_to_live, seconds until the one-off is killed. Example: 1800.
Allowed values: a number.
Default: empty.

Dyno size
Optional. Text. Stored name: size. dyno_create size.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Attach
Optional. Yes or no. dyno_create attach. true attaches this request to the dyno (one-off). Default false.
Allowed values: yes or no.
Default: empty.

Command
Optional. Text. Request-body parameter command for operation: dyno_create.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Dyno env
Optional. An object. Stored name: env. dyno_create env overlay (NAME→value) for this one-off only.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Dyno type / process
Optional. Text. Stored name: type. dyno_create type (process type). Example: web or worker or run.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Config vars
Optional. An object. PATCH /apps/{app}/config-vars whole-body map of NAME→value (bodyMap $). Set a value to null to delete. config_set. Example: {"LOG_LEVEL":"info","OLD_VAR":null}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Source Blob
Optional. An object. build_create source_blob {url, checksum?, version?}. url is a gzip tarball URL. Example: {"url":"https:// and similar values/source.tgz"}.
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
