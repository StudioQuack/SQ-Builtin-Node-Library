ReCharge

What this node is for

Shopify subscriptions. Header X-Recharge-Access-Token. Version 2021-11 (still the latest dated version; also 2021-01). Pin via extraHeader X-Recharge-Version from config api_version. PCI stays with ReCharge/Shopify. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.rechargeapps.com. The node sends the api_key setting in the X-Recharge-Access-Token header. The node also sends these headers: X-Recharge-Version set to {api_version}.

Recharge documents the 2021-11 API and also accepts the header value v2 for that same API. This node sends the version from the api_version setting.

Operations

customer_get

Sends GET to /customers/{id}. Required input: id.

subscription_list

Sends GET to /subscriptions. Query fields: customer_id, address_id, status, limit.

subscription_skip

Sends POST to /addresses/{address_id}/charges/skip. Required input: address_id. Body fields: date.

charge_list

Sends GET to /charges. Query fields: customer_id, status, limit.

address_update

Sends PUT to /addresses/{id}. Required input: id. Body fields: first_name, last_name, address1, address2, city, province, zip, country, company, phone.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: customer_get, subscription_list, subscription_skip, charge_list, address_update, or trigger.

id
Resource id for get/update/delete path {id} when that operation needs it.
Optional.
Allowed values: text.

customer_id
Query-string parameter customer_id for operations: subscription_list, charge_list.
Optional.
Allowed values: text.

address_id
URL path/query-string parameter address_id for operations: subscription_list, subscription_skip. Required by: subscription_skip.
Optional.
Allowed values: text.

status
Query-string parameter status for operations: subscription_list, charge_list.
Optional.
Allowed values: text.

limit
Query-string parameter limit for operations: subscription_list, charge_list.
Optional.
Allowed values: a number.

first_name
address_update first name. Example: Ada.
Optional.
Allowed values: text.

last_name
address_update last name. Example: Lovelace.
Optional.
Allowed values: text.

address1
address_update line 1. Example: 1 Market St.
Optional.
Allowed values: text.

address2
address_update line 2. Example: Suite 100.
Optional.
Allowed values: text.

city
address_update city. Example: San Francisco.
Optional.
Allowed values: text.

province
address_update state/province. Example: CA.
Optional.
Allowed values: text.

zip
address_update postal code. Example: 94105.
Optional.
Allowed values: text.

country
address_update country. Example: United States.
Optional.
Allowed values: text.

company
address_update company.
Optional.
Allowed values: text.

phone
address_update phone (PII). Example: +1-202-555-0100.
Optional.
Allowed values: text.

date
subscription_skip charge date YYYY-MM-DD to skip. Example: 2026-11-15.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: customer_get.
Allowed values: customer_get:Customer Get, subscription_list:Subscription List, subscription_skip:Subscription Skip, charge_list:Charge List, address_update:Address Update, or trigger:Trigger (Incoming):listen.

Api Key
StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Api Version
X-Recharge-Version. Pin 2021-11 (official current dated version; 2021-01 still exists). Sent as extraHeader X-Recharge-Version when set.
Optional.
Default: 2021-11.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
