HEROKU

What this node is for

This node reads and creates Heroku apps, runs or restarts dynos, reads and sets config vars, and lists releases and builds. Auth: Bearer api_key (Heroku API token). Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://api.heroku.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

app_get
Sends GET https://api.heroku.com/apps/{app_id_or_name}. You must send app_id_or_name.

app_list
Sends GET https://api.heroku.com/apps. No input field is required beyond the settings.

app_create
Sends POST https://api.heroku.com/apps. No input field is required beyond the settings.

dyno_create
Sends POST https://api.heroku.com/apps/{app_id_or_name}/dynos. You must send app_id_or_name.

dyno_restart
Sends DELETE https://api.heroku.com/apps/{app_id_or_name}/dynos. You must send app_id_or_name.

config_get
Sends GET https://api.heroku.com/apps/{app_id_or_name}/config-vars. You must send app_id_or_name.

config_set
Sends PATCH https://api.heroku.com/apps/{app_id_or_name}/config-vars. You must send app_id_or_name and config_vars.

release_list
Sends GET https://api.heroku.com/apps/{app_id_or_name}/releases. You must send app_id_or_name.

build_create
Sends POST https://api.heroku.com/apps/{app_id_or_name}/builds. You must send app_id_or_name.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. EXACT values: app_get or app_list or app_create or dyno_create or dyno_restart or config_get or config_set or release_list or build_create or listen. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'app_get'.
Optional. Text.
Allowed values: app_get (App Get), app_list (App List), app_create (App Create), dyno_create (Dyno Create), dyno_restart (Dyno Restart), config_get (Config Get), config_set (Config Set), release_list (Release List), build_create (Build Create), or listen (Listen (Incoming)).

app_id_or_name
App uuid or name.
Optional. Text. Required when you run app_get, dyno_create, dyno_restart, config_get, config_set, or release_list and 1 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
The name of this record. The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

region
The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

stack
The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

command
The node sends it in the JSON body for dyno_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

attach
dyno_create attach. true attaches this request to the dyno (one-off). Default false.
Optional. Yes or no.
Allowed values: Yes or no.

source_blob
build_create source_blob {url, checksum?, version?}. url is a gzip tarball URL. Example: {"url":"https://…/source.tgz"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

config_vars
PATCH /apps/{app}/config-vars whole-body map of NAME then value (bodyMap $). Set a value to null to delete. config_set. Example: {"LOG_LEVEL":"info","OLD_VAR":null}. On config_set, the node writes it to the entire request body.
Optional. Object. Required when you run config_set.
Allowed values: One object. Leave it empty to omit it.

size
dyno_create size. EXACT: standard-1x or standard-2x or performance-m or performance-l or eco or basic or private-s or private-m or private-l or …
Optional. Text.
Allowed values: standard-1x or standard-2x or performance-m or performance-l or eco or basic or private-s or private-m or private-l or ….

type
dyno_create type (process type). Example: web or worker or run.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

env
dyno_create env overlay (NAME then value) for this one-off only.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

time_to_live
dyno_create time_to_live, seconds until the one-off is killed. Example: 1800.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or raw text.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Official API operation. EXACT: app_get, app_list, app_create, dyno_create, dyno_restart, config_get, config_set, release_list, build_create, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is app_get.
Allowed values: app_get (App Get), app_list (App List), app_create (App Create), dyno_create (Dyno Create), dyno_restart (Dyno Restart), config_get (Config Get), config_set (Config Set), release_list (Release List), build_create (Build Create), or listen (Listen (Incoming)).

Api Key
Stored as api_key. Heroku API key. Authorization: Bearer. Accept: application/vnd.heroku+json; version=3 is sent on every request via extraHeaders. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Default app
Default Heroku app uuid or name when input app_id_or_name is empty.
Optional. Text. Required when you run app_get, dyno_create, dyno_restart, config_get, config_set, or release_list and 1 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

Region
Stored as region. The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Stack
Stored as stack. The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Name
The name of this record. The node sends it in the JSON body for app_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

TTL seconds
dyno_create time_to_live, seconds until the one-off is killed. Example: 1800.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Dyno size
dyno_create size. EXACT: standard-1x or standard-2x or performance-m or performance-l or eco or basic or private-s or private-m or private-l or …
Optional. Text.
Allowed values: standard-1x or standard-2x or performance-m or performance-l or eco or basic or private-s or private-m or private-l or ….

Attach
dyno_create attach. true attaches this request to the dyno (one-off). Default false.
Optional. Yes or no.
Allowed values: Yes or no.

Command
Stored as command. The node sends it in the JSON body for dyno_create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Dyno env
dyno_create env overlay (NAME then value) for this one-off only.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Dyno type / process
dyno_create type (process type). Example: web or worker or run.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Config vars
Stored as config_vars. PATCH /apps/{app}/config-vars whole-body map of NAME then value (bodyMap $). Set a value to null to delete. config_set. Example: {"LOG_LEVEL":"info","OLD_VAR":null}. On config_set, the node writes it to the entire request body.
Optional. Object. Required when you run config_set.
Allowed values: One object. Leave it empty to omit it.

Source Blob
build_create source_blob {url, checksum?, version?}. url is a gzip tarball URL. Example: {"url":"https://…/source.tgz"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
