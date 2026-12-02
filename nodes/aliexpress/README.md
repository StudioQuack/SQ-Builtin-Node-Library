AliExpress

What this node is for

AliExpress Open Platform TOP router (official only). Official Open Platform HTTPS router api.taobao.com/router/rest. HTML scrapers disallowed.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent on the query string. The service address starts at https://api.taobao.com/router/rest. TOP sign (hmac/md5) is not computed by the engine, send pre-signed query fields on input (method, timestamp, sign, session). access_token maps to session when used as query. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

product_query
Product query. Method POST. Query fields: method, app_key, timestamp, sign, sign_method, v, format, session, and product_id.

order_list
Order list. Method POST. Query fields: method, app_key, timestamp, sign, sign_method, v, format, and session.

affiliate_link
Affiliate link. Method POST. Query fields: method, app_key, timestamp, sign, sign_method, v, format, and session.

tracking
Tracking. Method POST. Query fields: method, app_key, timestamp, sign, sign_method, v, format, session, and logistics_no.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: product_query, order_list, affiliate_link, tracking. Blank uses settings.operation. trigger is ingress (workflow message event), not an HTTP call.
Optional.
Allowed values: product_query, order_list, affiliate_link, or tracking. Default is product_query.

method
Top-level API method name (official AliExpress gateway). Set only when overriding the op default.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

timestamp
Query-string parameter timestamp for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sign
Query-string parameter sign for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sign_method
Query-string parameter sign_method for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

v
Query-string parameter v for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

format
Query-string parameter format for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

session
Query-string parameter session for operations: product_query, order_list, affiliate_link, tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

product_id
Product id for product_query. Example: 100500123.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

logistics_no
Logistics number for tracking.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. status=ok + data on 2xx. Secrets never present. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body. May contain order PII, do not log values.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
HTTP verb for the engine. Accepted values: product_query, order_list, affiliate_link, tracking. trigger does not open its own listener.
Required.
Allowed values: product_query, order_list, affiliate_link, or tracking. Default is product_query.

Access Token
StudioQuack secret. Auth type query. Never log. Customer owns the merchant account.
Required.
Allowed values: the secret value.

App Key
Open Platform app_key (query-string; input then config).
Required.
Allowed values: any text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
