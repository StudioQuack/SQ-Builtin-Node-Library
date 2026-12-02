AMPLITUDE

What this node is for

Official Amplitude HTTP V2 (POST https://api2.amplitude.com/2/httpapi) plus Identify,
Group Identify, Batch, Export API v2, and Taxonomy. US ingest host api2.amplitude.com;
Export/Taxonomy per-op baseUrl https://amplitude.com (GET /api/2/export, GET
/api/2/taxonomy/event) with extraHeaders Authorization: Basic {basic_token} (precomputed
Base64 of api_key:secret_key). Ingest sends api_key in the JSON or form body and as the
query api_key.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key as a query parameter named api_key.

Calls go to https://api2.amplitude.com.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

event.track
Real-time events (JSON { api_key, events }). The node calls POST
https://api2.amplitude.com/2/httpapi. Required: events. The body also includes api_key
and options when those values are set. The body is JSON.

identify
User properties without an event (x-www-form-urlencoded). The node calls POST
https://api2.amplitude.com/identify. Required: identification. The body also includes
api_key when those values are set. The body is form fields.

group.identify
Group properties (x-www-form-urlencoded). The node calls POST
https://api2.amplitude.com/groupidentify. Required: identification. The body also
includes api_key when those values are set. The body is form fields.

event.batch
Batch Event Upload (higher volume; not HTTP V2). The node calls POST
https://api2.amplitude.com/batch. Required: events. The body also includes api_key and
options when those values are set. The body is JSON.

export.download
Hourly zip export (start/end YYYYMMDDTHH). The node calls GET
https://amplitude.com/api/2/export. Required: start and end. The query string includes
start and end. Every call also sends Authorization set to Basic {basic_token}. This
operation uses its own base address, shown above.

taxonomy.list
List taxonomy resources. The node calls GET https://amplitude.com/api/2/taxonomy/event.
The query string includes showDeleted. Every call also sends Authorization set to Basic
{basic_token}. This operation uses its own base address, shown above.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: event.track, identify, group.identify, event.batch, export.download, and
taxonomy.list. Default is event.track.

events
Array of Amplitude event objects (event_type + user_id and/or device_id). HTTP V2: keep
under 1 MB and prefer at most 10 events. Required for event.track and event.batch.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

options
HTTP V2 options object (e.g. min_id_length). Used when the operation is event.track and
event.batch.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

identification
Identify/groupidentify payload (user_id/device_id or group_type/group_value +
user_properties/group_properties). Required for identify and group.identify.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

start
Export first hour YYYYMMDDTHH (UTC upload time). Required for export.download.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

end
Export last hour YYYYMMDDTHH; max span 365 days. Required for export.download.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

showDeleted
Query-string parameter showDeleted for operation: taxonomy.list. Used when the operation
is taxonomy.list.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
HTTP status (200 track; export 200).
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: event.track, identify, group.identify, event.batch, export.download, and
taxonomy.list. Default is event.track.

Api Key
Stored as api_key. Project API key (query api_key). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Server Zone
Stored as server_zone. Project residency. Packaged baseUrl is US api2.amplitude.com. EU
ingest is api.eu.amplitude.com; EU analytics is analytics.eu.amplitude.com.
Optional. The value is one of the listed choices.
Allowed values: us and eu. Default is us.

Export Basic token
Stored as basic_token. Base64(api_key:secret_key) for Export/Taxonomy HTTP Basic.
Precompute locally; extraHeaders send Authorization: Basic {basic_token} on those ops
only (ingest still uses query api_key).
https://amplitude.com/docs/apis/analytics/export.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
