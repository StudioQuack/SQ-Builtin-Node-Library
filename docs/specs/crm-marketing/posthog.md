POSTHOG

What this node is for

Official PostHog Capture (POST /i/v0/e/) + Flags (/flags?v=2) + private REST
persons/insights. Default ingest https://us.i.posthog.com (EU:
https://eu.i.posthog.com). Customer owns the PostHog project.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Project API key as a query parameter named api_key.

The vendor address starts from {host}. Fill the braced name from the matching setting.
Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

event.capture
Custom event ingest. The node calls POST {host}/i/v0/e/. Text in braces is filled from
the setting or the input field with that name. Required: event and distinct_id. The body
also includes properties, timestamp, process_person_profile, and events when those
values are set.

identify.create
$identify + $set person properties. The node calls POST {host}/i/v0/e/. Text in braces
is filled from the setting or the input field with that name. Required: distinct_id and
set. The body also includes timestamp, event, and properties when those values are set.
The node always sends event to $identify. Placement: set is placed at properties.$set.

alias.create
$create_alias merge distinct IDs. The node calls POST {host}/i/v0/e/. Text in braces is
filled from the setting or the input field with that name. Required: distinct_id and
alias. The body also includes event and properties when those values are set. The node
always sends event to $create_alias. Placement: alias is placed at properties.alias.

track.page
$pageview. The node calls POST {host}/i/v0/e/. Text in braces is filled from the setting
or the input field with that name. Required: distinct_id. The body also includes
current_url, session_id, properties, and event when those values are set. The node
always sends event to $pageview. Placement: current_url is placed at
properties.$current_url and session_id is placed at properties.$session_id.

track.screen
$screen. The node calls POST {host}/i/v0/e/. Text in braces is filled from the setting
or the input field with that name. Required: distinct_id and screen_name. The body also
includes properties and event when those values are set. The node always sends event to
$screen. Placement: screen_name is placed at properties.$screen_name.

person.get
Lookup by distinct_id and email. The node calls GET
{host}/api/projects/{project_id}/persons/. Text in braces is filled from the setting or
the input field with that name. Required: project_id. The query string includes
distinct_id, email, and limit. Every call also sends Authorization set to Bearer
{personal_api_key}.

insight.get
Saved insight definition + last result. The node calls GET
{host}/api/projects/{project_id}/insights/{insight_id}/. Text in braces is filled from
the setting or the input field with that name. Required: project_id and insight_id.
Every call also sends Authorization set to Bearer {personal_api_key}.

featureFlag.isEnabled
Evaluate flags for a distinct_id. The node calls POST {host}/flags?v=2. Text in braces
is filled from the setting or the input field with that name. Required: distinct_id. The
body also includes flag_key, groups, and person_properties when those values are set.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets (api_key, personal_api_key) here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: event.capture, identify.create, alias.create, track.page, track.screen,
person.get, insight.get, and featureFlag.isEnabled. Default is event.capture.

event
Event name for event.capture. For identify.create use $identify; alias.create
$create_alias; track.page $pageview; track.screen $screen. Required for event.capture.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

distinct_id
Person distinct id (max 200 chars). Required for capture/flags. Do not log emails stored
as distinct_id. Required for event.capture, identify.create, alias.create, track.page,
track.screen, and featureFlag.isEnabled.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Event properties. Do not put the project token here. Used when the operation is
event.capture, identify.create, alias.create, track.page, and track.screen.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

timestamp
ISO 8601 event time. Used when the operation is event.capture and identify.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

process_person_profile
Maps to $process_person_profile (anonymous = false). Used when the operation is
event.capture.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

events
Batch payload for capture; each item {event, distinct_id, properties?, timestamp?}.
Whole body must be < 20 MB. Used when the operation is event.capture.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

set
identify.create person properties (official properties.$set). Required for
identify.create. On identify.create the node places it at properties.$set.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

alias
alias.create canonical distinct_id. Canonical distinct_id (properties.alias). Required
for alias.create. On alias.create the node places it at properties.alias.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

current_url
track.page $current_url. Used when the operation is track.page. On track.page the node
places it at properties.$current_url.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

session_id
track.page $session_id. $session_id (needed for web analytics completeness). Used when
the operation is track.page. On track.page the node places it at properties.$session_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

screen_name
track.screen $screen_name. Required for track.screen. On track.screen the node places it
at properties.$screen_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
person.get query email=. PII, minimize. Used when the operation is person.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
person.get page size. Used when the operation is person.get.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

insight_id
insight.get path id. Required for insight.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

flag_key
featureFlag.isEnabled: if set, interpret that flag; else full flags map. Used when the
operation is featureFlag.isEnabled.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

groups
featureFlag.isEnabled group-flag evaluation. Group-flag evaluation (group_type to group
id). Used when the operation is featureFlag.isEnabled.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

person_properties
featureFlag.isEnabled person property overrides. Used when the operation is
featureFlag.isEnabled.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

project_id
Overrides config project_id for private REST paths. Required for person.get and
insight.get.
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
Allowed values: event.capture, identify.create, alias.create, track.page, track.screen,
person.get, insight.get, and featureFlag.isEnabled. Default is event.capture.

Host
Instance origin interpolated as baseUrl. US ingest https://us.i.posthog.com; EU ingest
https://eu.i.posthog.com; app hosts https://us.posthog.com and https://eu.posthog.com
for person.get and insight.get; self-host the operator URL (no trailing slash).
Required. The value is text.
Allowed values: text. Default is https://us.i.posthog.com.

Project API key
Stored as api_key. PostHog project token. Sent as query api_key. Official capture also
accepts JSON body api_key. Do not put it on the input. Project settings on the PostHog
app host. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Personal API key
Stored as personal_api_key. Personal API key for private REST (person.get and
insight.get). Sent as Authorization: Bearer on those operations. Never on INPUT. This is
a secret.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Project id
Stored as project_id. Numeric project id for person.get and insight.get path
/api/projects/{project_id}/.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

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
