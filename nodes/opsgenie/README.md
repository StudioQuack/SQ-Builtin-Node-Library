Opsgenie

What this node is for

Docs: https://docs.opsgenie.com/docs/api-overview. Atlassian end of support is 2027-04-05 (REST APIs remain until then; migrate to Jira Service Management or Compass Operations APIs). Operations: alert_create, alert_get, alert_ack, alert_close, alert_note, incident_create, schedule_oncall, heartbeat_ping, listen.

How it works

The node calls https://{api_region}. The secret is sent in the Authorization header and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. alert_create sends POST /v2/alerts. Required fields: message. Body fields: message, alias, description, priority, responders, visibleTo, actions, tags, details, entity, source, user, note. alert_get sends GET /v2/alerts/{id}. Required fields: id. Query fields: identifierType. alert_ack sends POST /v2/alerts/{id}/acknowledge. Required fields: id. Query fields: identifierType. Body fields: note. alert_close sends POST /v2/alerts/{id}/close. Required fields: id. Query fields: identifierType. Body fields: note. alert_note sends POST /v2/alerts/{id}/notes. Required fields: id, note. Query fields: identifierType. Body fields: note. incident_create sends POST /v1/incidents/create. Required fields: message. Body fields: message, description, priority, responders, tags, details, note. schedule_oncall sends GET /v2/schedules/{id}/on-calls. Required fields: id. heartbeat_ping sends POST /v2/heartbeats/{name}/ping. Required fields: name.

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Path params such as id match api_spec.json placeholders.

operation

Which official API call to run. EXACT values: alert_create, alert_get, alert_ack, alert_close, alert_note, incident_create, schedule_oncall, heartbeat_ping, listen. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'alert_create'.
Text. Optional. Default: alert_create.

id

Alert, incident, or schedule id.
Text. Optional. Required for alert_get, alert_ack, alert_close, alert_note, schedule_oncall.

name

Heartbeat name.
Text. Optional. Required for heartbeat_ping.

message

Alert/incident message.
Text. Optional. Required for alert_create, incident_create.

alias

Request-body parameter alias for operation: alert_create.
Text. Optional. Used by alert_create.

description

Request-body parameter description for operations: alert_create, incident_create.
Text. Optional. Used by alert_create, incident_create.

priority

Request-body parameter priority for operations: alert_create, incident_create.
Number. Optional. Used by alert_create, incident_create.

responders

Request-body parameter responders for operation: alert_create.
Text. Optional. Used by alert_create, incident_create.

visibleTo

alert_create teams/users who can see the alert. [{type, id, name}].
List. Optional. Used by alert_create.

actions

alert_create custom action names. Example: ["Restart"].
List. Optional. Used by alert_create.

tags

alert_create / incident_create tags. Example: ["prod","payments"].
List. Optional. Used by alert_create, incident_create.

details

alert_create / incident_create extra key/value details.
Object. Optional. Used by alert_create, incident_create.

entity

alert_create entity (host/service). Example: payments-api.
Text. Optional. Used by alert_create.

source

alert_create source. Example: studioquack.
Text. Optional. Used by alert_create.

user

alert_create display user. Example: workflow.
Text. Optional. Used by alert_create.

identifierType

Query-string parameter identifierType for operations: alert_get, alert_ack, alert_close, alert_note.
Text. Optional. Used by alert_get, alert_ack, alert_close, alert_note.

note

Free-text note for alert_note (required), alert_ack, alert_close, alert_create and incident_create. Max 25000 characters. Example: Restarted the payment worker.
Text. Optional. Required for alert_note.

api_region

Opsgenie API region host. EXACT: api.opsgenie.com (US), api.eu.opsgenie.com (EU). Example: api.eu.opsgenie.com.
Text. Optional. Default: api.opsgenie.com.

Output port: output

This port is required. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body from the official API, or raw text.
Object. Optional.

Settings

Operation

Official API operation. EXACT: alert_create, alert_get, alert_ack, alert_close, alert_note, incident_create, schedule_oncall, heartbeat_ping, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: alert_create. Allowed values: alert_create, alert_get, alert_ack, alert_close, alert_note, incident_create, schedule_oncall, heartbeat_ping, listen.

Api Key

Opsgenie API key. Authorization: GenieKey . EU accounts also set api_host to api.eu.opsgenie.com. Product sunset 2027-04-05, https://www.atlassian.com/software/opsgenie/migration.
Stored as api_key. Required. Secret.

API Host

Opsgenie API host for the account's region. EXACT: api.opsgenie.com (US, default), api.eu.opsgenie.com (EU). Example: api.eu.opsgenie.com.
Stored as api_host. Optional. Choice. Default: api.opsgenie.com. Allowed values: api.opsgenie.com, api.eu.opsgenie.com.

API Region

Opsgenie API region host. EXACT: api.opsgenie.com (US), api.eu.opsgenie.com (EU). Example: api.eu.opsgenie.com.
Stored as api_region. Optional. Choice. Default: api.opsgenie.com. Allowed values: api.opsgenie.com, api.eu.opsgenie.com.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Stored as webhook_key. Optional. Webhook key.

Webhook Auth Header Secret

Provider webhook secret verified in constant time against inbound header X-Opsgenie-Token. Never logged.
Stored as webhook_secret. Optional. Secret.

Webhook Auth Header Name

HTTP header name carrying the provider webhook secret (default: X-Opsgenie-Token).
Stored as webhook_header_name. Optional. Text. Default: X-Opsgenie-Token.

When the call fails

Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
