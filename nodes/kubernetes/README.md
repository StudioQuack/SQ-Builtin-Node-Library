KUBERNETES

What this node is for

Use Kubernetes for kube-apiserver REST. Kubernetes API.

How it works

Operations: get, list, apply, delete, patch (core /api/v1 only, pods/services/configmaps, not
apps/v1 Deployments), scale (/apis/apps/v1.../scale), logs (GET.../pods/{name}/log), job_create
(/apis/batch/v1/namespaces/{namespace}/jobs), listen. Failures are output.error. The node sends
token on the Authorization header, using the prefix Bearer. You set the service address on the
node. The catalog leaves the host blank or fills it from settings. When a host placeholder is
empty, api_server defaults to https://kubernetes.default.svc. Choose the operation in settings,
or send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input. The listen operation is different. The
node waits for the vendor to call in, and that callback starts the workflow. Set the webhook key
for that mode.

Operations

get
The call is GET /api/v1/namespaces/{namespace}/{resource}/{name}. Required on this operation:
namespace, resource, name.

list
The call is GET /api/v1/namespaces/{namespace}/{resource}. Required on this operation:
namespace, resource.

apply
The call is POST /api/v1/namespaces/{namespace}/{resource}. Required on this operation:
namespace, resource. Body fields: manifest, metadata, spec, kind, apiVersion.

delete
The call is DELETE /api/v1/namespaces/{namespace}/{resource}/{name}. Required on this operation:
namespace, resource, name.

patch
The call is PATCH /api/v1/namespaces/{namespace}/{resource}/{name}. Required on this operation:
namespace, resource, name. Body fields: patch, spec.

scale
The call is PATCH /apis/apps/v1/namespaces/{namespace}/{resource}/{name}/scale. Required on this
operation: namespace, resource, name. Body fields: replicas.

logs
The call is GET /api/v1/namespaces/{namespace}/pods/{name}/log. Required on this operation:
namespace, name. Query fields: container, tailLines.

job_create
The call is POST /apis/batch/v1/namespaces/{namespace}/jobs. Required on this operation:
namespace. Body fields: manifest, metadata, spec, kind, apiVersion.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. Accepted values: get or list or apply or delete or patch or
scale or logs or job_create or listen. Prefer the instance settings operation select.
listen/trigger are ingress: they do not call HTTP, use a BPMN message event. Example: 'get'.
Optional. Text. The stored default is get.
Allowed values: get or list or apply or delete or patch or scale or logs or job_create or
listen.

resource
Resource plural for core v1 (pods, services, configmaps) or apps (deployments, statefulsets).
Path {resource}.
Optional. Text.
Allowed values: text, as described above.

name
Object name. Path {name} for get/delete/patch/scale/logs. Example: web-7d9f.
Optional. Text.
Allowed values: text, as described above.

metadata
Kubernetes ObjectMeta for apply / job_create. Official metadata {name, labels, annotations}.
Optional. An object.
Allowed values: an object, as described above.

spec
Kubernetes spec for apply / patch / scale / job_create. Official spec.
Optional. An object.
Allowed values: an object, as described above.

kind
Kind for apply / job_create. Example: Deployment or Job.
Optional. Text.
Allowed values: text, as described above.

apiVersion
apiVersion for apply / job_create. Example: apps/v1 or batch/v1.
Optional. Text.
Allowed values: text, as described above.

container
Container name query for logs.
Optional. Text.
Allowed values: text, as described above.

tailLines
tailLines query for logs. Example: 200.
Optional. A number.
Allowed values: a number, as described above.

replicas
Desired replica count for scale. Wired to spec.replicas. Example: 3.
Optional. A number.
Allowed values: a number, as described above.

manifest
Full Kubernetes resource manifest for apply / job_create (apiVersion, kind, metadata, spec).
Example: {"apiVersion":"v1","kind":"ConfigMap","metadata":{"name":"app"},"data":{"k":"v}}.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is apply, job_create.

patch
JSON merge-patch body for patch operation. Example: {"spec":{"replicas":3}}.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is patch.

Output port: output

You receive one object on this port. Success {status:ok, http_status, data}. A failed call
raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Official API operation. Accepted values: get, list, apply, delete,
patch, scale, logs, job_create, listen. listen is BPMN ingress, not a socket.
Required. A choice. The stored default is get.
Allowed values: get, list, apply, delete, patch, scale, logs, job_create, listen.

Token
The stored name is token. Service-account or user bearer token. Never log. Do not mount host
kubeconfig paths into the sandbox.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

API Server
The stored name is api_server. Kubernetes API server origin (scheme + host[:port], no trailing
slash). Empty uses the in-cluster address https://kubernetes.default.svc. The server certificate
must be trusted by the default JDK trust store. Example: https://k8s.example.com:6443.
Optional. Text.
Allowed values: text, as described above.

Namespace
The stored name is namespace. Default namespace (also path {namespace}).
Optional. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect + read timeout. Default 25. Keep at or below the
daemon stateful budget (~300s).
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Manifest
The stored name is manifest. Full Kubernetes resource manifest for apply / job_create
(apiVersion, kind, metadata, spec). Example:
{"apiVersion":"v1","kind":"ConfigMap","metadata":{"name":"app"},"data":{"k":"v}}.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is apply, job_create.

Patch
The stored name is patch. JSON merge-patch body for patch operation. Example:
{"spec":{"replicas":3}}.
Optional. An object.
Allowed values: an object, as described above.
The form shows this when the operation is patch.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
