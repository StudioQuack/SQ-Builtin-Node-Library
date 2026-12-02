Statuspage

What this node is for

Statuspage API v1. Incident/component/subscriber fields nest under incident / component / subscriber. Auth: Authorization OAuth {api_key}. Never log api_key. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.statuspage.io/v1. The node sends the api_key setting in the Authorization header, with the prefix OAuth.

Statuspage documents the Authorization prefix OAuth as the way to send the API key. It is not an OAuth login. This node sends that prefix.

Operations

page_get

Sends GET to /pages/{pageId}. Required input: pageId.

incident_create

Sends POST to /pages/{pageId}/incidents. Required input: pageId, name. Body fields: incident, name, status, impact_override, body, component_ids, components, deliver_notifications.

incident_update

Sends PATCH to /pages/{pageId}/incidents/{incident_id}. Required input: pageId, incident_id. Body fields: incident, name, status, body, component_ids, components, deliver_notifications.

incident_list

Sends GET to /pages/{pageId}/incidents. Required input: pageId.

component_get

Sends GET to /pages/{pageId}/components/{component_id}. Required input: pageId, component_id.

component_update

Sends PATCH to /pages/{pageId}/components/{component_id}. Required input: pageId, component_id, status. Body fields: component, status, name, description.

subscriber_add

Sends POST to /pages/{pageId}/subscribers. Required input: pageId. Body fields: subscriber, email, phone_number, skip_confirmation_notification.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'page_get'.
Optional.
Allowed values: page_get, incident_create, incident_update, incident_list, component_get, component_update, subscriber_add, or listen.

incident_id
Incident id.
Optional.
Allowed values: text.

component_id
Component id.
Optional.
Allowed values: text.

name
Incident name (incident.name) on incident_create (required) / incident_update, or component.name on component_update. Example: Slow API responses.
Optional.
Allowed values: text.

status
incident_create/update: investigating or identified or monitoring or resolved. component_update: operational or degraded_performance or partial_outage or major_outage or under_maintenance.
Optional.
Allowed values: text.

impact_override
incident.impact_override on incident_create. none or minor or major or critical.
Optional.
Allowed values: text.

body
Incident message nested as incident.body on incident_create / incident_update (first/next update text).
Optional.
Allowed values: text.

email
subscriber.email on subscriber_add. Email or phone_number required.
Optional.
Allowed values: text.

phone_number
subscriber.phone_number on subscriber_add (E.164).
Optional.
Allowed values: text.

component_ids
Affected component ids nested as incident.component_ids on incident_create / incident_update.
Optional.
Allowed values: a list.

components
Map of component_id becomes new status nested as incident.components, e.g. {"abc":"degraded_performance"}.
Optional.
Allowed values: an object.

deliver_notifications
incident.deliver_notifications on incident_create / incident_update. Default true.
Optional.
Allowed values: true or false.

description
component.description on component_update.
Optional.
Allowed values: text.

skip_confirmation_notification
subscriber.skip_confirmation_notification on subscriber_add.
Optional.
Allowed values: true or false.

incident
Incident object with name/status/body for incident_create/update. Example: {"name":"Outage","status":"investigating","body":"Looking into it"}.
Optional.
Allowed values: an object.

component
Component object with status for component_update. Example: {"status":"major_outage"}.
Optional.
Allowed values: an object.

subscriber
Subscriber object with email for subscriber_add. Example: {"email":"ops@example.com"}.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: page_get.
Allowed values: page_get:Page Get, incident_create:Incident Create, incident_update:Incident Update, incident_list:Incident List, component_get:Component Get, component_update:Component Update, subscriber_add:Subscriber Add, or listen:Listen (Incoming):listen.

Api Key
Statuspage API key. Authorization: OAuth (header only; query api_key retired 2026-05-15). Never logged.
Required.
Allowed values: a secret. Do not put this value on the input port.

Pageid
Page id you own.
Required.
Allowed values: text.

Incident
Incident object with name/status/body for incident_create/update. Example: {"name":"Outage","status":"investigating","body":"Looking into it"}.
Optional.
Allowed values: an object.

Component
Component object with status for component_update. Example: {"status":"major_outage"}.
Optional.
Allowed values: an object.

Subscriber
Subscriber object with email for subscriber_add. Example: {"email":"ops@example.com"}.
Optional.
Allowed values: an object.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
