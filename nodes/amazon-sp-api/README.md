Amazon SP-API

What this node is for

Amazon Selling Partner API, Orders 2026-01-01, Catalog, Feeds, Reports. SP-API regional host sellingpartnerapi-{region}.amazon.com (config region: na, eu, fe). Header x-amz-access-token is a Login-with-Amazon access token (refresh out of band).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent in the x-amz-access-token header. The service address starts at https://sellingpartnerapi-{region}.amazon.com. IAM/SigV4 not required since 2023-10-02. Orders path 2026-01-01 is searchOrders/getOrder (v0 getOrders PascalCase query names retired; use marketplaceIds, createdAfter, fulfillmentStatuses). Catalog 2022-04-01, Feeds/Reports 2021-06-30, FBA Inventory v1 current. No Seller Central scrape.

The calls you can run

order_list
Order list. Method GET. Path /orders/2026-01-01/orders. Query fields: marketplaceIds, createdAfter, createdBefore, lastUpdatedAfter, lastUpdatedBefore, fulfillmentStatuses, maxResultsPerPage, paginationToken, includedData, MarketplaceIds, CreatedAfter, LastUpdatedAfter, and OrderStatuses.

order_get
Order get. Method GET. Path /orders/2026-01-01/orders/{orderId}. The call requires orderId.

catalog_get
Catalog get. Method GET. Path /catalog/2022-04-01/items/{asin}. The call requires asin. Query fields: marketplaceIds and includedData.

inventory_get
Inventory get. Method GET. Path /fba/inventory/v1/summaries. Query fields: marketplaceIds, granularityType, and granularityId.

feed_create
Feed create. Method POST. Path /feeds/2021-06-30/feeds.

report_get
Report get. Method GET. Path /reports/2021-06-30/reports/{reportId}. The call requires reportId.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: order_list, order_get, catalog_get, inventory_get, feed_create, report_get, trigger. Blank uses settings.operation. trigger is ingress (workflow message event), not an HTTP call.
Optional.
Allowed values: order_list, order_get, catalog_get, inventory_get, feed_create, report_get, or trigger. Default is order_list.

marketplaceIds
Query-string parameter marketplaceIds for operations: order_list, catalog_get, inventory_get.
Optional.
Allowed values: a list. Default is an empty list.

createdAfter
Query-string parameter createdAfter for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

createdBefore
Query-string parameter createdBefore for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

lastUpdatedAfter
Query-string parameter lastUpdatedAfter for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

lastUpdatedBefore
Query-string parameter lastUpdatedBefore for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fulfillmentStatuses
Query-string parameter fulfillmentStatuses for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

maxResultsPerPage
Query-string parameter maxResultsPerPage for operation: order_list.
Optional.
Allowed values: a number. Default is 0.

paginationToken
Query-string parameter paginationToken for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

includedData
Query-string parameter includedData for operations: order_list, catalog_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

MarketplaceIds
Query-string parameter MarketplaceIds for operation: order_list.
Optional.
Allowed values: a list. Default is an empty list.

CreatedAfter
Query-string parameter CreatedAfter for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

LastUpdatedAfter
Query-string parameter LastUpdatedAfter for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

OrderStatuses
Query-string parameter OrderStatuses for operation: order_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

orderId
URL path parameter orderId for operation: order_get. Required by: order_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

asin
URL path parameter asin for operation: catalog_get. Required by: catalog_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

granularityType
Query-string parameter granularityType for operation: inventory_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

granularityId
Query-string parameter granularityId for operation: inventory_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

reportId
URL path parameter reportId for operation: report_get. Required by: report_get.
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
HTTP verb for the engine. Accepted values: order_list, order_get, catalog_get, inventory_get, feed_create, report_get, trigger. trigger does not open its own listener.
Required.
Allowed values: order_list, order_get, catalog_get, inventory_get, feed_create, report_get, or trigger. Default is order_list.

Access Token
Login-with-Amazon access token minted outside StudioQuack (header x-amz-access-token). Never log.
Required.
Allowed values: the secret value.

region
SP-API regional endpoint the seller account and marketplaces belong to. Accepted values: na, eu, fe. na = sellingpartnerapi-na.amazon.com (US, CA, MX, BR), eu = sellingpartnerapi-eu.amazon.com (UK, DE, FR, IT, ES, IN, AE,...), fe = sellingpartnerapi-fe.amazon.com (JP, AU, SG). Example: eu for marketplace A1PA6795UKMFR9 (DE). Substituted into baseUrl https://sellingpartnerapi-{region}.amazon.com; blank uses na.
Required.
Allowed values: na, eu, or fe. Default is na.

Marketplace Ids
Default marketplaceIds query (e.g. ATVPDKIKX0DER) when INPUT omits it. Orders 2026-01-01, Catalog 2022-04-01, and FBA Inventory v1.
Required.
Allowed values: any text.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
