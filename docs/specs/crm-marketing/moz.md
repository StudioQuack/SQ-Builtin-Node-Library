MOZ

What this node is for

Official Moz unified API (JSON-RPC 2.0, currently unversioned) at POST
https://api.moz.com/jsonrpc. Auth: header x-moz-token (api_token). Catalog HMAC
accessId+secretKey is legacy Links v1, has no HMAC and this node does not call
lsapi.seomoz.com.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API token on the x-moz-token header.

Calls go to https://api.moz.com.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

urlMetrics.get
Domain/page authority, spam score, link counts for 1+ URLs. The node calls POST
https://api.moz.com/jsonrpc. Required: params. The body also includes jsonrpc, id, and
method when those values are set. The node always sends jsonrpc to 2.0 and method to
data.site.metrics.fetch.multiple.

links.list
Inbound links to a target. The node calls POST https://api.moz.com/jsonrpc. Required:
params. The body also includes jsonrpc, id, and method when those values are set. The
node always sends jsonrpc to 2.0 and method to data.site.link.list.

anchorText.list
Anchor-text aggregates. The node calls POST https://api.moz.com/jsonrpc. Required:
params. The body also includes jsonrpc, id, and method when those values are set. The
node always sends jsonrpc to 2.0 and method to data.site.anchor-text.list.

topPages.list
Top pages on a domain. The node calls POST https://api.moz.com/jsonrpc. Required:
params. The body also includes jsonrpc, id, and method when those values are set. The
node always sends jsonrpc to 2.0 and method to data.site.top-page.list.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: urlMetrics.get, links.list, anchorText.list, and topPages.list. Default
is urlMetrics.get.

id
JSON-RPC request id. Example: 1. Used when the operation is urlMetrics.get, links.list,
anchorText.list, and topPages.list.
Optional. The value is a number.
Allowed values: a number. Default is 1.

params
JSON-RPC params object for the method (targets, date_range,.). Required for
urlMetrics.get, links.list, anchorText.list, and topPages.list.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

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
Allowed values: urlMetrics.get, links.list, anchorText.list, and topPages.list. Default
is urlMetrics.get.

API token
Stored as api_token. Moz API token. Header x-moz-token. Up to 5 per account. Never on
INPUT. HMAC accessId/secretKey is not sent.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
