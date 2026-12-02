CLOUDFLARE

What this node is for

This node is for Cloudflare. Cloudflare API.
Docs: https://developers.cloudflare.com/api/.
Operations: dns_list, dns_create, dns_update, dns_delete, zone_get, cache_purge, worker_list, r2_get, cert_get, cert_upload, listen.
Auth secret api_token is instance config only (never on INPUT, never logged).
Failures are output.error.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.cloudflare.com/client/v4.
Choosing listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the cf-webhook-auth header.

Operations

dns_list
GET https://api.cloudflare.com/client/v4/zones/{zoneId}/dns_records
Required fields: zoneId.
Query fields: name, type, page, per_page.

dns_create
POST https://api.cloudflare.com/client/v4/zones/{zoneId}/dns_records
Required fields: zoneId, type, name.
Body fields: type, name, content, ttl, proxied.
If you omit ttl, the body uses 1.

dns_update
PUT https://api.cloudflare.com/client/v4/zones/{zoneId}/dns_records/{id}
Required fields: zoneId, id, type, name.
Body fields: type, name, content, ttl, proxied.
If you omit ttl, the body uses 1.

dns_delete
DELETE https://api.cloudflare.com/client/v4/zones/{zoneId}/dns_records/{id}
Required fields: zoneId, id.

zone_get
GET https://api.cloudflare.com/client/v4/zones/{zoneId}
Required fields: zoneId.

cache_purge
POST https://api.cloudflare.com/client/v4/zones/{zoneId}/purge_cache
Required fields: zoneId.
Body fields: purge_everything, files, tags, hosts, prefixes.

worker_list
GET https://api.cloudflare.com/client/v4/accounts/{accountId}/workers/scripts
Required fields: accountId.

r2_get
GET https://api.cloudflare.com/client/v4/accounts/{accountId}/r2/buckets/{bucket}/objects/{key}
Required fields: accountId, bucket, key.

cert_get
GET https://api.cloudflare.com/client/v4/zones/{zoneId}/ssl/certificate_packs
Required fields: zoneId.

cert_upload
POST https://api.cloudflare.com/client/v4/zones/{zoneId}/custom_certificates
Required fields: zoneId, certificate, private_key.
Body fields: certificate, private_key.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. Prefer the instance config operation select. Example: 'dns_list'.
Allowed values:
dns_list (DNS List)
dns_create (DNS Create)
dns_update (DNS Update)
dns_delete (DNS Delete)
zone_get (Zone Get)
cache_purge (Cache Purge)
worker_list (Worker List)
r2_get (R2 Get)
cert_get (Cert Get)
cert_upload (Cert Upload)
listen (Listen (Incoming))

id
Optional. Text. DNS record id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is dns_update or dns_delete.

bucket
Optional. Text. R2 bucket.
Allowed values: text. Leave it empty to omit it.
Required when the operation is r2_get.

key
Optional. Text. R2 object key. File payloads use type file.
Allowed values: text. Leave it empty to omit it.
Required when the operation is r2_get.

certificate
Optional. Long text. PEM certificate chain for cert_upload (body certificate). Paste the full -----BEGIN CERTIFICATE----- text, leaf first. Required for cert_upload.
Allowed values: text. Leave it empty to omit it.
Required when the operation is cert_upload.

name
Optional. Text. DNS record name for dns_list (filter), dns_create and dns_update (required). Use the full name or @ for the zone apex. Example: www.example.com.
Allowed values: text. Leave it empty to omit it.
Required when the operation is dns_create or dns_update.
Also sent on dns_list as query.

type
Optional. Text. DNS record type for dns_list (filter), dns_create and dns_update (required). Example: A.
Allowed values:
A
AAAA
CNAME
MX
TXT
NS
SRV
CAA
Required when the operation is dns_create or dns_update.
Also sent on dns_list as query.

page
Optional. A number. Query-string parameter page for operation: dns_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on dns_list as query.

per_page
Optional. A number. Query-string parameter per_page for operation: dns_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on dns_list as query.

content
Optional. Text. DNS record value for dns_create / dns_update: IPv4 for A, IPv6 for AAAA, target host for CNAME, text for TXT. Example: 198.51.100.4.
Allowed values: text. Leave it empty to omit it.
Also sent on dns_create as body, dns_update as body.

ttl
Optional. A number. Record TTL in seconds for dns_create / dns_update. 1 means automatic (the default when empty); otherwise 30-86400. Example: 3600.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on dns_create as body, dns_update as body.

proxied
Optional. Yes or no. Whether the record is proxied through Cloudflare for dns_create / dns_update. true or false. Only A, AAAA and CNAME records can be proxied.
Allowed values: yes or no.
Also sent on dns_create as body, dns_update as body.

purge_everything
Optional. Yes or no. cache_purge: true purges every cached file in the zone. Use instead of files / tags / hosts / prefixes. Example: true.
Allowed values: yes or no.
Also sent on cache_purge as body.

files
Optional. A list. cache_purge: list of full URLs to purge. Example: ["https://www.example.com/css/app.css"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on cache_purge as body.

tags
Optional. A list. cache_purge: list of Cache-Tag values to purge. Example: ["product-123","homepage"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on cache_purge as body.

hosts
Optional. A list. cache_purge: list of hostnames whose cached files are purged. Example: ["www.example.com"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on cache_purge as body.

prefixes
Optional. A list. cache_purge: list of URL prefixes (host + path, no scheme) to purge. Example: ["www.example.com/images"].
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on cache_purge as body.

private_key
Optional. Long text. PEM private key for cert_upload (body private_key) matching certificate. Required for cert_upload. Treat as sensitive: wire it from a secret source, never hard-code it.
Allowed values: text. Leave it empty to omit it.
Required when the operation is cert_upload.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or raw text.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
dns_list (DNS List)
dns_create (DNS Create)
dns_update (DNS Update)
dns_delete (DNS Delete)
zone_get (Zone Get)
cache_purge (Cache Purge)
worker_list (Worker List)
r2_get (R2 Get)
cert_get (Cert Get)
cert_upload (Cert Upload)
listen (Listen (Incoming))
Default: dns_list.
Choosing listen waits for an incoming webhook and does not use the input port.

Api Token
Required. Secret text. Cloudflare API token (preferred). Do not use the Global API Key.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Accountid
Optional. Text. Account id for Workers/R2.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Zoneid
Optional. Text. Zone id for DNS/cache.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Cloudflare Webhook Secret
Optional. Secret text. Stored name: webhook_secret. Provider webhook secret verified in constant time against inbound header cf-webhook-auth. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
