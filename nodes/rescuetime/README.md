RescueTime

What this node is for

RescueTime Developers API via this node (nodes/rescuetime/the operation list). Official RescueTime Analytic Data API. Recommended auth is Authorization: Bearer (query param key= is still accepted by RescueTime but not used here. This node query auth would send api_key= which is not the documented param name). Personal productivity / PII. GDPR minimize; never log raw timelines. Official docs: OUTPUT is {status, http_status, data} or {error}. Secrets never appear on OUTPUT.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://www.rescuetime.com/anapi. The node sends the api_key setting as a bearer token in the Authorization header.

RescueTime documents the analytic data API as read only. The recommended authentication is a bearer token. format is json or csv.

Operations

analytic_data

Sends GET to /data. Query fields: perspective, resolution_time, restrict_begin, restrict_end, restrict_kind, format.

daily_summary

Sends GET to /daily_summary_feed. Query fields: format.

alerts_list

Sends GET to /alerts_feed. Query fields: format, op.

highlights_list

Sends GET to /highlights_feed. Query fields: format.

Input port: input

This port is required. Send one object. One RescueTime official API call. Delivered as the input object. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"analytic_data"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. listen/trigger/webhook_listen never open a socket. they return an error telling you to use a workflow message event. Example: 'analytic_data'.
Optional.
Allowed values: analytic_data', 'daily_summary', 'alerts_list', 'highlights_list.

perspective
Request field for operations that declare perspective as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

resolution_time
Request field for operations that declare resolution_time as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

restrict_begin
Request field for operations that declare restrict_begin as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

restrict_end
Request field for operations that declare restrict_end as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

restrict_kind
Request field for operations that declare restrict_kind as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

format
Request field for operations that declare format as a path, query, or JSON body key. Omitted/blank is dropped. Example: 'example-value'.
Optional.
Allowed values: text.

op
alerts_list alerts_feed op. Example: 'list'.
Optional.
Allowed values: status or list.

Output port: output

You receive one object on this port when the node finishes. result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. Example: 'ok'.
Optional.
Allowed values: ok.

http_status
Provider HTTP status code. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Optional.
Allowed values: an object.

Settings

Operation
Default official API call for this instance when input.operation is blank. Default: analytic_data. Example: analytic_data.
Required.
Default: analytic_data.
Allowed values: analytic_data, daily_summary, alerts_list, or highlights_list.

Api Key
Provider credential for auth.type=bearer (configKey api_key). Sent as Authorization: Bearer. REQUIRED secret. StudioQuack secret binding only; never put this on INPUT. Never logged. Example: 'redacted-token'.
Required.
Allowed values: a secret. Do not put this value on the input port.

Op
alerts_list / alerts_feed mode. Example: 'list'.
Optional.
Default: status.
Allowed values: status or list.

Timeout (seconds)
Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative becomes 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
