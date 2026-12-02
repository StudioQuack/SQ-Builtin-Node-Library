MIXPANEL

What this node is for

Use Mixpanel for Ingestion + Query + Export APIs. No single version number; Ingestion OpenAPI
1.0.0.

How it works

Ingest vs query use different auth: this spec uses HTTP Basic service account (userKey
service_account_user + secret service_account_secret) which is required for import/query/export.
Default hosts are US; region=eu or in is not interpolated. The node signs the call with HTTP
Basic authentication. The user name is service_account_user and the password is
service_account_secret. Calls go to https://api.mixpanel.com. Choose the operation in settings,
or send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input.

Operations

track
The call is POST /track?verbose=1. Required on this operation: events. Body fields: events.

import
The call is POST /import?strict=1. Required on this operation: events, project_id. Query fields:
project_id. Body fields: events.

engage.set
The call is POST /engage?verbose=1&ip=0. Required on this operation: distinct_id, properties.
Body fields: payload.

engage.unset
The call is POST /engage?verbose=1&ip=0. Required on this operation: distinct_id, properties.
Body fields: payload.

export
The call is GET /api/2.0/export. Required on this operation: project_id, from_date, to_date.
Query fields: project_id, from_date, to_date, where.

insights.query
The call is GET /api/2.0/insights. Required on this operation: project_id, bookmark_id. Query
fields: project_id, bookmark_id, workspace_id.

funnel.query
The call is GET /api/2.0/funnels. Required on this operation: project_id, funnel_id. Query
fields: project_id, funnel_id, from_date, to_date.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: track or import or engage.set or
engage.unset or export or insights.query or funnel.query.
Optional. Text. The stored default is track.
Allowed values: track or import or engage.

events
JSON array of event objects for track / import. A list of JSON object strings is parsed.
Official body is that array, not a wrapper. Example:
[{"event":"Signup","properties":{"distinct_id":"u1","token":"…"}}].
Optional. A list.
Allowed values: a list, as described above.

event
Single event name for track when events is omitted. Sent with properties and distinct_id as one
event. Example: Signup.
Optional. Text.
Allowed values: text, as described above.

properties
Track properties, or the engage.set map. distinct_id is copied in when missing. engage.unset
uses the property names. Import also needs time and $insert_id.
Optional. An object.
Allowed values: an object, as described above.

distinct_id
End-user id for engage.set / engage.unset and optional track. Example: user-42.
Optional. Text.
Allowed values: text, as described above.

project_id
Mixpanel project id for import / export / insights / funnel. Example: 1234567.
Optional. Text.
Allowed values: text, as described above.

from_date
export / funnel.query start date YYYY-MM-DD.
Optional. Text.
Allowed values: text, as described above.

to_date
export / funnel.query end date YYYY-MM-DD.
Optional. Text.
Allowed values: text, as described above.

where
export segmentation expression. Example: properties["$os"] == "Windows".
Optional. Text.
Allowed values: text, as described above.

bookmark_id
insights.query saved bookmark id.
Optional. A number.
Allowed values: a number, as described above.

workspace_id
insights.query workspace id.
Optional. A number.
Allowed values: a number, as described above.

funnel_id
funnel.query funnel id.
Optional. A number.
Allowed values: a number, as described above.

$distinct_id
engage raw $distinct_id when not using distinct_id.
Optional. Text.
Allowed values: text, as described above.

$set
engage.set property map. Example: {"plan":"pro"}.
Optional. An object.
Allowed values: an object, as described above.

$token
Project token for engage when not using the service-account project. Never log.
Optional. Text.
Allowed values: text, as described above.

$unset
engage.unset list of property names. Example: ["plan"].
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
track or import or engage.set or engage.unset or export or insights.query or funnel.query.
Required. A choice. The stored default is track.
Allowed values: track, import, engage.set, engage.unset, export, insights.query, funnel.query.

Service account user
The stored name is service_account_user. Mixpanel service account username. HTTP Basic user.
Required for import / query / export.
Required. Text.
Allowed values: text, as described above.

Service account secret
The stored name is service_account_secret. Mixpanel service account secret (a secret stored on
the node). HTTP Basic password. Shown once at creation. Never on input. Never log.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Project id
The stored name is project_id. Numeric project id. Query param for import/query/export when
input omits it.
Optional. Text.
Allowed values: text, as described above.

Region
The stored name is region. us or eu or in, must match Project Settings to Data Residency. this
node paths are US hosts; EU/IN require a host swap the handler cannot do yet.
Required. A choice. The stored default is us.
Allowed values: us, eu, in.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
