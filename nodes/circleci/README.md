CIRCLECI

What this node is for

CircleCI API v2 via this node. Docs: https://circleci.com/docs/api/v2/index.html.

How it works

Calls go to https://circleci.com/api/v2. The node sends the header Circle-Token set to the token setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

pipeline_get
GET /pipeline/{pipeline_id}. Requires pipeline_id.

pipeline_list
GET /project/{project_slug}/pipeline. Requires project_slug. Query fields: page-token.

pipeline_trigger
POST /project/{project_slug}/pipeline. Requires project_slug. Also sends branch, tag, and parameters.

pipeline_run
POST /project/{project_slug}/pipeline/run. Requires project_slug. Also sends definition_id, config, checkout, and parameters.

workflow_cancel
POST /workflow/{id}/cancel. Requires id.

job_get
GET /project/{project_slug}/job/{job_number}. Requires project_slug and job_number.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. EXACT values: pipeline_get, pipeline_list, pipeline_trigger, pipeline_run, workflow_cancel, job_get, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

project_slug
vcs-slug/org/repo e.g. gh/org/repo.
Optional on the form. Required for pipeline_list, pipeline_trigger, pipeline_run, and job_get.
Allowed values: text.

pipeline_id
Pipeline UUID.
Optional on the form. Required for pipeline_get.
Allowed values: text.

job_number
Job number.
Optional on the form. Required for job_get.
Allowed values: text.

definition_id
Pipeline definition id for pipeline_run (Project Settings to Pipelines). Sent in the JSON body of POST /project/{project_slug}/pipeline/run. https://circleci.com/docs/api/v2/index.htmltag/Pipeline/operation/triggerPipelineRun
Optional.
Also sent on pipeline_run.
Allowed values: text.

page-token
Query-string parameter page-token for operation: pipeline_list.
Optional.
Also sent on pipeline_list.
Allowed values: text.

branch
branch goes in the request body for pipeline_trigger.
Optional.
Also sent on pipeline_trigger.
Allowed values: text.

tag
tag goes in the request body for pipeline_trigger.
Optional.
Also sent on pipeline_trigger.
Allowed values: text.

parameters
parameters goes in the request body for pipeline_trigger, pipeline_run.
Optional.
Also sent on pipeline_trigger and pipeline_run.
Allowed values: an object.

config
config goes in the request body for pipeline_run.
Optional.
Also sent on pipeline_run.
Allowed values: an object.

checkout
checkout goes in the request body for pipeline_run.
Optional.
Also sent on pipeline_run.
Allowed values: text.

id
URL path parameter id for operation: workflow_cancel. Required by: workflow_cancel.
Optional on the form. Required for workflow_cancel.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. EXACT: pipeline_get, pipeline_list, pipeline_trigger, pipeline_run, workflow_cancel, job_get, listen. pipeline_run is the current Cloud trigger; pipeline_trigger remains for CircleCI Server.
Required.
Default: pipeline_get.
Allowed values: pipeline_get:Pipeline Get, pipeline_list:Pipeline List, pipeline_trigger:Pipeline Trigger, pipeline_run:Pipeline Run, workflow_cancel:Workflow Cancel, job_get:Job Get, listen:Listen (Incoming):listen.

Token
CircleCI personal API token. Header Circle-Token. Never logged.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
