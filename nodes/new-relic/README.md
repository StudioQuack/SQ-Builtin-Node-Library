New Relic

What this node is for
This node queries New Relic with NerdGraph, sends custom events, records a deploy marker, reads an alert policy and an incident, and can receive a New Relic webhook.

How it works
Most calls go to https://api.newrelic.com with your user API key in the API-Key header. Event ingest is different: it goes to https://insights-collector.newrelic.com and uses the license key. The keys stay on the node. Do not put them on the input.

Leave operation blank on the input to use the Operation setting.

The Data region setting is us or eu. US uses api.newrelic.com. EU uses api.eu.newrelic.com and the EU event collector. New Relic also has a Japan endpoint. This node does not accept it.

nrql_query sends POST /graphql. query is required. variables is optional. NerdGraph is for reading and configuring New Relic. It is not the ingest API. A query is GraphQL, for example a request that asks an account for NRQL results.

event_ingest sends POST /v1/accounts/{accountId}/events. accountId and events are required. The body is the events array itself. Each object needs eventType. That name may use letters, digits, colon, and underscore, and it may be at most 255 characters. Attribute values must be text or numbers. If events is one object, eventType on the input is merged onto it. If your tool cannot send a list, put the JSON array text in events_json and the node treats it as events. The Event API rejects a user API key. Set the license key. The user key is for the other operations.

deploy_marker sends POST /v2/applications/{app_id}/deployments.json. app_id is required. deployment is an object with revision, changelog, description, and user. New Relic plans to retire REST API v2 and the deployments API on 31 July 2027. The alerts policy path used below is not part of that retirement.

alert_policy_get reads GET /v2/alerts_policies.json. You can filter by the exact policy name with filter[name], or with filter_name, which is sent as that same query.

incident_get reads GET /v2/alerts_incidents/{incident_id}.json. incident_id is required. The name incidentId is also accepted.

listen does not call New Relic. It receives a webhook. Choose listen, set the Webhook Key, and set the alert webhook secret. The node checks that secret against the inbound header, by default X-NewRelic-Token. The workflow starts from a message event, and the input port is blocked. The event arrives on the output.

Input port: input
This port is required for the HTTP operations. Send one object. Do not put either key here. When the operation is listen, this port is blocked.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: nrql_query, event_ingest, deploy_marker, alert_policy_get, incident_get, listen.

query
The NerdGraph query. Text. Required for nrql_query. Example: a GraphQL query that asks an account for NRQL results.

variables
GraphQL variables for nrql_query. Object. Optional.

app_id
The APM application id for deploy_marker. Text. Required for that operation. Example: 123456789.

eventType
The event type name. Text. Required on each object inside events. Letters, digits, colon, and underscore only, at most 255 characters. Example: Purchase. When events is a single object, this field is merged onto it.

events
The events to ingest. List. Required for event_ingest. Each item is an object with eventType and attributes whose values are text or numbers. Example: one object with eventType Purchase and a numeric amount. This list is the entire POST body.

events_json
The same events array written as text. Text. Optional. Use this when the input cannot carry a list. The node converts it to events. Example: a JSON array with one Purchase event.

deployment
The deploy marker body. Object. Optional, used by deploy_marker. Shape: an object named deployment with revision, changelog, description, and user.

filter[name]
Exact alert policy name for alert_policy_get. Text. Optional.

incident_id
The alert incident id for incident_get. Text. Required for that operation. incidentId is accepted as another name for the same value. Example: 123456789.

filter_name
Another way to send the policy name for alert_policy_get. Text. Optional. It is sent as the query filter[name].

accountId
The New Relic account id. Text. Required for event_ingest. If the input leaves it blank, the Accountid setting is used.

Output port: output
You receive this object when New Relic returns a successful HTTP status. A webhook run puts the event in data. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from New Relic.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. For nrql_query, GraphQL errors can appear inside this object even on HTTP 200. Read them before you trust the results.

Settings

Operation
Required. The call used when the input does not set operation.
Default: nrql_query.
Allowed values: nrql_query, event_ingest, deploy_marker, alert_policy_get, incident_get, listen.
Choosing listen shows the webhook settings and blocks the input port.

User Api Key
Required. Stored as user_api_key. The New Relic user API key, sent as the API-Key header on NerdGraph and the REST calls. Store it as a secret. The Event API does not accept this key.

License Key
Optional. Stored as license_key. The ingest license key, sent as the API-Key header on event_ingest only. Store it as a secret. Set it before you ingest events. A user key is rejected by that API.

Data region
Optional. Stored as data_region. Which New Relic region your account and keys belong to.
Default: us.
Allowed values: us, eu.
US uses api.newrelic.com. EU uses api.eu.newrelic.com and the EU event collector. Japan is not an allowed value on this node.

Accountid
Required. Stored as accountId. The account id used for NRQL and for event ingest when the input does not send accountId.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

Webhook Key
Optional. Stored as webhook_key. Binds an inbound webhook to this node. Used when Operation is listen.

Alert Webhook Auth Secret
Optional. Stored as webhook_secret. The secret New Relic sends on the webhook. The node compares it in constant time with the inbound header. Store it as a secret. Never logged.

Webhook Auth Header Name
Optional. Stored as webhook_header_name. The header that carries the webhook secret.
Default: X-NewRelic-Token.

When the call fails
Check the error on the error boundary event. Also read data on an nrql_query that returns status ok, because GraphQL can report errors in the body. INVALID_INPUT means a required field is missing, such as query, accountId, events, app_id, or incident_id. AUTH_FAILED means the user key or the license key was rejected. Using the user key for event_ingest fails. A license key on the wrong region fails. RATE_LIMITED means New Relic throttled the call. An error named HTTP_ and a status code means New Relic returned that status. REQUEST_FAILED means the call did not finish, including a timeout. For a webhook, a wrong secret or the wrong header name is rejected before the workflow continues. eventType with spaces or other characters, or an attribute that is not text or a number, is rejected by the Event API.
