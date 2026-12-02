DATADOG

What this node is for
Docs: https://docs.datadoghq.com/api/latest/. Host https://api.{site} (config site, default
datadoghq.com). Datadog HTTP API.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is filled from your
settings. The pattern is https://api.site. The node sends Api Key in the DD-API-KEY header.
Every call also sends DD-APPLICATION-KEY set to {app_key}. A successful call returns status ok,
the HTTP status, and the provider body in data. Listen or trigger operations wait for an
incoming event instead of calling out. Incoming events must include the shared secret in the
x-webhook-token header.

Operations

metric_submit
The node sends POST /api/v2/series. Required: series.

event_post
The node sends POST /api/v1/events. Required: title, text.

monitor_get
The node sends GET /api/v1/monitor/monitor_id. Required: monitor_id.

monitor_list
The node sends GET /api/v1/monitor. No extra field is required.

monitor_mute
The node sends POST /api/v1/monitor/monitor_id/mute. Required: monitor_id.

downtime_schedule
The node sends POST /api/v2/downtime. No extra field is required.

incident_create
The node sends POST /api/v2/incidents. No extra field is required.

incident_get
The node sends GET /api/v2/incidents/incident_id. Required: incident_id.

log_search
The node sends POST /api/v2/logs/events/search. No extra field is required.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official Datadog call to run. Accepted values: metric_submit, event_post, monitor_get,
monitor_list, monitor_mute, downtime_schedule, incident_create, incident_get, log_search,
listen. monitor_mute is deprecated; prefer downtime_schedule. Example: event_post.
Optional. Text.
Allowed values: metric_submit (Metric Submit), event_post (Event Post), monitor_get (Monitor
Get), monitor_list (Monitor List), monitor_mute (Monitor Mute), downtime_schedule (Downtime
Schedule), incident_create (Incident Create), incident_get (Incident Get), log_search (Log
Search), listen (Listen (Incoming)).

monitor_id
Monitor id. Path for monitor_get / monitor_mute. downtime_schedule: nests as
data.attributes.monitor_identifier.monitor_id (alternative to monitor_tags). Example: 123456.
Required for monitor_get, monitor_mute. If you set this, it overrides the setting with the same
name.
Optional. Text.

incident_id
Incident UUID for incident_get path. Example: 00000000-0000-0000-0000-000000000000. Required for
incident_get. If you set this, it overrides the setting with the same name.
Optional. Text.

series
metric_submit official v2 body series: list of {metric, type, points[[ts,value]], tags,
resources}. Docs: https://docs.datadoghq.com/api/latest/metrics/ Example:
[{"metric":"app.latency","type":3,"points":[[1710000000,12]]}]. Required for metric_submit. If
you set this, it overrides the setting with the same name.
Optional. A list.

title
event_post: event title (required). incident_create: data.attributes.title (required). Example:
Checkout 5xx spike. Required for event_post. If you set this, it overrides the setting with the
same name.
Optional. Text.

text
event_post body text (required). Event message body. Example: p95 latency 2.4s. Required for
event_post. If you set this, it overrides the setting with the same name.
Optional. Text.

tags
event_post body tags (comma-separated or JSON array). monitor_list query tags. Example:
env:prod,service:checkout. Used by event_post, monitor_list. If you set this, it overrides the
setting with the same name.
Optional. Text.

alert_type
event_post body alert_type. Accepted values: error, warning, info, success, user_update,
recommendation, snapshot. Example: error. Used by event_post. If you set this, it overrides the
setting with the same name.
Optional. Text.

name
monitor_list query name filter (substring). Example: checkout latency. Used by monitor_list. If
you set this, it overrides the setting with the same name.
Optional. Text.

page
monitor_list query page (0-based). log_search: page object or cursor size via body. Example: 0.
Used by monitor_list, log_search. If you set this, it overrides the setting with the same name.
Optional. A number.

page_size
monitor_list query page_size (from 1 to 100). Example: 20. Used by monitor_list. If you set
this, it overrides the setting with the same name.
Optional. A number.

data
JSON:API data envelope escape hatch for downtime_schedule and incident_create. Used by
downtime_schedule, incident_create. If you set this, it overrides the setting with the same
name.
Optional. An object.

filter
Log search filter envelope escape hatch for log_search. Used by log_search. If you set this, it
overrides the setting with the same name.
Optional. An object.

sort
log_search body sort. Example: -timestamp. Used by log_search. If you set this, it overrides the
setting with the same name.
Optional. Text.

