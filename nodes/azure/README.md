AZURE

What this node is for

Azure Resource Manager REST via this node. Docs: https://learn.microsoft.com/en-us/rest/api/azure/.

How it works

Use it for Azure Resource Manager + data plane. The service host is not a fixed address. The path supplies the host, usually from a host field on the input or in the settings. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

blob_get
GET {account}.blob.core.windows.net/{container}/{blob}. Requires account, container, and blob.

blob_put
PUT {account}.blob.core.windows.net/{container}/{blob}. Requires account, container, blob, and content.

blob_delete
DELETE {account}.blob.core.windows.net/{container}/{blob}. Requires account, container, and blob.

blob_list
GET {account}.blob.core.windows.net/{container}. Requires account and container. Query fields: restype and comp.

functions_invoke
POST {functionApp}.azurewebsites.net/api/{functionName}. Requires functionApp and functionName. Also sends payload. Query fields: code. Payload is the entire request body.

servicebus_send
POST {namespace}.servicebus.windows.net/{queue}/messages. Requires namespace, queue, and message.

servicebus_receive
POST {namespace}.servicebus.windows.net/{queue}/messages/head. Requires namespace and queue. Query fields: timeout.

vm_get
GET management.azure.com/subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}/providers/Microsoft.Compute/virtualMachines/{vm}. Requires subscriptionId, resourceGroup, and vm. Query fields: api-version.

vm_power
POST management.azure.com/subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}/providers/Microsoft.Compute/virtualMachines/{vm}/{powerAction}. Requires subscriptionId, resourceGroup, vm, and powerAction. Query fields: api-version.

aks_get
GET management.azure.com/subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}/providers/Microsoft.ContainerService/managedClusters/{cluster}. Requires subscriptionId, resourceGroup, and cluster. Query fields: api-version.

keyvault_get
GET {vault}.vault.azure.net/secrets/{secret}. Requires vault and secret. Query fields: api-version.

monitor_query
GET management.azure.com/subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}/providers/{providerNamespace}/{resourceType}/{resourceName}/providers/Microsoft.Insights/metrics. Requires subscriptionId, resourceGroup, providerNamespace, resourceType, and resourceName. Query fields: api-version, metricnames, timespan, interval, and aggregation.

resourcegroup_get
GET management.azure.com/subscriptions/{subscriptionId}/resourceGroups/{resourceGroup}. Requires subscriptionId and resourceGroup. Query fields: api-version.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. EXACT values: blob_get, blob_put, blob_delete, blob_list, functions_invoke, servicebus_send, servicebus_receive, vm_get, vm_power, aks_get, keyvault_get, monitor_query, resourcegroup_get, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

resourceGroup
ARM resource group for VM / AKS / monitor ops. Example: prod-rg.
Optional on the form. Required for vm_get, vm_power, aks_get, monitor_query, and resourcegroup_get.
Allowed values: text.

vm
Virtual machine name for vm_get / vm_power.
Optional on the form. Required for vm_get and vm_power.
Allowed values: text.

api-version
ARM api-version. Example: 2024-07-01.
Optional.
Also sent on vm_get, vm_power, aks_get, keyvault_get, monitor_query, and resourcegroup_get.
Allowed values: text.

account
Storage account name for blob_.
Optional on the form. Required for blob_get, blob_put, blob_delete, and blob_list.
Allowed values: text.

container
Blob container for blob_.
Optional on the form. Required for blob_get, blob_put, blob_delete, and blob_list.
Allowed values: text.

blob
Blob name for blob_get/put/delete.
Optional on the form. Required for blob_get, blob_put, and blob_delete.
Allowed values: text.

content
Blob bytes for blob_put (Put Blob, sent as a BlockBlob). A platform file or a plain string. Required for blob_put.
Optional on the form. Required for blob_put.
Allowed values: a file reference. The file bytes stay in the file store.

restype
restype goes on the query string for blob_list.
Optional.
Also sent on blob_list.
Allowed values: text.

comp
comp goes on the query string for blob_list.
Optional.
Also sent on blob_list.
Allowed values: text.

functionApp
Function App name for functions_invoke.
Optional on the form. Required for functions_invoke.
Allowed values: text.

functionName
Function name for functions_invoke.
Optional on the form. Required for functions_invoke.
Allowed values: text.

payload
JSON request body for functions_invoke, sent as the whole body to the HTTP-triggered function. Example: {"orderId":"1001"}.
Optional.
The node sends this value as the entire request body.
Also sent on functions_invoke.
Allowed values: an object.

namespace
URL path parameter namespace for operations: servicebus_send, servicebus_receive. Required by: servicebus_send, servicebus_receive.
Optional on the form. Required for servicebus_send and servicebus_receive.
Allowed values: text.

queue
URL path parameter queue for operations: servicebus_send, servicebus_receive. Required by: servicebus_send, servicebus_receive.
Optional on the form. Required for servicebus_send and servicebus_receive.
Allowed values: text.

message
Message body for servicebus_send, sent verbatim (a JSON object is serialized). Required for servicebus_send. Example: {"event":"order.created","id":1001}.
Optional on the form. Required for servicebus_send.
Allowed values: text.

timeout
timeout goes on the query string for servicebus_receive.
Optional.
Also sent on servicebus_receive.
Allowed values: text.

powerAction
URL path parameter powerAction for operation: vm_power. Required by: vm_power.
Optional on the form. Required for vm_power.
Allowed values: text.

