PostHog

What this node is for

Official PostHog Capture (POST /i/v0/e/) + Flags (/flags?v=2) + private REST persons/insights. Default ingest https://us.i.posthog.com (EU: https://eu.i.posthog.com). Customer owns the PostHog project.

How it works

The node calls the host on the node settings. The secret stored as api_key is sent as a query parameter and stays on the node. Do not put it on the input. The default wait is 30 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. event.capture sends POST /i/v0/e/. Required fields: event, distinct_id. Body fields: event, distinct_id, properties, timestamp, process_person_profile, events. identify.create sends POST /i/v0/e/. Required fields: distinct_id, set. Body fields: distinct_id, set, timestamp, event, properties. alias.create sends POST /i/v0/e/. Required fields: distinct_id, alias. Body fields: distinct_id, alias, event, properties. track.page sends POST /i/v0/e/. Required fields: distinct_id. Body fields: distinct_id, current_url, session_id, properties, event. track.screen sends POST /i/v0/e/. Required fields: distinct_id, screen_name. Body fields: distinct_id, screen_name, properties, event. person.get sends GET /api/projects/{project_id}/persons/. Required fields: project_id. Query fields: distinct_id, email, limit. Extra headers: Authorization. insight.get sends GET /api/projects/{project_id}/insights/{insight_id}/. Required fields: project_id, insight_id. Extra headers: Authorization. featureFlag.isEnabled sends POST /flags?v=2. Required fields: distinct_id. Body fields: distinct_id, flag_key, groups, person_properties.

Input port: input

This port is required. Per-operation fields. Do not put secrets (api_key, personal_api_key) here. Example: {"operation":"event.capture"}.

operation

Overrides config operation when non-blank. EXACT: 'event.capture', 'identify.create', 'alias.create', 'track.page', 'track.screen', 'person.get', 'insight.get', 'featureFlag.isEnabled'.
Text. Optional. Default: event.capture.

event

Event name for event.capture. For identify.create use $identify; alias.create $create_alias; track.page $pageview; track.screen $screen.
Text. Optional. Required for event.capture.

distinct_id

Person distinct id (max 200 chars). Required for capture/flags. Do not log emails stored as distinct_id.
Text. Optional. Required for event.capture, identify.create, alias.create, track.page, track.screen, featureFlag.isEnabled.

properties

Event properties. Do not put the project token here.
Object. Optional. Used by event.capture, identify.create, alias.create, track.page, track.screen.

timestamp

ISO 8601 event time.
Text. Optional. Used by event.capture, identify.create.

process_person_profile

Maps to $process_person_profile (anonymous = false).
Boolean. Optional. Used by event.capture. Default: false.

events

Batch payload for capture; each item {event, distinct_id, properties?, timestamp?}. Whole body must be < 20 MB.
List. Optional. Used by event.capture.

set

identify.create person properties (official properties.$set).
Object. Optional. Required for identify.create.

alias

alias.create canonical distinct_id.
Text. Optional. Required for alias.create.

current_url

track.page $current_url.
Text. Optional. Used by track.page.

session_id

track.page $session_id.
Text. Optional. Used by track.page.

screen_name

track.screen $screen_name. Required for track.screen.
Text. Optional. Required for track.screen.

email

person.get query email=. PII, minimize.
Text. Optional. Used by person.get.

limit

person.get page size.
Number. Optional. Used by person.get. Default: 0.

insight_id

insight.get path id. Required for insight.get.
Text. Optional. Required for insight.get.

flag_key

featureFlag.isEnabled: if set, interpret that flag; else full flags map.
Text. Optional. Used by featureFlag.isEnabled.

groups

featureFlag.isEnabled group-flag evaluation.
Object. Optional. Used by featureFlag.isEnabled.

person_properties

featureFlag.isEnabled person property overrides.
Object. Optional. Used by featureFlag.isEnabled.

project_id

Overrides config project_id for private REST paths.
Text. Optional. Required for person.get, insight.get.

Output port: output

This port is required. Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream status code.
Number. Optional. Default: 0.

data

Provider JSON. PII may be present, do not log bodies.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: event.capture, identify.create, alias.create, track.page, track.screen, person.get, insight.get, featureFlag.isEnabled.
Stored as operation. Required. Choice. Default: event.capture. Allowed values: event.capture, identify.create, alias.create, track.page, track.screen, person.get, insight.get, featureFlag.isEnabled.

Host

Instance origin interpolated as this node baseUrl. US ingest https://us.i.posthog.com; EU ingest https://eu.i.posthog.com; app hosts https://us.posthog.com / https://eu.posthog.com for person.get / insight.get; self-host the operator URL (no trailing slash).
Stored as host. Required. Text. Default: https://us.i.posthog.com.

Project API key

PostHog project token (StudioQuack secret). Sent as query api_key. Official capture also accepts JSON body api_key. Never log or place on INPUT. Project settings on the PostHog app host.
Stored as api_key. Required. Secret.

Personal API key

Personal API key for private REST (person.get / insight.get). Sent as Authorization: Bearer on those operations. Never on INPUT.
Stored as personal_api_key. Optional. Secret.

Project id

Numeric project id for person.get / insight.get path /api/projects/{project_id}/….
Stored as project_id. Optional. Text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; <=0 uses api_spec default. Keep below the daemon invoke budget.
Stored as timeout_seconds. Optional. Number. Default: 30.

When the call fails

Success: status=ok, http_status, data (provider JSON). Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
