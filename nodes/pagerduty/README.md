PagerDuty

What this node is for

Docs: https://developer.pagerduty.com/api-reference/. Operations: incident_create, incident_get, incident_list, incident_update, note_create, note_list, log_get, user_get, oncall_get, listen. REST v2 sends Accept: application/vnd.pagerduty+json;version=2 via extraHeaders.

How it works

The node calls https://api.pagerduty.com. The secret is sent in the Authorization header and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. incident_create sends POST /incidents. Body fields: incident, type, title, service_id, service_type, urgency, incident_key, details. incident_get sends GET /incidents/{id}. Required fields: id. incident_list sends GET /incidents. Query fields: limit, offset, statuses[], service_ids[], urgencies[], user_ids[], since, until. incident_update sends PUT /incidents/{id}. Required fields: id. Body fields: incident, type, title, status, resolution, urgency. note_create sends POST /incidents/{id}/notes. Required fields: id. Body fields: note, content. note_list sends GET /incidents/{id}/notes. Required fields: id. log_get sends GET /incidents/{id}/log_entries. Required fields: id. user_get sends GET /users/{id}. Required fields: id. oncall_get sends GET /oncalls. Query fields: schedule_ids[], user_ids[].

listen does not call the service over HTTP. It receives an inbound event. Start the workflow from a message event. The input port is not the HTTP request for that run.

Every request also sends Accept, From.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Path params such as id match api_spec.json placeholders.

operation

Which official API call to run. EXACT values: incident_create, incident_get, incident_list, incident_update, note_create, note_list, log_get, user_get, oncall_get, listen. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'incident_create'.
Text. Optional. Default: incident_create.

id

Incident or user id.
Text. Optional. Required for incident_get, incident_update, note_create, note_list, log_get, user_get.

incident

Incident envelope escape hatch for incident_create/update. Purpose fields title/type/service_id/urgency/status merge into incident via bodyMap. Example: {"escalation_policy":{"id":"PT20YPA","type":"escalation_policy_reference"}}.
Object. Optional. Used by incident_create, incident_update.

from_email

PagerDuty From header (login email of a valid user). Required by incident_create, incident_update, note_create. Example: oncall@example.com.
Text. Optional.

urgencies[]

incident_list filter. high,low.
Text. Optional. Used by incident_list.

since

incident_list ISO 8601 start.
Text. Optional. Used by incident_list.

until

incident_list ISO 8601 end.
Text. Optional. Used by incident_list.

limit

Query-string parameter limit for operation: incident_list.
Number. Optional. Used by incident_list.

offset

Query-string parameter offset for operation: incident_list.
Number. Optional. Used by incident_list.

statuses[]

Query-string parameter statuses[] for operation: incident_list.
Text. Optional. Used by incident_list.

service_ids[]

Query-string parameter service_ids[] for operation: incident_list.
Text. Optional. Used by incident_list.

note

Note envelope escape hatch for note_create. Purpose field content merges as note.content. Example: {"content":"Checked the disk."}.
Object. Optional. Used by note_create.

type

Incident type on incident_create/update. Nested as incident.type. EXACT create: incident. EXACT update: incident_reference. Example: incident.
Text. Optional. Used by incident_create, incident_update.

title

Incident title on incident_create (required by PagerDuty) and incident_update. Nested as incident.title. Example: The server is on fire.
Text. Optional. Used by incident_create, incident_update.

service_id

Service id on incident_create. Nested as incident.service.id. Pair with service_type=service_reference. Example: PWIXJZS.
Text. Optional. Used by incident_create.

service_type

Service reference type on incident_create. Nested as incident.service.type. EXACT: service_reference. Example: service_reference.
Text. Optional. Used by incident_create.

urgency

Incident urgency on create/update. Nested as incident.urgency. EXACT: high, low. Example: high.
Text. Optional. Used by incident_create, incident_update.

incident_key

Dedupe key on incident_create. Nested as incident.incident_key. Example: disk-full-host-1.
Text. Optional. Used by incident_create.

details

Incident body details on incident_create. Nested as incident.body.details. Example: Disk 92% full on host-1.
Text. Optional. Used by incident_create.

status

Incident status on incident_update. Nested as incident.status. EXACT: acknowledged, resolved. Example: acknowledged.
Text. Optional. Used by incident_update.

resolution

Resolution text on incident_update when status=resolved. Nested as incident.resolution. Example: Rolled back deploy.
Text. Optional. Used by incident_update.

content

Note body on note_create. Nested as note.content. Example: Checked the disk.
Text. Optional. Used by note_create.

schedule_ids[]

Query-string parameter schedule_ids[] for operation: oncall_get.
Text. Optional. Used by oncall_get.

user_ids[]

incident_list assignee filter.
Text. Optional. Used by incident_list, oncall_get.

Output port: output

This port is required. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure.
Text. Optional. Used by incident_update.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body from the official API, or raw text.
Object. Optional.

Settings

Operation

Official API operation. EXACT: incident_create, incident_get, incident_list, incident_update, note_create, note_list, log_get, user_get, oncall_get, listen. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Stored as operation. Required. Choice. Default: incident_create. Allowed values: incident_create, incident_get, incident_list, incident_update, note_create, note_list, log_get, user_get, oncall_get, listen.

Api Token

PagerDuty REST API key. Authorization: Token token=. REST v2 Accept: application/vnd.pagerduty+json;version=2 is sent via extraHeaders (https://developer.pagerduty.com/api-reference/). Include requester in body when the API requires From.
Stored as api_token. Required. Secret.

From email

Default From header for write ops (PagerDuty user email). INPUT from_email wins.
Stored as from_email. Optional. Text.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Stored as timeout_seconds. Optional. Number. Default: 25.

Webhook Key

Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Stored as webhook_key. Optional. Webhook key.

When the call fails

Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
