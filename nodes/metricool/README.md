METRICOOL

What this node is for

Use Metricool for REST API 2.0. Base https://app.metricool.com/api.

How it works

Header X-Mc-Auth = api_token. Query userId and blogId. The node sends api_token on the X-Mc-Auth
header. Calls go to https://app.metricool.com/api. Choose the operation in settings, or send
operation on the input to override it for one run. Fill the fields that operation needs. Secrets
stay in settings. Do not put them on the input.

Operations

post_schedule
The call is POST /v2/scheduler/posts. Required on this operation: text, providers. Query fields:
userId, blogId. Body fields: text, publicationDate, publication_date_time, timezone, providers,
draft, auto_publish, media_url.

analytics_get
The call is GET /v2/analytics/aggregation. Required on this operation: network, metric, from,
to. Query fields: network, metric, from, to, userId, blogId, timezone, subject, scope.

inbox_list
The call is GET /v2/inbox/conversations. Required on this operation: provider. Query fields:
provider, userId, blogId.

Input port: input

This port is required. Send one object. Per-operation fields. post_schedule needs text and
providers. analytics_get needs network, metric, from, to. inbox_list needs provider.
userId/blogId may come from settings. Do not put api_token here. Example:
{"operation":"inbox_list","provider":"instagram"}.

operation
Overrides settings operation when non-blank. Accepted values: post_schedule or analytics_get or
inbox_list.
Optional. Text. The stored default is post_schedule.
Allowed values: post_schedule or analytics_get or inbox_list.

text
Post text for post_schedule. Official text.
Optional. Text.
Allowed values: text, as described above.

providers
Networks to publish. Official providers. Example: ["twitter","instagram"].
Optional. A list.
Allowed values: a list, as described above.

publicationDate
ISO datetime for post_schedule. Official publicationDate.
Optional. Text.
Allowed values: text, as described above.

publication_date_time
Alternate datetime field accepted by the scheduler.
Optional. Text.
Allowed values: text, as described above.

timezone
Timezone for post_schedule / analytics_get. Example: Europe/Madrid.
Optional. Text.
Allowed values: text, as described above.

draft
post_schedule draft flag.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

auto_publish
post_schedule auto_publish.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

media_url
Single media URL for post_schedule.
Optional. Text.
Allowed values: text, as described above.

network
analytics_get network. Example: instagram.
Optional. Text.
Allowed values: text, as described above.

metric
analytics_get metric. Example: followers.
Optional. Text.
Allowed values: text, as described above.

from
analytics_get start date YYYY-MM-DD.
Optional. Text.
Allowed values: text, as described above.

to
analytics_get end date YYYY-MM-DD.
Optional. Text.
Allowed values: text, as described above.

subject
analytics_get subject.
Optional. Text.
Allowed values: text, as described above.

scope
analytics_get scope.
Optional. Text.
Allowed values: text, as described above.

provider
inbox_list provider. Example: instagram.
Optional. Text.
Allowed values: text, as described above.

userId
Metricool user id query. Also settings.
Optional. Text.
Allowed values: text, as described above.

blogId
Metricool blog/brand id query. Also settings.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data. A failed call raises
an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Secrets never included.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank.
Required. A choice. The stored default is analytics_get.
Allowed values: post_schedule, analytics_get, inbox_list.

API token
The stored name is api_token. Metricool userToken. Sent as X-Mc-Auth. Never log or place on
input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

User ID
The stored name is userId. Query userId on every call.
Required. Text.
Allowed values: text, as described above.

Blog ID
The stored name is blogId. Query blogId (brand) on every call.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
