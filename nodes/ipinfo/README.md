IPINFO

What this node is for

This node looks up one IP address, the caller's address, or a batch of addresses with ipinfo. Bearer token (docs also show ?token= and Basic -u $TOKEN:).

How it works

The node calls https://api.ipinfo.io. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

lookup
Sends GET https://api.ipinfo.io/lookup/{ip}. You must send ip.

lite
Sends GET https://api.ipinfo.io/lite/{ip}. You must send ip.

me
Sends GET https://api.ipinfo.io/lite/me. No input field is required beyond the settings.

batch
Sends POST https://api.ipinfo.io/batch. You must send ips.

lookup_legacy
Sends GET https://api.ipinfo.io/{ip}/json. You must send ip.

Input port: input

This port is required. Send one object. One ipinfo request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"lookup"}.

operation
Which official HTTP operation to run. EXACT values: lookup or lite or me or batch or lookup_legacy. lookup = Core GET /lookup/{ip}. lite = free GET /lite/{ip}. me = GET /lite/me. lookup_legacy is deprecated (https://ipinfo.io/{ip}/json). Default: instance operation. Example: 'lite'.
Optional. Text.
Allowed values: lookup, lite, me, batch, or lookup_legacy.

ip
IPv4 or IPv6 for lookup / lite / lookup_legacy. Example: 8.8.8.8. me uses the caller address (no ip).
Optional. Text. Required when you run lookup, lite, or lookup_legacy.
Allowed values: Text this field accepts. Leave it empty to omit it.

ips
batch POST /batch whole-body JSON array of IPs (or /ip/field paths). Wired via bodyMap "$" so the list is the request body. Example: ["8.8.8.8","1.1.1.1"]. On batch, the node writes it to the entire request body.
Optional. List. Required when you run batch.
Allowed values: A list. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: lookup, lite, me, batch, lookup_legacy. lookup = IPinfo Core (paid). lite = IPinfo Lite (unlimited). lookup_legacy is deprecated.
Required. Choice. Default is lookup.
Allowed values: lookup, lite, me, batch, or lookup_legacy.

Token
IPinfo token (https://ipinfo.io/signup). the connector auth type bearer (Authorization: Bearer). Docs also accept ?token= and Basic -u $TOKEN:. Never log, never put on input. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Optional. Number. Default is 20.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
