SearXNG

What this node is for

SearXNG official API via this node (the operation list). Operations: search. Official instance JSON API. JSON is off by default. You must point at an instance you are allowed to automate. Public instances typically forbid bots. No default public instance. Secrets stay in settings.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The node does not use an Authorization scheme. The api_key setting is applied in the path, the body, or the form, depending on the operation.

SearXNG returns 403 when the requested format is not enabled on that instance. JSON has to be turned on in the instance settings before a JSON result can come back.

Operations

search

Sends GET to {instance_host}/search?format=json. Required input: instance_host, q. Query fields: q, language, safesearch, categories, pageno.

Input port: input

This port is required. Send one object. One SearXNG request. Set operation plus the fields that operation requires. Delivered as the input object. Do not put secrets on this port. Example: {"operation":"search"}.

categories
Sent as path, query, or JSON body field categories for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

instance_host
Sent as path, query, or JSON body field instance_host for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

language
Sent as path, query, or JSON body field language for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

pageno
Sent as path, query, or JSON body field pageno for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

q
Sent as path, query, or JSON body field q for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

safesearch
Sent as path, query, or JSON body field safesearch for the selected operation. Omit when unused. Do not put secrets here.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object.

Settings

Instance Host
SearXNG host you operate or have permission to query (no scheme). Example: searx.example.com.
Required.
Allowed values: text.

Language
Default language code.
Optional.
Default: en.
Allowed values: text.

Safesearch
0 none, 1 moderate, 2 strict.
Optional.
Default: 0.
Allowed values: a number.

Timeout Seconds
Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
