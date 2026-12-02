PrestaShop

What this node is for

PrestaShop Webservice. HTTP Basic with api_key as username and empty password (auth.basicKeyPosition=username). Writes are XML.

How it works

The request uses https, and the account host comes from the node settings. The node signs in with HTTP basic authentication. The password stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. resource_list sends GET {store_host}/api/{resource}. Required fields: resource. Query fields: output_format, display, filter, limit, sort, date. resource_get sends GET {store_host}/api/{resource}/{id}. Required fields: resource, id. Query fields: output_format, display. resource_create sends POST {store_host}/api/{resource}. Required fields: resource, xml. resource_update sends PUT {store_host}/api/{resource}/{id}. Required fields: resource, id, xml. resource_delete sends DELETE {store_host}/api/{resource}/{id}. Required fields: resource, id.

Input port: input

This port is required. One official API operation. Secrets stay in configurationParameters.

operation

Official API verb. EXACT: resource_list, resource_get, resource_create, resource_update, resource_delete. Blank uses configurationParameters.operation. trigger is ingress (BPMN message event), not an HTTP call.
Text. Optional. Default: resource_list.

id

Resource id for get/update/delete path {id} when that operation needs it.
Text. Optional. Required for resource_get, resource_update, resource_delete.

resource

URL path parameter resource for operations: resource_list, resource_get, resource_create, resource_update, resource_delete. Required by: resource_list, resource_get, resource_create, resource_update, resource_delete.
Text. Optional. Required for resource_list, resource_get, resource_create, resource_update, resource_delete.

output_format

Query-string parameter output_format for operations: resource_list, resource_get.
Text. Optional. Used by resource_list, resource_get.

display

Query-string parameter display for operation: resource_list.
Text. Optional. Used by resource_list, resource_get.

filter

Query-string parameter filter for operation: resource_list.
Text. Optional. Used by resource_list.

limit

Query-string parameter limit for operation: resource_list.
Number. Optional. Used by resource_list.

xml

resource_create / resource_update raw XML body (PrestaShop Webservice writes are XML). Example: Ada.
Text. Optional. Required for resource_create, resource_update.

sort

resource_list sort, e.g. [id_DESC]. Example: [id_DESC].
Text. Optional. Used by resource_list.

date

resource_list. true enables date filters. Example: true.
Boolean. Optional. Used by resource_list. Default: false.

Output port: output

This port is required. status=ok + data on 2xx. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status. Never includes secrets.
Number. Optional. Default: 0.

data

Parsed JSON body. May contain order PII, do not log values.
Object. Optional.

Settings

Operation

HTTP verb for this node. EXACT: resource_list, resource_get, resource_create, resource_update, resource_delete. trigger does not open a socket.
Stored as operation. Required. Choice. Default: resource_list. Allowed values: resource_list, resource_get, resource_create, resource_update, resource_delete.

Api Key

PrestaShop webservice key. HTTP Basic username with empty password (auth.basicKeyPosition=username). Never log. Customer owns the merchant account.
Stored as api_key. Required. Secret.

Store Host

Shop hostname only, no scheme.
Stored as store_host. Required. Text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

status=ok + data on 2xx. Secrets never present. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
