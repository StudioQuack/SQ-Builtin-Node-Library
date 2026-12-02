YOTPO

What this node is for
This node lists reviews, creates a review, sends orders into Yotpo, and adjusts loyalty points. Reviews and orders use api.yotpo.com. Loyalty points use a different host, loyalty.yotpo.com. Review the text before you publish it again anywhere else.

How it works
Review list is GET /v1/apps/ and the app key /reviews. The current Yotpo reviews page authenticates with the header X-Yotpo-Token and calls the store id a path parameter. This node does not send that header. It sends the token as the query parameter utoken, and it puts the app key in the path. That is how the node is defined. The reviews page also accepts since_date and deleted. This node does not send those.

The reviews page says a list returns at most 100 reviews, the default count is 10, and the data can lag by about an hour. The same limits are on this node. The call is limited by Yotpo to 5000 requests a minute for each app key.

A new review is POST /v1/widget/reviews. The app key is sent in the body as appkey.

Orders are POST /core/v3/stores/ and the app key /orders.

Loyalty adjust is POST https://loyalty.yotpo.com/api/v2/points/adjust. That call does not use the reviews token. It sends X-GUID from the loyalty GUID and X-API-KEY from the loyalty API key. Reviews calls ignore those two settings.

If you choose trigger, the node does not call Yotpo. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: review_list, review_create, order_send, loyalty_adjust, trigger.

page
Which page of reviews to read. Optional. Sent on review_list. The first page is 1.
Allowed values: a number.

count
How many reviews on the page. Optional. Sent on review_list. Default 10. Maximum 100.
Allowed values: a number from 1 to 100.

since_id
Where the review list should start. Optional. Sent on review_list. The reviews page describes this as the lowest id of the reviews that come back.
Allowed values: a review id.

app_key
The store id. Optional on the input. The App Key setting is the usual source. On review_create the value is sent in the body as appkey. On review_list and order_send it is the path.
Allowed values: the Yotpo store id.

sku
The product id for a new review. Optional on the port. Required for review_create.
Allowed values: letters, digits, underscore, and hyphen. Use yotpo_site_reviews for a review of the site rather than a product.

product_title
The product title on a new review. Optional. Yotpo widget docs require it.
Allowed values: text.

product_url
The product page on a new review. Optional. Yotpo widget docs require it.
Allowed values: an address.

product_description
A product description on a new review. Optional.
Allowed values: text.

product_image_url
A product image on a new review. Optional.
Allowed values: an address.

display_name
The name shown on the review. Optional. Required unless you are using a reviewer token, which this node does not send.
Allowed values: text.

email
The reviewer email. Optional on the port. Required for review_create unless a reviewer token is used. This node does not send a reviewer token, so send the email. This is personal data. Do not log it.
Allowed values: an email address.

review_title
The review title. Optional. Sent on review_create.
Allowed values: text.

review_content
The review text. Optional on the port. Required for review_create.
Allowed values: text.

review_score
The star score. Optional on the port. Required for review_create. The stored default is 0, which is not a valid score.
Allowed values: a number from 1 to 5.

domain
The account domain. Optional. Sent on review_create.
Allowed values: a hostname, such as shop.example.

is_incentivized
Whether the reviewer got something for the review. Optional. Sent on review_create. Default false.
Allowed values: true or false. True means a sample, a coupon, or a loyalty reward.

incentive_type
What the reviewer received. Optional. Sent on review_create when is_incentivized is true.
Allowed values: free_product, coupon, loyalty_points, paid_promotion, employee_review, or other.

orders
The orders to send. Optional. Sent on order_send.
Allowed values: a list. Each item has order_id, order_date, a customer with email, first_name, and last_name, and line_items. Each line item has sku, name, and quantity.

customer_email
The customer email for a points change. Optional. Sent on loyalty_adjust. This is personal data. Do not log it.
Allowed values: an email address.

customer_id
The Yotpo customer id for a points change. Optional. Sent on loyalty_adjust.
Allowed values: the loyalty customer id.

point_adjustment_amount
How many points to add or remove. Optional. Sent on loyalty_adjust. The stored default is 0.
Allowed values: a number. Positive adds points. Negative removes points.

history_title
The title stored on the loyalty history row. Optional. Sent on loyalty_adjust.
Allowed values: text, such as Workflow bonus.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Yotpo returns a status from 200 to 299.

http_status
The status code from Yotpo.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Reviews and orders contain personal data. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default review_list.
Allowed values: review_list, review_create, order_send, loyalty_adjust, trigger.

App Key
Required. The Yotpo store id, also called the app key. Used in the path for review list and order send, and as appkey on review create when the input does not set app_key.
Allowed values: the store id from Yotpo.

Utoken
Required on this node. A token minted outside this node with POST /oauth/token, using the app key and the store secret. Review list sends it as the query utoken. Never log it. The current reviews page shows a header named X-Yotpo-Token instead. This node still sends the query.
Allowed values: the utoken.

Loyalty GUID
Optional. Required in practice for loyalty_adjust. Sent as X-GUID on that call only. Reviews calls ignore it. Never log it.
Allowed values: the GUID from Yotpo Loyalty and Referrals settings.

Loyalty API Key
Optional on the form. Required for loyalty_adjust. Sent as X-API-KEY on that call only. This is not the reviews utoken. Never log it.
Allowed values: the loyalty API key from Loyalty settings.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the tokens are removed from the message.

INVALID_INPUT means a review is missing sku, email, review_content, or review_score, the score is outside 1 to 5, or count is above 100. Loyalty adjust needs the loyalty GUID, the loyalty API key, and a customer email or customer id.

AUTH_FAILED means utoken was rejected on a reviews call, or the loyalty GUID or loyalty API key was rejected on a points change. Mint a new utoken if the reviews list returns unauthorized. The node will still send it as a query parameter.

RATE_LIMITED means Yotpo asked you to slow down. Review list is capped at 5000 requests a minute for each app key.

A name that starts with HTTP_ and a status number means Yotpo returned an error status. Read http_status. An empty review list can also mean the hour lag on the reviews page, not a bad token.

REQUEST_FAILED means the call did not finish, such as a timeout. Loyalty and reviews are different hosts, so check which operation failed.
