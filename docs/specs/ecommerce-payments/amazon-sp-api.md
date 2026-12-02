AMAZON SP-API

What this node is for

This node is for Amazon SP-API. Amazon Selling Partner API, Orders 2026-01-01, Catalog, Feeds, Reports.
SP-API regional host sellingpartnerapi-{region}.amazon.com (config region: na or eu or fe).
Header x-amz-access-token is a Login-with-Amazon access token (refresh out of band).
IAM/SigV4 not required since 2023-10-02.
Orders path 2026-01-01 is searchOrders/getOrder (v0 getOrders PascalCase query names retired; use marketplaceIds, createdAfter, fulfillmentStatuses).
Catalog 2022-04-01, Feeds/Reports 2021-06-30, FBA Inventory v1 current.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the x-amz-access-token header.
The base address is https://sellingpartnerapi-{region}.amazon.com.
Choosing trigger waits for an incoming webhook and does not use the input port.

Operations

order_list
GET https://sellingpartnerapi-{region}.amazon.com/orders/2026-01-01/orders
Required fields: none.
Query fields: marketplaceIds, createdAfter, createdBefore, lastUpdatedAfter, lastUpdatedBefore, fulfillmentStatuses, maxResultsPerPage, paginationToken, includedData, MarketplaceIds, CreatedAfter, LastUpdatedAfter, OrderStatuses.

order_get
GET https://sellingpartnerapi-{region}.amazon.com/orders/2026-01-01/orders/{orderId}
Required fields: orderId.

catalog_get
GET https://sellingpartnerapi-{region}.amazon.com/catalog/2022-04-01/items/{asin}
Required fields: asin.
Query fields: marketplaceIds, includedData.

inventory_get
GET https://sellingpartnerapi-{region}.amazon.com/fba/inventory/v1/summaries
Required fields: none.
Query fields: marketplaceIds, granularityType, granularityId.

feed_create
POST https://sellingpartnerapi-{region}.amazon.com/feeds/2021-06-30/feeds
Required fields: none.

report_get
GET https://sellingpartnerapi-{region}.amazon.com/reports/2021-06-30/reports/{reportId}
Required fields: reportId.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values:
order_list
order_get
catalog_get
inventory_get
feed_create
report_get
trigger

marketplaceIds
Optional. A list. Query-string parameter marketplaceIds for operations: order_list, catalog_get, inventory_get.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on order_list as query, catalog_get as query, inventory_get as query.

createdAfter
Optional. Text. Query-string parameter createdAfter for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

createdBefore
Optional. Text. Query-string parameter createdBefore for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

lastUpdatedAfter
Optional. Text. Query-string parameter lastUpdatedAfter for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

lastUpdatedBefore
Optional. Text. Query-string parameter lastUpdatedBefore for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

fulfillmentStatuses
Optional. Text. Query-string parameter fulfillmentStatuses for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

maxResultsPerPage
Optional. A number. Query-string parameter maxResultsPerPage for operation: order_list.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on order_list as query.

paginationToken
Optional. Text. Query-string parameter paginationToken for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

includedData
Optional. Text. Query-string parameter includedData for operations: order_list, catalog_get.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query, catalog_get as query.

MarketplaceIds
Optional. A list. Query-string parameter MarketplaceIds for operation: order_list.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.
Also sent on order_list as query.

CreatedAfter
Optional. Text. Query-string parameter CreatedAfter for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

LastUpdatedAfter
Optional. Text. Query-string parameter LastUpdatedAfter for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

OrderStatuses
Optional. Text. Query-string parameter OrderStatuses for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

orderId
Optional. Text. URL path parameter orderId for operation: order_get. Required by: order_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is order_get.

asin
Optional. Text. URL path parameter asin for operation: catalog_get. Required by: catalog_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is catalog_get.

granularityType
Optional. Text. Query-string parameter granularityType for operation: inventory_get.
Allowed values: text. Leave it empty to omit it.
Also sent on inventory_get as query.

granularityId
Optional. Text. Query-string parameter granularityId for operation: inventory_get.
Allowed values: text. Leave it empty to omit it.
Also sent on inventory_get as query.

reportId
Optional. Text. URL path parameter reportId for operation: report_get. Required by: report_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is report_get.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Secrets never present.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. trigger does not open a socket.
Allowed values:
order_list
order_get
catalog_get
inventory_get
feed_create
report_get
trigger
Default: order_list.

Access Token
Required. Secret text. Login-with-Amazon access token minted outside StudioQuack (header x-amz-access-token). Never log.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Region
Required. A choice. SP-API regional endpoint the seller account and marketplaces belong to. na = sellingpartnerapi-na.amazon.com (US, CA, MX, BR), eu = sellingpartnerapi-eu.amazon.com (UK, DE, FR, IT, ES, IN, AE, and similar values), fe = sellingpartnerapi-fe.amazon.com (JP, AU, SG). Example: eu for marketplace A1PA6795UKMFR9 (DE). Substituted into baseUrl https://sellingpartnerapi-{region}.amazon.com; blank uses na.
Allowed values: na, eu, or fe.
Default: na.

Marketplace Ids
Required. Text. Stored name: marketplaceIds. Default marketplaceIds query (e.g. ATVPDKIKX0DER) when INPUT omits it. Orders 2026-01-01, Catalog 2022-04-01, and FBA Inventory v1.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
