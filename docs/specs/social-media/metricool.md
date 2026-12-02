Metricool

What this node is for

Metricool REST API 2.0. Official Metricool API 2.0 via the engine. Base https://app.metricool.com/api.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_token is sent in the X-Mc-Auth header. The service address starts at https://app.metricool.com/api. Header X-Mc-Auth = api_token. Query userId and blogId. Advanced/Custom plan required.

The calls you can run

post_schedule
Post schedule. Method POST. Path /v2/scheduler/posts. The call requires text and providers. Query fields: userId and blogId. Body fields: text, publicationDate, publication_date_time, timezone, providers, draft, auto_publish, and media_url.

analytics_get
Analytics get. Method GET. Path /v2/analytics/aggregation. The call requires network, metric, from, and to. Query fields: network, metric, from, to, userId, blogId, timezone, subject, and scope.

inbox_list
Inbox list. Method GET. Path /v2/inbox/conversations. The call requires provider. Query fields: provider, userId, and blogId.

Input port: input

This port is required. Send one object. Per-operation fields. post_schedule needs text and providers. analytics_get needs network, metric, from, to. inbox_list needs provider. userId/blogId may come from config. Do not put api_token here. Example: {"operation":"inbox_list","provider":"instagram"}.

operation
When this is not empty, it overrides the setting. Accepted values: post_schedule, analytics_get, inbox_list.
Optional.
Allowed values: post_schedule, analytics_get, or inbox_list. Default is post_schedule.

text
Post text for post_schedule. Official text.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

providers
Networks to publish. Official providers. Example: ["twitter","instagram"].
Optional.
Allowed values: a list. Default is an empty list.

publicationDate
ISO datetime for post_schedule. Official publicationDate.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

publication_date_time
Alternate datetime field accepted by the scheduler.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

timezone
Timezone for post_schedule / analytics_get. Example: Europe/Madrid.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

draft
Post_schedule draft flag.
Optional.
Allowed values: yes or no. Default is no.

auto_publish
Post_schedule auto_publish.
Optional.
Allowed values: yes or no. Default is no.

media_url
Single media URL for post_schedule.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

network
Analytics_get network. Example: instagram.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

metric
Analytics_get metric. Example: followers.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

from
Analytics_get start date YYYY-MM-DD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

to
Analytics_get end date YYYY-MM-DD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

subject
Analytics_get subject.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

scope
Analytics_get scope.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

provider
Inbox_list provider. Example: instagram.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

userId
Metricool user id query. Also config.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

blogId
Metricool blog/brand id query. Also config.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON. Secrets never included.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank.
Required.
Allowed values: post_schedule, analytics_get, or inbox_list. Default is analytics_get.

API token
Metricool userToken. Sent as X-Mc-Auth. Never log or place on INPUT.
Required.
Allowed values: the secret value.

User ID
Query userId on every call.
Required.
Allowed values: any text.

Blog ID
Query blogId (brand) on every call.
Required.
Allowed values: any text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
