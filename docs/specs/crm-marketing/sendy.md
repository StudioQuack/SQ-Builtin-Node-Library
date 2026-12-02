SENDY

What this node is for

Official Sendy per-install HTTP POST API (7.1.4). Customer hosts Sendy and Amazon SES.
Minimize: send only the subscriber address and list id. api_key is never logged or
returned.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node does not send an authorization header for the API key. That value is placed
where each operation lists it, such as the path or the body.

The vendor address starts from {install_url}. Fill the braced name from the matching
setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Sendy documents form posts to the install you host. The vendor page currently describes
Sendy 7.1.8. This node follows the 7.1.4 operations it implements. The vendor
unsubscribe call accepts email, list, and boolean, and does not list an API key. This
node still sends the API key on unsubscribe. The vendor also documents list and brand
lookup. This node does not run those calls. Set boolean to the text true when you want a
plain true or a short error sentence.

Operations

subscriber.add
Add or update a subscriber. The node calls POST {install_url}/subscribe. Text in braces
is filled from the setting or the input field with that name. Required: email. The body
also includes api_key, list, name, country, ipaddress, referrer, gdpr, silent,
custom_fields, and boolean when those values are set. The body is form fields.

subscriber.unsubscribe
Unsubscribe. The node calls POST {install_url}/unsubscribe. Text in braces is filled
from the setting or the input field with that name. Required: email. The body also
includes api_key, list, and boolean when those values are set. The body is form fields.

subscriber.delete
Delete from a list. The node calls POST {install_url}/api/subscribers/delete.php. Text
in braces is filled from the setting or the input field with that name. Required: email.
The body also includes api_key and list_id when those values are set. The body is form
fields.

subscriber.status
Status string. The node calls POST
{install_url}/api/subscribers/subscription-status.php. Text in braces is filled from the
setting or the input field with that name. Required: email. The body also includes
api_key and list_id when those values are set. The body is form fields.

subscriber.count
Active count. The node calls POST
{install_url}/api/subscribers/active-subscriber-count.php. Text in braces is filled from
the setting or the input field with that name. The body also includes api_key and
list_id when those values are set. The body is form fields.

campaign.create
Draft, send, or schedule. The node calls POST {install_url}/api/campaigns/create.php.
Text in braces is filled from the setting or the input field with that name. Required:
from_name, from_email, reply_to, title, subject, and html_text. The body also includes
api_key, plain_text, list_ids, segment_ids, exclude_list_ids, exclude_segments_ids,
brand_id, query_string, track_opens, track_clicks, send_campaign, schedule_date_time,
and schedule_timezone when those values are set. The body is form fields.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets (api_key) here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: subscriber.add, subscriber.unsubscribe, subscriber.delete,
subscriber.status, subscriber.count, and campaign.create. Default is subscriber.add.

email
Subscriber email (PII). Required for subscriber operations except count. Required for
subscriber.add, subscriber.unsubscribe, subscriber.delete, and subscriber.status.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list
List id POST field for add/unsubscribe. List id (list POST field). POST list. Used when
the operation is subscriber.add and subscriber.unsubscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_id
List id for delete/status/count. POST list_id. Used when the operation is
subscriber.delete, subscriber.status, and subscriber.count.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Subscriber name. Used when the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

country
ISO 2-letter country. Used when the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ipaddress
Signup IP. Do not invent IPs. Used when the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

referrer
Signup URL. Used when the operation is subscriber.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

gdpr
Official gdpr=true for EU signup. Used when the operation is subscriber.add.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

silent
Bypass double opt-in (silent=true), operator responsibility. Used when the operation is
subscriber.add.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

custom_fields
subscriber.add extra fields object. Sent as JSON text on the form; prefer Sendy's named
custom field keys as documented by your list. Used when the operation is subscriber.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

boolean
Official Sendy form field named boolean. Set to true so subscribe/unsubscribe return a
boolean string instead of a sentence. Used when the operation is subscriber.add and
subscriber.unsubscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from_name
campaign.create from name. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from_email
campaign.create from email (SES-verified on the Sendy host). Required for
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reply_to
campaign.create reply-to. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
campaign.create title. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
campaign.create subject. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

html_text
campaign.create HTML body. Do not log. Required for campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

plain_text
campaign.create plain text. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_ids
Comma-separated list ids when send_campaign=1. Used when the operation is
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

segment_ids
Alternative to list_ids. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

exclude_list_ids
Lists to exclude. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

exclude_segments_ids
Official spelling for excluded segments. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

brand_id
Required when send_campaign is 0 (draft). Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

query_string
Analytics tags. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

track_opens
0 and 1 and 2 (anonymous). Used when the operation is campaign.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

track_clicks
0 and 1 and 2. Used when the operation is campaign.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

send_campaign
1 send now; default 0 draft. Used when the operation is campaign.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

schedule_date_time
e.g. June 15, 2021 6:05pm; minutes in 5 increments. Used when the operation is
campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

schedule_timezone
PHP timezone id. Used when the operation is campaign.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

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
Provider JSON. PII may be present, do not log bodies.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: subscriber.add, subscriber.unsubscribe, subscriber.delete,
subscriber.status, subscriber.count, and campaign.create. Default is subscriber.add.

Install URL
Stored as install_url. Origin of the customer Sendy install, used as the base address.
No trailing slash. HTTPS required in production. Example: https://sendy.example.com.
Required. The value is text.
Allowed values: text. Default is https://sendy.example.com.

API key
Stored as api_key. Sendy Settings, API key. Official auth is POST body api_key
(https://sendy.co/api). Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; 0 or less uses the
default timeout.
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