date_happened
event_post body date_happened: POSIX seconds. Defaults to now. Example: 1710000000. Used by
event_post. If you set this, it overrides the setting with the same name.
Optional. A number.

priority
event_post body priority. Accepted values: normal, low. Example: normal. Used by event_post. If
you set this, it overrides the setting with the same name.
Optional. Text.

host
event_post body host associated with the event. Example: i-0abc. Used by event_post. If you set
this, it overrides the setting with the same name.
Optional. Text.

aggregation_key
event_post body aggregation_key to group events. Max 100 chars. Used by event_post. If you set
this, it overrides the setting with the same name.
Optional. Text.

source_type_name
event_post body source_type_name. Example: my_apps. Used by event_post. If you set this, it
overrides the setting with the same name.
Optional. Text.

type
JSON:API resource type nested at data.type. downtime_schedule: downtime. incident_create:
incidents. Example: downtime. Used by downtime_schedule, incident_create. If you set this, it
overrides the setting with the same name.
Optional. Text.

scope
downtime_schedule required data.attributes.scope (monitor search syntax). Example: env:prod.
Used by downtime_schedule. If you set this, it overrides the setting with the same name.
Optional. Text.

message
downtime_schedule data.attributes.message (supports @handles). Example: overnight deploy. Used
by downtime_schedule. If you set this, it overrides the setting with the same name.
Optional. Text.

monitor_tags
downtime_schedule data.attributes.monitor_identifier.monitor_tags. Use ["any"] to mute all
monitors in scope. Example: ["any"]. Used by downtime_schedule. If you set this, it overrides
the setting with the same name.
Optional. A list.

display_timezone
downtime_schedule data.attributes.display_timezone (IANA). Example: America/New_York. Used by
downtime_schedule. If you set this, it overrides the setting with the same name.
Optional. Text.

mute_first_recovery_notification
downtime_schedule data.attributes.mute_first_recovery_notification. Example: true. Used by
downtime_schedule. If you set this, it overrides the setting with the same name.
Optional. Yes or no.

notify_end_states
downtime_schedule data.attributes.notify_end_states. Accepted values: alert, warn, no data.
Example: ["alert","warn"]. Used by downtime_schedule. If you set this, it overrides the setting
with the same name.
Optional. A list.

notify_end_types
downtime_schedule data.attributes.notify_end_types. Accepted values: expired, canceled. Example:
["expired"]. Used by downtime_schedule. If you set this, it overrides the setting with the same
name.
Optional. A list.

start
downtime_schedule one-time schedule.start (ISO-8601 with UTC offset +00:00). Example:
2026-11-01T00:00:00+00:00. Used by downtime_schedule. If you set this, it overrides the setting
with the same name.
Optional. Text.

end
downtime_schedule one-time schedule.end (ISO-8601 +00:00). monitor_mute body end is POSIX
seconds. Example: 2026-11-01T06:00:00+00:00. Used by monitor_mute, downtime_schedule. If you set
this, it overrides the setting with the same name.
Optional. Text.

timezone
downtime_schedule schedule.timezone for recurring downtimes (IANA). Example: Europe/Berlin. Used
by downtime_schedule. If you set this, it overrides the setting with the same name.
Optional. Text.

recurrences
downtime_schedule schedule.recurrences: [{start, duration, rrule}]. duration like 24h; rrule
e.g. FREQ=WEEKLY;BYDAY=SA,SU. Used by downtime_schedule. If you set this, it overrides the
setting with the same name.
Optional. A list.

customer_impacted
incident_create required data.attributes.customer_impacted. If true, set customer_impact_scope.
Example: false. Used by incident_create. If you set this, it overrides the setting with the same
name.
Optional. Yes or no.

customer_impact_scope
incident_create data.attributes.customer_impact_scope. Required when customer_impacted is true.
Used by incident_create. If you set this, it overrides the setting with the same name.
Optional. Text.

fields
incident_create data.attributes.fields: map of field name becomes {type, value}. Types:
dropdown, textbox, multiselect, textarray, metrictag, autocomplete. Used by incident_create. If
you set this, it overrides the setting with the same name.
Optional. An object.

incident_type_uuid
incident_create data.attributes.incident_type_uuid. Default type used when empty. Used by
incident_create. If you set this, it overrides the setting with the same name.
Optional. Text.

initial_cells
incident_create data.attributes.initial_cells (markdown timeline cells). Used by
incident_create. If you set this, it overrides the setting with the same name.
Optional. A list.

