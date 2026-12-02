MIXPANEL

What this node is for

Official Mixpanel Ingestion API (api.mixpanel.com), Query API (mixpanel.com/api), and
Raw Data Export (data.mixpanel.com). No single version number; Ingestion OpenAPI 1.0.0.
Ingest vs query use different auth: this spec uses HTTP Basic service account (userKey
service_account_user + secret service_account_secret) which is required for
import/query/export. track/engage officially use project token in event JSON ($token and
properties.token on INPUT); prefer import for server-side events.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node uses HTTP basic authentication. The username is the Service account user. The
password is Service account secret.

Calls go to https://api.mixpanel.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

track
Untrusted and small live events. Last 5 days only. Max 2000 events. The node calls POST
https://api.mixpanel.com/track?verbose=1. Required: events. Placement: events is placed
at the root of the JSON body.

import
Server-side and historical (after 1971-01-01). $insert_id required. The node calls POST
https://api.mixpanel.com/import?strict=1. Required: events and project_id. The query
string includes project_id. Placement: events is placed at the root of the JSON body.

engage.set
People $set. The node calls POST https://api.mixpanel.com/engage?verbose=1&ip=0.
Required: distinct_id and properties. The body also includes payload when those values
are set. Placement: payload is placed at the root of the JSON body.

engage.unset
People $unset. The node calls POST https://api.mixpanel.com/engage?verbose=1&ip=0.
Required: distinct_id and properties. The body also includes payload when those values
are set. Placement: payload is placed at the root of the JSON body.

export
Raw events from_date and to_date. The node calls GET
https://data.mixpanel.com/api/2.0/export. Required: project_id, from_date, and to_date.
The query string includes project_id, from_date, to_date, and where. This operation uses
its own base address, shown above.

insights.query
Saved Insights and Funnel-in-Insights report. The node calls GET
https://mixpanel.com/api/2.0/insights. Required: project_id and bookmark_id. The query
string includes project_id, bookmark_id, and workspace_id. This operation uses its own
base address, shown above.

funnel.query
Maintenance (funnels-query). Prefer insights.query. The node calls GET
https://mixpanel.com/api/2.0/funnels. Required: project_id and funnel_id. The query
string includes project_id, funnel_id, from_date, and to_date. This operation uses its
own base address, shown above.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: track, import, engage.set, engage.unset, export, insights.query, and
funnel.query. Default is track.

events
JSON array of event objects for track and import. A list of JSON object strings is
parsed. Official body is that array, not a wrapper. Example: [{"event":"Signup",
"properties":{"distinct_id":"u1", "token":"."}}]. Required for track and import. On
track the node places it at the root of the JSON body. On import the node places it at
the root of the JSON body.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

event
Single event name for track when events is omitted. Sent with properties and distinct_id
as one event. Example: Signup.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Track properties, or the engage.set map. distinct_id is copied in when missing.
engage.unset uses the property names. Import also needs time and $insert_id. Required
for engage.set and engage.unset.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

distinct_id
End-user id for engage.set and engage.unset and optional track. Example: user-42.
Required for engage.set and engage.unset.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

project_id
Mixpanel project id for import and export and insights and funnel. Example: 1234567.
Required for import, export, insights.query, and funnel.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from_date
export and funnel.query start date YYYY-MM-DD. YYYY-MM-DD. YYYY-MM-DD inclusive (OpenAPI
required). Required for export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

to_date
export and funnel.query end date YYYY-MM-DD. YYYY-MM-DD. YYYY-MM-DD inclusive. Required
for export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

where
export segmentation expression. Example: properties["$os"] == "Windows". Used when the
operation is export.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

bookmark_id
insights.query saved bookmark id. From report URL report-{id}. Required for
insights.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

workspace_id
insights.query workspace id. If the project uses workspaces. Used when the operation is
insights.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

funnel_id
funnel.query funnel id. Saved funnel id. Required for funnel.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

$distinct_id
engage raw $distinct_id when not using distinct_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$set
engage.set property map. Example: {"plan":"pro"}.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

$token
Project token for engage when not using the service-account project.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

$unset
engage.unset list of property names. Example: ["plan"].
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: track, import, engage.set, engage.unset, export, insights.query, and
funnel.query. Default is track.

Service account user
Stored as service_account_user. Mixpanel service account username. HTTP Basic user.
Required for import and query and export.
Required. The value is text.
Allowed values: text. There is no default.

Service account secret
Stored as service_account_secret. Mixpanel service account secret. HTTP Basic password.
Shown once at creation. Never on INPUT.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Project id
Stored as project_id. Numeric project id. Query param for import/query/export when INPUT
omits it.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Region
us, eu, in, must match Project Settings to Data Residency. paths are US hosts; EU/IN
require a host swap the handler cannot do yet.
Required. The value is one of the listed choices.
Allowed values: us, eu, and in. Default is us.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Optional. The value is a number.
Allowed values: a number. Default is 30.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.
