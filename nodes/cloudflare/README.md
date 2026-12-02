CLOUDFLARE

What this node is for

Cloudflare API v4 via this node. Docs: https://developers.cloudflare.com/api/.

How it works

Calls go to https://api.cloudflare.com/client/v4. The node sends an Authorization Bearer header using the api_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

dns_list
GET /zones/{zoneId}/dns_records. Requires zoneId. Query fields: name, type, page, and per_page.

dns_create
POST /zones/{zoneId}/dns_records. Requires zoneId, type, and name. Also sends content, ttl, and proxied.

dns_update
PUT /zones/{zoneId}/dns_records/{id}. Requires zoneId, id, type, and name. Also sends content, ttl, and proxied.

dns_delete
DELETE /zones/{zoneId}/dns_records/{id}. Requires zoneId and id.

zone_get
GET /zones/{zoneId}. Requires zoneId.

cache_purge
POST /zones/{zoneId}/purge_cache. Requires zoneId. Also sends purge_everything, files, tags, hosts, and prefixes.

worker_list
GET /accounts/{accountId}/workers/scripts. Requires accountId.

r2_get
GET /accounts/{accountId}/r2/buckets/{bucket}/objects/{key}. Requires accountId, bucket, and key.

cert_get
GET /zones/{zoneId}/ssl/certificate_packs. Requires zoneId.

cert_upload
POST /zones/{zoneId}/custom_certificates. Requires zoneId, certificate, and private_key.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. EXACT values: dns_list, dns_create, dns_update, dns_delete, zone_get, cache_purge, worker_list, r2_get, cert_get, cert_upload, listen. Prefer the instance config operation select.
Optional.
Allowed values: text.

id
DNS record id.
Optional on the form. Required for dns_update and dns_delete.
Allowed values: text.

bucket
R2 bucket.
Optional on the form. Required for r2_get.
Allowed values: text.

key
R2 object key. File payloads use type file.
Optional on the form. Required for r2_get.
Allowed values: text.

certificate
PEM certificate chain for cert_upload (body certificate). Paste the full -----BEGIN CERTIFICATE----- text, leaf first. Required for cert_upload.
Optional on the form. Required for cert_upload.
Allowed values: text.

name
DNS record name for dns_list (filter), dns_create and dns_update (required). Use the full name or @ for the zone apex. Example: www.example.com.
Optional on the form. Required for dns_create and dns_update.
Also sent on dns_list, dns_create, and dns_update.
Allowed values: text.

type
DNS record type for dns_list (filter), dns_create and dns_update (required). EXACT common: A, AAAA, CNAME, MX, TXT, NS, SRV, CAA. Example: A.
Optional on the form. Required for dns_create and dns_update.
Also sent on dns_list, dns_create, and dns_update.
Allowed values: text.

page
page goes on the query string for dns_list.
Optional.
Also sent on dns_list.
Allowed values: a number.

per_page
per_page goes on the query string for dns_list.
Optional.
Also sent on dns_list.
Allowed values: a number.

content
DNS record value for dns_create / dns_update: IPv4 for A, IPv6 for AAAA, target host for CNAME, text for TXT. Example: 198.51.100.4.
Optional.
Also sent on dns_create and dns_update.
Allowed values: text.

ttl
Record TTL in seconds for dns_create / dns_update. 1 means automatic (the default when empty); otherwise 30-86400. Example: 3600.
Optional.
Also sent on dns_create and dns_update.
Allowed values: a number.

proxied
Whether the record is proxied through Cloudflare for dns_create / dns_update. true, false. Only A, AAAA and CNAME records can be proxied.
Optional.
Also sent on dns_create and dns_update.
Allowed values: true or false.

purge_everything
cache_purge: true purges every cached file in the zone. Use instead of files / tags / hosts / prefixes. Example: true.
Optional.
Also sent on cache_purge.
Allowed values: true or false.

files
cache_purge: list of full URLs to purge. Example: ["https://www.example.com/css/app.css"].
Optional.
Also sent on cache_purge.
Allowed values: a list.

tags
cache_purge: list of Cache-Tag values to purge. Example: ["product-123","homepage"].
Optional.
Also sent on cache_purge.
Allowed values: a list.

hosts
cache_purge: list of hostnames whose cached files are purged. Example: ["www.example.com"].
Optional.
Also sent on cache_purge.
Allowed values: a list.

prefixes
cache_purge: list of URL prefixes (host + path, no scheme) to purge. Example: ["www.example.com/images"].
Optional.
Also sent on cache_purge.
Allowed values: a list.

private_key
PEM private key for cert_upload (body private_key) matching certificate. Required for cert_upload. Treat as sensitive: wire it from a secret source, never hard-code it.
Optional on the form. Required for cert_upload.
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
Official API operation. EXACT: dns_list, dns_create, dns_update, dns_delete, zone_get, cache_purge, worker_list, r2_get, cert_get, cert_upload, listen.
Required.
Default: dns_list.
Allowed values: dns_list:DNS List, dns_create:DNS Create, dns_update:DNS Update, dns_delete:DNS Delete, zone_get:Zone Get, cache_purge:Cache Purge, worker_list:Worker List, r2_get:R2 Get, cert_get:Cert Get, cert_upload:Cert Upload, listen:Listen (Incoming):listen.

Api Token
Cloudflare API token (preferred). Do not use the Global API Key.
Required.
Allowed values: a secret value. It is never logged.

Accountid
Account id for Workers/R2.
Optional.
Allowed values: text.

Zoneid
Zone id for DNS/cache.
Optional.
Allowed values: text.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

Cloudflare Webhook Secret
Provider webhook secret verified in constant time against inbound header cf-webhook-auth. Never logged.
Optional.
Allowed values: a secret value. It is never logged.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
