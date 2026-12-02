CUSTOMER.IO

What this node is for

Official Customer.io App API v1 at https://api.customer.io/v1. App API key as Bearer (CRM read: campaigns, profile attributes/segments).

How it works

Use it for Customer.io App API v1. campaigns, profiles (Bearer). Calls go to https://{api_host}/v1. A name in braces is filled from the setting with that name. The node sends an Authorization Bearer header using the app_api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

customer.get
GET /customers/{identifier}/attributes. Requires identifier.

customer.list
GET /customers. Requires email. Query fields: email.

customer.search
POST /customers. Requires filter. Query fields: start and limit.

customer.segments
GET /customers/{identifier}/segments. Requires identifier.

campaign.list
GET /campaigns.

campaign.get
GET /campaigns/{campaign_id}. Requires campaign_id.

campaign.metrics
GET /campaigns/{campaign_id}/metrics. Requires campaign_id. Query fields: period.

segment.list
GET /segments.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: customer.get, customer.list, customer.search, customer.segments, campaign.list, campaign.get, campaign.metrics, segment.list, trigger.listen. customer.list is GET by email only; use customer.search to page profiles.
Optional.
Allowed values: text.

identifier
Person id, email, or cio_… for customer.get / customer.segments. Percent-encode + in emails.
Optional on the form. Required for customer.get and customer.segments.
Allowed values: text.

email
Required for customer.list (GET /customers). Lookup profiles matching this email. Encode + as %2B in the query string.
Optional on the form. Required for customer.list.
Allowed values: text.

campaign_id
Campaign id for get/metrics.
Optional on the form. Required for campaign.get and campaign.metrics.
Allowed values: text.

period
Optional metrics period per current App spec.
Optional.
Also sent on campaign.metrics.
Allowed values: text.

filter
Required for customer.search. Official audience filter object (and/or/not, segment, attribute). POST /customers body.
Optional on the form. Required for customer.search.
Allowed values: an object.

start
customer.search pagination token from prior response next.
Optional.
Also sent on customer.search.
Allowed values: text.

limit
customer.search query page size only (official max 1000). Ignored on customer.list (GET by email has no limit param).
Optional.
Also sent on customer.search.
Allowed values: a number.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Log ids only. bodies may contain PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: customer.get, customer.list, customer.search, customer.segments, campaign.list, campaign.get, campaign.metrics, segment.list, trigger.listen.
Required.
Default: campaign.list.
Allowed values: customer.get:Customer Get, customer.list:Customer List, customer.search:Customer Search, customer.segments:Customer Segments, campaign.list:Campaign List, campaign.get:Campaign Get, campaign.metrics:Campaign Metrics, segment.list:Segment List, trigger.listen:Listen (Incoming):listen.

App API key
Customer.io App API key. Bearer on api.customer.io. Never log or place on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Api Host
Customer.io App API host for your workspace region, interpolated into https://{api_host}/v1. EXACT: api.customer.io (US, default), api-eu.customer.io (EU). Example: api-eu.customer.io.
Optional.
Default: api.customer.io.
Allowed values: api.customer.io, api-eu.customer.io.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
