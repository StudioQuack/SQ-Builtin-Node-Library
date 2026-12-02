Render

What this node is for

Render API via this node. Operations: service_get, service_list, deploy_trigger, deploy_get, env_get, env_set, listen. Env_set PUT /services/{serviceId}/env-vars body is a JSON array of {key,value} or {key,generateValue} (bodyMap $; Auth secret api_key is instance config only (never on INPUT, never logged). Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.render.com/v1. The node sends the api_key setting as a bearer token in the Authorization header.

Render documents a bearer API key on api.render.com. Updating environment variables replaces the variable list for that service.

Operations

service_get

Sends GET to /services/{serviceId}. Required input: serviceId.

service_list

Sends GET to /services. Query fields: limit, cursor, name, type, env, suspended.

deploy_trigger

Sends POST to /services/{serviceId}/deploys. Required input: serviceId. Body fields: clearCache, commitId, imageUrl.

deploy_get

Sends GET to /services/{serviceId}/deploys/{deployId}. Required input: serviceId, deployId.

env_get

Sends GET to /services/{serviceId}/env-vars. Required input: serviceId. Query fields: limit, cursor.

env_set

Sends PUT to /services/{serviceId}/env-vars. Required input: serviceId, envVars. Body fields: envVars. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Path params such as id match the operation list placeholders.

operation
Which official API call to run. Prefer the instance config operation select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: 'service_get'.
Optional.
Allowed values: service_get, service_list, deploy_trigger, deploy_get, env_get, env_set, or listen.

serviceId
Render service id (srv-…). Path for service_get, deploy_, env_. Example: srv-abc123.
Optional.
Allowed values: text.

deployId
Deploy id.
Optional.
Allowed values: text.

envVars
env_set whole-body JSON array for PUT /services/{serviceId}/env-vars. Each item is {key, value} or {key, generateValue:true}. PUT replaces ALL service env vars; omitted keys are deleted. Does not auto-deploy. call deploy_trigger after. Example: [{"key":"NODE_ENV","value":"production"}].
Optional.
Allowed values: a list.

key
This is inside envVars. Variable name. Example: DATABASE_URL.
Optional.
Allowed values: text.

value
This is inside envVars. Variable value. Omit when generateValue is true.
Optional.
Allowed values: text.

generateValue
This is inside envVars. When true Render generates a secret value.
Optional.
Allowed values: true or false.

limit
Page size for service_list and env_get. 1, 100. Example: 20.
Optional.
Allowed values: a number.

cursor
Pagination cursor from a previous service_list or env_get. Example: Y3Vyc29y.
Optional.
Allowed values: text.

clearCache
deploy_trigger. Default do_not_clear. Example: clear.
Optional.
Allowed values: clear or do_not_clear.

commitId
deploy_trigger optional git SHA to deploy. Example: a1b2c3d.
Optional.
Allowed values: text.

imageUrl
deploy_trigger optional image URL for image-backed services.
Optional.
Allowed values: text.

name
service_list name filter. Example: api.
Optional.
Allowed values: text.

type
service_list service type. Example: web_service.
Optional.
Allowed values: web_service, private_service, background_worker, static_site, or cron_job.

env
service_list runtime filter. Example: node.
Optional.
Allowed values: docker, elixir, go, node, python, ruby, rust, or image.

suspended
service_list. Example: not_suspended.
Optional.
Allowed values: suspended or not_suspended.

Output port: output

You receive one object on this port when the node finishes. Success {status:ok, http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Absent on failure.
Optional.
Allowed values: ok on HTTP 2xx.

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
Official API operation. Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: service_get.
Allowed values: service_get:Service Get, service_list:Service List, deploy_trigger:Deploy Trigger, deploy_get:Deploy Get, env_get:Env Get, env_set:Env Set, or listen:Listen (Incoming):listen.

Api Key
Render API key. Authorization: Bearer.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
