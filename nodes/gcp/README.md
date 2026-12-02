GCP

What this node is for
Docs: https://cloud.google.com/apis. Operations: object_get, object_put, object_delete,
object_list, pubsub_publish, pubsub_pull, run_invoke, functions_call, compute_get, gke_get,
secretmanager_get, iam_get, listen. Google Cloud APIs.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the settings
and the operation. The node sends Access Token in the Authorization header, after Bearer. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out.

Operations

object_get
The node sends GET storage.googleapis.com/storage/v1/b/bucket/o/object. Required: bucket,
object.

object_put
The node sends POST storage.googleapis.com/upload/storage/v1/b/bucket/o. Required: bucket, name,
file. Content type application/octet-stream.

object_delete
The node sends DELETE storage.googleapis.com/storage/v1/b/bucket/o/object. Required: bucket,
object.

object_list
The node sends GET storage.googleapis.com/storage/v1/b/bucket/o. Required: bucket.

pubsub_publish
The node sends POST pubsub.googleapis.com/v1/projects/projectId/topics/topic:publish. Required:
projectId, topic, messages.

pubsub_pull
The node sends POST pubsub.googleapis.com/v1/projects/projectId/subscriptions/subscription:pull.
Required: projectId, subscription, maxMessages.

run_invoke
The node sends POST service_host. Required: service_host. Content type application/json.

functions_call
The node sends POST
cloudfunctions.googleapis.com/v1/projects/projectId/locations/location/functions/function:call.
Required: projectId, location, function.

compute_get
The node sends GET
compute.googleapis.com/compute/v1/projects/projectId/zones/zone/instances/instance. Required:
projectId, zone, instance.

gke_get
The node sends GET
container.googleapis.com/v1/projects/projectId/locations/location/clusters/cluster. Required:
projectId, location, cluster.

secretmanager_get
The node sends GET
secretmanager.googleapis.com/v1/projects/projectId/secrets/secret/versions/version:access.
Required: projectId, secret, version.

iam_get
The node sends GET iam.googleapis.com/v1/projects/projectId/serviceAccounts/email. Required:
projectId, email.

listen
This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: object_get, object_put, object_delete,
object_list, pubsub_publish, pubsub_pull, run_invoke, functions_call, compute_get, gke_get,
secretmanager_get, iam_get, listen. Prefer the instance config operation select. listen/trigger
are ingress: they do not call HTTP . use a an incoming message. Example: 'object_get'.
Optional. Text.
Allowed values: object_get, object_put, object_delete, object_list, pubsub_publish, pubsub_pull,
run_invoke, functions_call, compute_get, gke_get, secretmanager_get, iam_get, listen.

bucket
GCS bucket. Required for object_get, object_put, object_delete, object_list.
Optional. Text.

object
Object name. File payloads type file. Required for object_get, object_delete.
Optional. Text.

topic
Pub/Sub topic id. Required for pubsub_publish.
Optional. Text.

alt
Sent with the call as alt. Used by object_get.
Optional. Text.

uploadType
GCS upload type for object_put. Accepted values: media, multipart, resumable. Default media.
Example: media. Used by object_put.
Optional. Text.

name
Sent with the call as name. Required for object_put.
Optional. Text.

prefix
Sent with the call as prefix. Used by object_list.
Optional. Text.

pageToken
Sent with the call as pageToken. Used by object_list.
Optional. Text.

messages
pubsub_publish PubsubMessages: [{data: base64, attributes:{}, orderingKey}]. Official
PublishRequest.messages. Required for pubsub_publish.
Optional. A list.

subscription
URL path parameter subscription for operation: pubsub_pull. Required by: pubsub_pull. Required
for pubsub_pull.
Optional. Text.

maxMessages
Sent with the call as maxMessages. Required for pubsub_pull.
Optional. A number.

service_host
URL path parameter service_host for operation: run_invoke. Required by: run_invoke. Required for
run_invoke.
Optional. Text.

location
URL path parameter location for operations: functions_call, gke_get. Required by:
functions_call, gke_get. Required for functions_call, gke_get. If you set this, it overrides the
setting with the same name.
Optional. Text.

function
URL path parameter function for operation: functions_call. Required by: functions_call. Required
for functions_call.
Optional. Text.

data
Cloud Functions v1 :call request.data . a JSON-encoded string the function receives as its event
payload. Official field name (not a generic blob). Used by functions_call. Example: {"ok":true}.
Used by functions_call.
Optional. Text.

zone
URL path parameter zone for operation: compute_get. Required by: compute_get. Required for
compute_get.
Optional. Text.

instance
URL path parameter instance for operation: compute_get. Required by: compute_get. Required for
compute_get.
Optional. Text.

cluster
URL path parameter cluster for operation: gke_get. Required by: gke_get. Required for gke_get.
Optional. Text.

secret
URL path parameter secret for operation: secretmanager_get. Required by: secretmanager_get.
Required for secretmanager_get.
Optional. Text.

version
URL path parameter version for operation: secretmanager_get. Required by: secretmanager_get.
Required for secretmanager_get.
Optional. Text.

email
URL path parameter email for operation: iam_get. Required by: iam_get. Required for iam_get.
Optional. Text.

file
Object bytes for object_put (uploadType=media raw body) and optional raw body for run_invoke.
Platform file block {mime_type, source, data, name}. Required for object_put.
Optional. A file.

contentType
MIME type query for object_put (also sent as Content-Type). Example: application/pdf. Used by
object_put.
Optional. Text.

returnImmediately
pubsub_pull: when true, return even if no messages. Official returnImmediately. Used by
pubsub_pull.
Optional. Yes or no.

content
Object bytes for object_put (alias of file) and optional raw body. Platform file block
{mime_type, source, data, name}. If you set this, it overrides the setting with the same name.
Optional. A file.

url
Cloud Run service URL for run_invoke (alias of service_host). Example:
https://my-service-xxxx.run.app. If you set this, it overrides the setting with the same name.
Optional. Text.

resource
IAM resource name or service account email for iam_get (path). Example:
my-sa@project.iam.gserviceaccount.com. If you set this, it overrides the setting with the same
name.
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
Official API operation. Accepted values: object_get, object_put, object_delete, object_list,
pubsub_publish, pubsub_pull, run_invoke, functions_call, compute_get, gke_get,
secretmanager_get, iam_get, listen.
Required. A choice.
Allowed values: object_get, object_put, object_delete, object_list, pubsub_publish, pubsub_pull,
run_invoke, functions_call, compute_get, gke_get, secretmanager_get, iam_get, listen.
Default: object_get.

Access Token
OAuth access token (or minted SA token). bind a short-lived access token. Store this as a
secret. Do not send it on the input.
Required. A secret.

Projectid
GCP project id.
Required. Text.

location
Default Cloud Functions / GKE location when INPUT location is empty. Example: us-central1. The
input value overrides this when both are set.
Optional. Text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine stateful budget (~300s).
Optional. A number.

Content
Object bytes for object_put (alias of file) and optional raw body. Platform file block
{mime_type, source, data, name}. The input value overrides this when both are set.
Optional. A file.

Url
Cloud Run service URL for run_invoke (alias of service_host). Example:
https://my-service-xxxx.run.app. The input value overrides this when both are set.
Optional. Text.

Resource
IAM resource name or service account email for iam_get (path). Example:
my-sa@project.iam.gserviceaccount.com. The input value overrides this when both are set.
Optional. Text.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
