CUSTOMER.IO

What this node is for

Official Customer.io App API v1 at https://api.customer.io/v1. App API key as Bearer
(CRM read: campaigns, profile attributes/segments). Track API (identify/events/segment
membership) is a different host and Basic auth, not this node.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the App API key on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{api_host}/v1. Fill the braced name from the
matching setting. Use HTTPS.

When a host or version setting is blank, api_host defaults to api.customer.io.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Operations

customer.get
Customer Get. The node calls GET
https://{api_host}/v1/customers/{identifier}/attributes. Text in braces is filled from
the setting or the input field with that name. Required: identifier.

customer.list
Customer List. The node calls GET https://{api_host}/v1/customers. Text in braces is
filled from the setting or the input field with that name. Required: email. The query
string includes email.

customer.search
Customer Search. The node calls POST https://{api_host}/v1/customers. Text in braces is
filled from the setting or the input field with that name. Required: filter. The query
string includes start and limit.

customer.segments
Customer Segments. The node calls GET
https://{api_host}/v1/customers/{identifier}/segments. Text in braces is filled from the
setting or the input field with that name. Required: identifier.

campaign.list
Confirm path in journeys-app.json at build (this research's OpenAPI download truncated).
Broadcast trigger (not a catalog verb) is POST /v1/api/campaigns/{id}/triggers. Do not
use the CLI UI route /v1/environments/{id}/campaigns. The node calls GET
https://{api_host}/v1/campaigns. Text in braces is filled from the setting or the input
field with that name.

campaign.get
One campaign. The node calls GET https://{api_host}/v1/campaigns/{campaign_id}. Text in
braces is filled from the setting or the input field with that name. Required:
campaign_id.

campaign.metrics
Campaign metrics. The node calls GET
https://{api_host}/v1/campaigns/{campaign_id}/metrics. Text in braces is filled from the
setting or the input field with that name. Required: campaign_id. The query string
includes period.

segment.list
Segment List. The node calls GET https://{api_host}/v1/segments. Text in braces is
filled from the setting or the input field with that name.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: customer.get (Customer Get), customer.list (Customer List),
customer.search (Customer Search), customer.segments (Customer Segments), campaign.list
(Campaign List), campaign.get (Campaign Get), campaign.metrics (Campaign Metrics),
segment.list (Segment List), trigger.listen (Listen (Incoming)). Default is
customer.get.

identifier
Person id, email, or cio_. for customer.get and customer.segments. Percent-encode + in
emails. Required for customer.get and customer.segments.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Required for customer.list (GET /customers). Lookup profiles matching this email. Encode
+ as %2B in the query string.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id for get/metrics. Required for campaign.get and campaign.metrics.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

period
Optional metrics period per current App spec. Used when the operation is
campaign.metrics.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter
Required for customer.search. Official audience filter object (and/or/not, segment,
attribute). POST /customers body.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

start
customer.search pagination token from prior response next. Used when the operation is
customer.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
customer.search query page size only (official max 1000). Ignored on customer.list (GET
by email has no limit param). Used when the operation is customer.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
Often empty 200 on Track writes.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Log ids only, bodies may contain PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: customer.get (Customer Get), customer.list (Customer List),
customer.search (Customer Search), customer.segments (Customer Segments), campaign.list
(Campaign List), campaign.get (Campaign Get), campaign.metrics (Campaign Metrics),
segment.list (Segment List), trigger.listen (Listen (Incoming)). Default is
campaign.list.

App API key
Stored as app_api_key. Customer.io App API key. Bearer on api.customer.io. Do not put it
on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Api Host
Stored as api_host. Customer.io App API host for your workspace region, interpolated
into https://{api_host}/v1. Example: api-eu.customer.io.
Optional. The value is one of the listed choices.
Allowed values: api.customer.io and api-eu.customer.io. Default is api.customer.io.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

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

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
