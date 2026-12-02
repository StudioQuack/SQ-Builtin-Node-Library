RSS

What this node is for

RSS 2.0 / Atom (RFC 4287) via this node. Read = HTTP GET of host+path (no scheme; baseUrl is listen = an inbound event (workflow message event. This node does not poll or open a socket). Honor feed copyright and robots.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. This call does not send an authorization header.

The RSS 2.0 specification says a feed is XML with a channel. The channel needs a title, a link, and a description. This node fetches the host and path you provide.

Operations

read

Sends GET to {host_and_path}. Required input: host_and_path.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One RSS request. Set operation plus the fields that operation requires. Delivered as the input object. Do not put secrets on this port. Example: {"operation":"read"}.

operation
Which operation to run. read fetches the feed. listen is workflow an inbound event. Example: 'read'.
Optional.
Allowed values: read or listen.

host_and_path
For read: host + path + query, no scheme. Example: feeds.bbci.co.uk/news/rss.xml.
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

Operation
Default operation when input.operation is blank. Example: 'read'.
Required.
Default: read.
Allowed values: read or listen.

Timeout Seconds
Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