is_test
incident_create data.attributes.is_test. Example: false. Used by incident_create. If you set
this, it overrides the setting with the same name.
Optional. Yes or no.

notification_handles
incident_create data.attributes.notification_handles: [{handle, display_name}]. Used by
incident_create. If you set this, it overrides the setting with the same name.
Optional. A list.

commander_user_id
incident_create data.relationships.commander_user.data.id (Datadog user id). Used by
incident_create. If you set this, it overrides the setting with the same name.
Optional. Text.

query
log_search filter.query. Datadog log query syntax. Example: service:api status:error. Used by
log_search. If you set this, it overrides the setting with the same name.
Optional. Text.

from
log_search filter.from. ISO-8601 or now-15m. Example: now-1h. Used by log_search. If you set
this, it overrides the setting with the same name.
Optional. Text.

to
log_search filter.to. ISO-8601 or now. Example: now. Used by log_search. If you set this, it
overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: metric_submit, event_post, monitor_get, monitor_list,
monitor_mute, downtime_schedule, incident_create, incident_get, log_search, listen. monitor_mute
is deprecated (prefer downtime_schedule / v2 downtimes).
Required. A choice.
Allowed values: metric_submit (Metric Submit), event_post (Event Post), monitor_get (Monitor
Get), monitor_list (Monitor List), monitor_mute (Monitor Mute), downtime_schedule (Downtime
Schedule), incident_create (Incident Create), incident_get (Incident Get), log_search (Log
Search), listen (Listen (Incoming)).
Default: metric_submit.

Api Key
Datadog API key (DD-API-KEY). Never logged. Store this as a secret. Do not send it on the input.
Required. A secret.

Application Key
Datadog application key (DD-APPLICATION-KEY). Sent via extraHeaders when set; omitted if blank.
Required for most read/management endpoints. Never logged. Store this as a secret. Do not send
it on the input.
Optional. A secret.
Shown when the operation is one of: metric_submit, event_post, monitor_get, monitor_list,
monitor_mute, downtime_schedule, incident_create, incident_get, log_search.

Site
Datadog site host suffix interpolated as https://api.{site}. US: datadoghq.com. EU:
datadoghq.eu. Also us3.datadoghq.com, us5.datadoghq.com, ap1.datadoghq.com, datadoghq.eu.
Optional. Text.
Default: datadoghq.com.
Shown when the operation is one of: metric_submit, event_post, monitor_get, monitor_list,
monitor_mute, downtime_schedule, incident_create, incident_get, log_search.

Series
metric_submit official v2 body series: list of {metric, type, points[[ts,value]], tags,
resources}. Docs: https://docs.datadoghq.com/api/latest/metrics/ Example:
[{"metric":"app.latency","type":3,"points":[[1710000000,12]]}]. The input value overrides this
when both are set.
Optional. A list.
Shown when the operation is metric_submit.

Tags
event_post body tags (comma-separated or JSON array). monitor_list query tags. Example:
env:prod,service:checkout. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: event_post, monitor_list.

Source Type Name
event_post body source_type_name. Example: my_apps. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is event_post.

Aggregation Key
event_post body aggregation_key to group events. Max 100 chars. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is event_post.

Priority
event_post body priority. Accepted values: normal, low. Example: normal. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is event_post.

Title
event_post: event title (required). incident_create: data.attributes.title (required). Example:
Checkout 5xx spike. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: event_post, incident_create.

Host
event_post body host associated with the event. Example: i-0abc. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is event_post.

Date Happened
event_post body date_happened: POSIX seconds. Defaults to now. Example: 1710000000. The input
value overrides this when both are set.
Optional. A number.
Shown when the operation is event_post.

Alert Type
event_post body alert_type. Accepted values: error, warning, info, success, user_update,
recommendation, snapshot. Example: error. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is event_post.

Text
event_post body text (required). Event message body. Example: p95 latency 2.4s. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is event_post.

Monitor ID
Monitor id. Path for monitor_get / monitor_mute. downtime_schedule: nests as
data.attributes.monitor_identifier.monitor_id (alternative to monitor_tags). Example: 123456.
The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: monitor_get, monitor_mute, downtime_schedule.

Page
monitor_list query page (0-based). log_search: page object or cursor size via body. Example: 0.
The input value overrides this when both are set.
Optional. A number.
Shown when the operation is one of: monitor_list, log_search.

Name
monitor_list query name filter (substring). Example: checkout latency. The input value overrides
this when both are set.
Optional. Text.
Shown when the operation is monitor_list.