cluster
URL path parameter cluster for operation: aks_get. Required by: aks_get.
Optional on the form. Required for aks_get.
Allowed values: text.

vault
URL path parameter vault for operation: keyvault_get. Required by: keyvault_get.
Optional on the form. Required for keyvault_get.
Allowed values: text.

secret
URL path parameter secret for operation: keyvault_get. Required by: keyvault_get.
Optional on the form. Required for keyvault_get.
Allowed values: text.

providerNamespace
URL path parameter providerNamespace for operation: monitor_query. Required by: monitor_query.
Optional on the form. Required for monitor_query.
Allowed values: text.

resourceType
URL path parameter resourceType for operation: monitor_query. Required by: monitor_query.
Optional on the form. Required for monitor_query.
Allowed values: text.

resourceName
URL path parameter resourceName for operation: monitor_query. Required by: monitor_query.
Optional on the form. Required for monitor_query.
Allowed values: text.

metricnames
metricnames goes on the query string for monitor_query.
Optional.
Also sent on monitor_query.
Allowed values: text.

timespan
timespan goes on the query string for monitor_query.
Optional.
Also sent on monitor_query.
Allowed values: text.

interval
interval goes on the query string for monitor_query.
Optional.
Also sent on monitor_query.
Allowed values: text.

aggregation
aggregation goes on the query string for monitor_query.
Optional.
Also sent on monitor_query.
Allowed values: text.

code
Function-level key for functions_invoke as the code query parameter (alternative to x-functions-key / function_key). Leave empty for anonymous functions. Example: a key from Function App App keys.
Optional.
Also sent on functions_invoke.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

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
Official API operation. EXACT: blob_get, blob_put, blob_delete, blob_list, functions_invoke, servicebus_send, servicebus_receive, vm_get, vm_power, aks_get, keyvault_get, monitor_query, resourcegroup_get, listen.
Required.
Default: blob_get.
Allowed values: blob_get, blob_put, blob_delete, blob_list, functions_invoke, servicebus_send, servicebus_receive, vm_get, vm_power, aks_get, keyvault_get, monitor_query, resourcegroup_get, listen.

Access Token
OAuth access token minted outside StudioQuack (client-credentials or other). this node sends Authorization Bearer. Never logged.
Required.
Allowed values: a secret value. It is never logged.

Subscriptionid
Subscription id.
Required.
Allowed values: text.

Container
Blob container for blob_.
Optional.
Allowed values: text.

Blob
Blob name for blob_get/put/delete.
Optional.
Allowed values: text.

Account
Storage account name for blob_.
Optional.
Allowed values: text.

Comp
comp goes on the query string for blob_list.
Optional.
Allowed values: text.

Restype
restype goes on the query string for blob_list.
Optional.
Allowed values: text.

Functionapp
Function App name for functions_invoke.
Optional.
Allowed values: text.

Functionname
Function name for functions_invoke.
Optional.
Allowed values: text.

Function Key
Function-level or host key for functions_invoke, sent as the x-functions-key header. Leave empty for anonymous functions. The ARM access_token is not accepted by a function-level endpoint.
Optional.
Allowed values: a secret value. It is never logged.

Namespace
URL path parameter namespace for operations: servicebus_send, servicebus_receive. Required by: servicebus_send, servicebus_receive.
Optional.
Allowed values: text.

Queue
URL path parameter queue for operations: servicebus_send, servicebus_receive. Required by: servicebus_send, servicebus_receive.
Optional.
Allowed values: text.

Timeout
timeout goes on the query string for servicebus_receive.
Optional.
Allowed values: text.

Resourcegroup
ARM resource group for VM / AKS / monitor ops. Example: prod-rg.
Optional.
Allowed values: text.

Vm
Virtual machine name for vm_get / vm_power.
Optional.
Allowed values: text.

Api-version
ARM api-version. Example: 2024-07-01.
Optional.
Allowed values: text.

Poweraction
URL path parameter powerAction for operation: vm_power. Required by: vm_power.
Optional.
Allowed values: text.

Cluster
URL path parameter cluster for operation: aks_get. Required by: aks_get.
Optional.
Allowed values: text.

Vault
URL path parameter vault for operation: keyvault_get. Required by: keyvault_get.
Optional.
Allowed values: text.

Secret
URL path parameter secret for operation: keyvault_get. Required by: keyvault_get.
Optional.
Allowed values: text.

Resourcetype
URL path parameter resourceType for operation: monitor_query. Required by: monitor_query.
Optional.
Allowed values: text.

Aggregation
aggregation goes on the query string for monitor_query.
Optional.
Allowed values: text.

Interval
interval goes on the query string for monitor_query.
Optional.
Allowed values: text.

Timespan
timespan goes on the query string for monitor_query.
Optional.
Allowed values: text.

Resourcename
URL path parameter resourceName for operation: monitor_query. Required by: monitor_query.
Optional.
Allowed values: text.

Metricnames
metricnames goes on the query string for monitor_query.
Optional.
Allowed values: text.

Providernamespace
URL path parameter providerNamespace for operation: monitor_query. Required by: monitor_query.
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Code
Function-level key for functions_invoke as the code query parameter (alternative to x-functions-key / function_key). Leave empty for anonymous functions. Example: a key from Function App App keys.
Optional.
Allowed values: a secret value. It is never logged.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
