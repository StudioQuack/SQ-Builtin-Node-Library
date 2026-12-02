Sendy

What this node is for

Official Sendy per-install HTTP POST API (7.1.4). Placeholder base. Set api_spec baseUrl / install_url to the customer origin (HTTPS, no trailing slash). Customer hosts Sendy and Amazon SES. Minimize: send only the subscriber address and list id. Api_key is never logged or returned.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {install_url}. The node does not use an Authorization scheme. The api_key setting is applied in the path, the body, or the form, depending on the operation.

Sendy documents form posts to your own Sendy installation. Success and failure come back as plain text, such as true or Invalid API key.

Operations

subscriber.add

Sends POST to /subscribe. Required input: email. Body fields: api_key, email, list, name, country, ipaddress, referrer, gdpr, silent, custom_fields, boolean. Body format: form.

subscriber.unsubscribe

Sends POST to /unsubscribe. Required input: email. Body fields: api_key, email, list, boolean. Body format: form.

subscriber.delete

Sends POST to /api/subscribers/delete.php. Required input: email. Body fields: api_key, email, list_id. Body format: form.

subscriber.status

Sends POST to /api/subscribers/subscription-status.php. Required input: email. Body fields: api_key, email, list_id. Body format: form.

subscriber.count

Sends POST to /api/subscribers/active-subscriber-count.php. Body fields: api_key, list_id. Body format: form.

campaign.create

Sends POST to /api/campaigns/create.php. Required input: from_name, from_email, reply_to, title, subject, html_text. Body fields: api_key, from_name, from_email, reply_to, title, subject, html_text, plain_text, list_ids, segment_ids, exclude_list_ids, exclude_segments_ids, brand_id, query_string, track_opens, track_clicks, send_campaign, schedule_date_time, schedule_timezone. Body format: form.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (api_key) here. Example: {"operation":"subscriber.add"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: subscriber.add, subscriber.unsubscribe, subscriber.delete, subscriber.status, subscriber.count, or campaign.create.

email
Subscriber email (PII). Required for subscriber. except count.
Optional.
Allowed values: text.

list
List id POST field for add/unsubscribe.
Optional.
Allowed values: text.

list_id
List id for delete/status/count.
Optional.
Allowed values: text.

name
Subscriber name.
Optional.
Allowed values: text.

country
ISO 2-letter country.
Optional.
Allowed values: text.

ipaddress
Signup IP. Do not invent IPs.
Optional.
Allowed values: text.

referrer
Signup URL.
Optional.
Allowed values: text.

gdpr
Official gdpr=true for EU signup.
Optional.
Allowed values: true or false.

silent
Bypass double opt-in (silent=true). operator responsibility.
Optional.
Allowed values: true or false.

custom_fields
subscriber.add extra fields object. Sent as JSON text on the form; prefer Sendy's named custom field keys as documented by your list.
Optional.
Allowed values: an object.

boolean
Official Sendy form field named boolean. Set to true so subscribe/unsubscribe return a boolean string instead of a sentence.
Optional.
Allowed values: text.

from_name
campaign.create from name.
Optional.
Allowed values: text.

from_email
campaign.create from email (SES-verified on the Sendy host).
Optional.
Allowed values: text.

reply_to
campaign.create reply-to.
Optional.
Allowed values: text.

title
campaign.create title.
Optional.
Allowed values: text.

subject
campaign.create subject.
Optional.
Allowed values: text.

html_text
campaign.create HTML body. Do not log.
Optional.
Allowed values: text.

plain_text
campaign.create plain text.
Optional.
Allowed values: text.

list_ids
Comma-separated list ids when send_campaign=1.
Optional.
Allowed values: text.

segment_ids
Alternative to list_ids.
Optional.
Allowed values: text.

exclude_list_ids
Lists to exclude.
Optional.
Allowed values: text.

exclude_segments_ids
Official spelling for excluded segments.
Optional.
Allowed values: text.

brand_id
Required when send_campaign is 0 (draft).
Optional.
Allowed values: text.

query_string
Analytics tags.
Optional.
Allowed values: text.

track_opens
0 / 1 / 2 (anonymous).
Optional.
Allowed values: a number.

track_clicks
0 / 1 / 2.
Optional.
Allowed values: a number.

send_campaign
1 send now; default 0 draft.
Optional.
Default: 0.
Allowed values: a number.

schedule_date_time
e.g. June 15, 2021 6:05pm; minutes in 5 increments.
Optional.
Allowed values: text.

schedule_timezone
PHP timezone id.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: subscriber.add.
Allowed values: subscriber.add, subscriber.unsubscribe, subscriber.delete, subscriber.status, subscriber.count, or campaign.create.

Install URL
Origin of the customer Sendy install, interpolated as api_spec baseUrl. No trailing slash. HTTPS required in production. Example:.
Required.
Allowed values: text.

API key
Sendy Settings becomes API key (StudioQuack secret). Official auth is POST body api_key ( Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
