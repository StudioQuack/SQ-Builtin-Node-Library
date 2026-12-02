Amplitude

What this node is for

Amplitude, HTTP V2 ingest + export/taxonomy. Official Amplitude HTTP V2 (POST https://api2.amplitude.com/2/httpapi) plus Identify, Group Identify, Batch, Export API v2, and Taxonomy. US ingest host api2.amplitude.com; Export/Taxonomy per-op baseUrl https://amplitude.com (GET /api/2/export, GET /api/2/taxonomy/event) with extra headers Authorization: Basic {basic_token} (precomputed Base64 of api_key:secret_key).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent on the query string. The service address starts at https://api2.amplitude.com. Ingest sends api_key in the JSON or form body and as the query api_key. Identify posts identification as a JSON array. Customer owns the Amplitude project. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

event.track
Event.track. Method POST. Path /2/httpapi. The call requires events. Body fields: api_key, events, and options. The body is sent as application/json.

identify
Identify. Method POST. Path /identify. The call requires identification. Body fields: api_key and identification. The body is sent as application/x-www-form-urlencoded.

group.identify
Group.identify. Method POST. Path /groupidentify. The call requires identification. Body fields: api_key and identification. The body is sent as application/x-www-form-urlencoded.

event.batch
Event.batch. Method POST. Path /batch. The call requires events. Body fields: api_key, events, and options. The body is sent as application/json.

export.download
Export.download. Method GET. Path /api/2/export. The call requires start and end. Query fields: start and end.

taxonomy.list
Taxonomy.list. Method GET. Path /api/2/taxonomy/event. Query fields: showDeleted.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb.
Optional.
Allowed values: event.track, identify, group.identify, event.batch, export.download, or taxonomy.list. Default is event.track.

events
Array of Amplitude event objects (event_type + user_id and/or device_id). HTTP V2: keep under 1 MB and prefer ≤10 events.
Optional.
Allowed values: an object. Default is an empty object.

options
HTTP V2 options object (e.g. min_id_length).
Optional.
Allowed values: an object. Default is an empty object.

identification
Identify/groupidentify payload (user_id/device_id or group_type/group_value + user_properties/group_properties).
Optional.
Allowed values: an object. Default is an empty object.

start
Export first hour YYYYMMDDTHH (UTC upload time).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

end
Export last hour YYYYMMDDTHH; max span 365 days.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

showDeleted
Query-string parameter showDeleted for operation: taxonomy.list.
Optional.
Allowed values: yes or no. Default is no.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON body. Minimize retained PII.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: event.track, identify, group.identify, event.batch, export.download, taxonomy.list.
Required.
Allowed values: event.track, identify, group.identify, event.batch, export.download, or taxonomy.list. Default is event.track.

Api Key
Project API key (query api_key). Never log.
Required.
Allowed values: the secret value.

Server Zone
Project residency. Packaged baseUrl is US api2.amplitude.com. EU ingest is api.eu.amplitude.com; EU analytics is analytics.eu.amplitude.com.
Optional.
Allowed values: us or eu. Default is us.

Export Basic token
Base64(api_key:secret_key) for Export/Taxonomy HTTP Basic. Precompute locally; extra headers send Authorization: Basic {basic_token} on those ops only (ingest still uses query api_key). Never log. https://amplitude.com/docs/apis/analytics/export
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