Page Size
monitor_list query page_size (from 1 to 100). Example: 20. The input value overrides this when
both are set.
Optional. A number.
Shown when the operation is monitor_list.

End
downtime_schedule one-time schedule.end (ISO-8601 +00:00). monitor_mute body end is POSIX
seconds. Example: 2026-11-01T06:00:00+00:00. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: monitor_mute, downtime_schedule.

Monitor Tags
downtime_schedule data.attributes.monitor_identifier.monitor_tags. Use ["any"] to mute all
monitors in scope. Example: ["any"]. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is downtime_schedule.

Message
downtime_schedule data.attributes.message (supports @handles). Example: overnight deploy. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is downtime_schedule.

Display Timezone
downtime_schedule data.attributes.display_timezone (IANA). Example: America/New_York. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is downtime_schedule.

Timezone
downtime_schedule schedule.timezone for recurring downtimes (IANA). Example: Europe/Berlin. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is downtime_schedule.

Scope
downtime_schedule required data.attributes.scope (monitor search syntax). Example: env:prod. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is downtime_schedule.

Recurrences
downtime_schedule schedule.recurrences: [{start, duration, rrule}]. duration like 24h; rrule
e.g. FREQ=WEEKLY;BYDAY=SA,SU. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is downtime_schedule.

Notify End Types
downtime_schedule data.attributes.notify_end_types. Accepted values: expired, canceled. Example:
["expired"]. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is downtime_schedule.

Start
downtime_schedule one-time schedule.start (ISO-8601 with UTC offset +00:00). Example:
2026-11-01T00:00:00+00:00. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is downtime_schedule.

Notify End States
downtime_schedule data.attributes.notify_end_states. Accepted values: alert, warn, no data.
Example: ["alert","warn"]. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is downtime_schedule.

Data
JSON:API data envelope escape hatch for downtime_schedule and incident_create. The input value
overrides this when both are set.
Optional. An object.
Shown when the operation is one of: downtime_schedule, incident_create.

Mute First Recovery Notification
downtime_schedule data.attributes.mute_first_recovery_notification. Example: true. The input
value overrides this when both are set.
Optional. Yes or no.
Shown when the operation is downtime_schedule.

Type
JSON:API resource type nested at data.type. downtime_schedule: downtime. incident_create:
incidents. Example: downtime. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: downtime_schedule, incident_create.

Notification Handles
incident_create data.attributes.notification_handles: [{handle, display_name}]. The input value
overrides this when both are set.
Optional. A list.
Shown when the operation is incident_create.

Incident Type Uuid
incident_create data.attributes.incident_type_uuid. Default type used when empty. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is incident_create.

Customer Impacted
incident_create required data.attributes.customer_impacted. If true, set customer_impact_scope.
Example: false. The input value overrides this when both are set.
Optional. Yes or no.
Shown when the operation is incident_create.

Customer Impact Scope
incident_create data.attributes.customer_impact_scope. Required when customer_impacted is true.
The input value overrides this when both are set.
Optional. Text.
Shown when the operation is incident_create.

Initial Cells
incident_create data.attributes.initial_cells (markdown timeline cells). The input value
overrides this when both are set.
Optional. A list.
Shown when the operation is incident_create.

Is Test
incident_create data.attributes.is_test. Example: false. The input value overrides this when
both are set.
Optional. Yes or no.
Shown when the operation is incident_create.

Commander User ID
incident_create data.relationships.commander_user.data.id (Datadog user id). The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is incident_create.

Fields
incident_create data.attributes.fields: map of field name becomes {type, value}. Types:
dropdown, textbox, multiselect, textarray, metrictag, autocomplete. The input value overrides
this when both are set.
Optional. An object.
Shown when the operation is incident_create.

Incident ID
Incident UUID for incident_get path. Example: 00000000-0000-0000-0000-000000000000. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is incident_get.

Filter
Log search filter envelope escape hatch for log_search. The input value overrides this when both
are set.
Optional. An object.
Shown when the operation is log_search.

Sort
log_search body sort. Example: -timestamp. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is log_search.

to
log_search filter.to. ISO-8601 or now. Example: now. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is log_search.

From
log_search filter.from. ISO-8601 or now-15m. Example: now-1h. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is log_search.

Query
log_search filter.query. Datadog log query syntax. Example: service:api status:error. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is log_search.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine stateful budget (~300s).
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

Webhook Auth Header Secret
Provider webhook secret verified in constant time against inbound header X-Webhook-Token. Never
logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is listen.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: X-Webhook-Token).
Optional. Text.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
