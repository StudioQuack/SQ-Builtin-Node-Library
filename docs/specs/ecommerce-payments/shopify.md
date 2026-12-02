SHOPIFY

What this node is for
This node runs Shopify Admin GraphQL for orders, products, one customer, an inventory change, and a fulfillment. It does not call the older Admin REST product or order resources. You write the GraphQL document. The operation name tells you which kind of work the step is for, and every HTTP call sends that document the same way.

How it works
Set the shop subdomain, the Admin API version, and an access token. The shop value is the subdomain only. example becomes example.myshopify.com. The node posts to https:// that host /admin/api/ and the version /graphql.json. The token is sent as X-Shopify-Access-Token. The default version is 2026-07. Do not point this node at the unstable version.

The body is the GraphQL query and, when you need them, variables. Shopify documents the Admin API as GraphQL. This node follows that. It does not build the query for you.

If you choose trigger, the node does not call Shopify. It waits for an inbound webhook. Set Webhook Key and Webhook Signing Secret. Shopify signs the webhook with X-Shopify-Hmac-Sha256, a Base64 HMAC. The secret is the app client secret. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which kind of Admin call this step is. Optional here. A blank value uses the operation setting. The HTTP call is the same shape for every value except trigger.
Allowed values: order_create, order_delete, order_get, order_list, order_update, product_create, product_delete, product_get, product_list, product_update, customer_get, inventory_adjust, fulfillment_create, trigger.

query
The Admin GraphQL document. Optional on the port. Required for every HTTP operation.
Allowed values: a GraphQL query or mutation string. An order create is a mutation such as orderCreate. A list is a query that returns the connection you need. Match the operation you selected.

variables
Values for the document. Optional.
Allowed values: an object whose keys match the variable names in query. A typical value is an id such as gid://shopify/Order/1.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the HTTP call succeeded.
Allowed values: the exact word ok when Shopify returns a status from 200 to 299. GraphQL can still return errors inside data while the HTTP status is success. Read the errors in data before you treat the step as done.

http_status
The status code from Shopify.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Orders and customers contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default order_create.
Allowed values: order_create, order_delete, order_get, order_list, order_update, product_create, product_delete, product_get, product_list, product_update, customer_get, inventory_adjust, fulfillment_create, trigger.

Access Token
Required. The Admin API access token. Sent as X-Shopify-Access-Token. Never log it. The app must have the scopes for the fields in your query.
Allowed values: the token for this shop.

Shop
Required. The shop subdomain only, without .myshopify.com.
Allowed values: the subdomain, such as example.

Api Version
Optional. The year-month Admin API version in the path. Default 2026-07.
Allowed values: a dated version such as 2026-07. Do not send unstable.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

Webhook Signing Secret
Optional. Required when operation is trigger. The app client secret used to check X-Shopify-Hmac-Sha256. Never log it.
Allowed values: the Shopify app client secret.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means query is missing, or variables do not match the document.

AUTH_FAILED means the token was rejected, the shop subdomain is wrong, or the token cannot read those fields.

RATE_LIMITED means Shopify asked you to slow down. Admin GraphQL also returns throttle status inside a successful body. Check data when the call looks slow.

A name that starts with HTTP_ and a status number means Shopify returned an error status. Read http_status. A 200 response can still contain GraphQL errors in data.

REQUEST_FAILED means the call did not finish, such as a timeout.
