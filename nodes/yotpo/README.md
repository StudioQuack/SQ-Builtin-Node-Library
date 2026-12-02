YOTPO

What this node is for

Reviews/UGC on api.yotpo.com. Official review list wants query utoken (OAuth from POST
/oauth/token minted outside StudioQuack). This node sends config utoken as query utoken.
loyalty_adjust calls the Loyalty host https://loyalty.yotpo.com/api/v2/points/adjust
with headers X-GUID / X-API-KEY from config loyalty_guid / loyalty_api_key. Moderate UGC
before republish. https://apidocs.yotpo.com/reference/retrieve-all-reviews

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.yotpo.com. The Utoken setting is sent as the query parameter
utoken. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings. A listen or trigger operation does not call the vendor. The input port is not
used. Set the webhook key. The event starts a message event. The current Core API
creates a token with POST /core/v3/stores/{store_id}/access_tokens and sends it in the
X-Yotpo-Token header. The older POST /oauth/token returns that same token. This node
does not mint the token. It sends the utoken setting as the query parameter utoken.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

review_list

GET https://api.yotpo.com/v1/apps/{app_key}/reviews. No input field is marked required.
Path fields: app_key. Query fields: page, count, and since_id.

review_create

POST https://api.yotpo.com/v1/widget/reviews. Requires sku, email, review_content, and
review_score. Body fields: app_key, sku, product_title, product_url,
product_description, product_image_url, display_name, email, review_title,
review_content, review_score, domain, is_incentivized, and incentive_type. Field
placement: app_key is sent as appkey.

order_send

POST https://api.yotpo.com/core/v3/stores/{app_key}/orders. No input field is marked
required. Path fields: app_key. Body fields: orders.

loyalty_adjust

POST https://api.yotpo.com/api/v2/points/adjust. No input field is marked required. Body
fields: customer_email, customer_id, point_adjustment_amount, and history_title. This
call also sends X-GUID is {loyalty_guid} and X-API-KEY is {loyalty_api_key}.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One official
API operation. Secrets stay in settings.

operation

Official API verb. Accepted values: review_list or review_create or order_send or
loyalty_adjust or trigger. Blank uses settings.operation. Optional.
Allowed values: review_list, review_create, order_send, loyalty_adjust, and trigger.

page

review_list page (1-based). Example: 1. Max 100 reviews per page via count. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

count

review_list page size. Default 10, max 100. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

since_id

review_list: return reviews after this review id. Example: 123456789. Optional.
Allowed values: text.

app_key

Yotpo store id (appkey). review_create body field appkey (config app_key is the
fallback). Also the path {app_key} on review_list and order_send. Example: your store
id. Optional here. Required for review_list and order_send.
Allowed values: text.

sku

Product id for review_create. Alphanumeric plus _ and -. Use yotpo_site_reviews for a
site review. Required. Example: PHONE-1. Optional here. Required for review_create.
Allowed values: text.

product_title

Product title for review_create. Required by Yotpo widget docs. Example: Phone.
Optional.
Allowed values: text.

product_url

Product URL for review_create. Required by Yotpo widget docs. Example:
https://shop.example/phone. Optional.
Allowed values: text.

product_description

Optional product description for review_create. Optional.
Allowed values: text.

product_image_url

Optional product image URL for review_create. Optional.
Allowed values: text.

display_name

Reviewer display name for review_create. Required unless a reviewer token is used.
Example: John Smith. Optional.
Allowed values: text.

email

Reviewer email for review_create. Required unless a reviewer token is used. PII, do not
log. Example: ada@example.com. Optional here. Required for review_create.
Allowed values: text.

review_title

Review title for review_create. Example: Great Phone. Optional.
Allowed values: text.

review_content

Review body for review_create. Required. Example: It's really good. Optional here.
Required for review_create.
Allowed values: text.

review_score

Star score from 1 to 5 for review_create. Required. Example: 5. Optional here. Required
for review_create.
Allowed values: a number from 1 to 5.

domain

Account domain for review_create. Example: shop.example. Optional.
Allowed values: text.

is_incentivized

review_create. true when the review came from a sample, coupon, or loyalty reward.
Optional.
Allowed values: true or false.

incentive_type

review_create when is_incentivized. Accepted values: free_product or coupon or
loyalty_points or paid_promotion or employee_review or other. Optional.
Allowed values: free_product, coupon, loyalty_points, paid_promotion, employee_review, and other.

orders

Core v3 order array for order_send POST /core/v3/stores/{app_key}/orders. Each item:
{order_id, order_date, customer:{email,first_name,last_name},
line_items:[{sku,name,quantity}]}. https://apidocs.yotpo.com/ Optional.
Allowed values: a list.

customer_email

Loyalty points adjust: customer email. PII, do not log. Used on loyalty_adjust. Official
Loyalty host is loyalty.yotpo.com (see LEFT). Optional.
Allowed values: text.

customer_id

Loyalty points adjust: Yotpo customer id. loyalty_adjust. Optional.
Allowed values: text.

point_adjustment_amount

Signed point delta for loyalty_adjust. Example: 100 or -25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

history_title

Loyalty history title for loyalty_adjust. Example: Workflow bonus. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. status=ok + data on 2xx. Inbound webhook
events (:listen) emit normalized event data on output. Secrets never present. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status. Never includes secrets. Optional.
Allowed values: a number.

data

Parsed JSON body. May contain order PII, do not log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Accepted values: review_list or review_create or order_send or loyalty_adjust or
trigger. Required.
Allowed values: review_list, review_create, order_send, loyalty_adjust, and trigger.
Default: review_list.

App Key

Yotpo store / app key (path store_id). Required.
Allowed values: text.

Utoken

OAuth utoken minted outside StudioQuack via POST /oauth/token (app_key + store secret).
Sent as query utoken on review_list (official). Never log. Store this as a credential.
Do not send it on the input. Required.
Allowed values: a secret.

Loyalty GUID

Yotpo Loyalty & Referrals account GUID from Loyalty settings. Sent as header X-GUID on
loyalty_adjust (loyalty.yotpo.com) only; Reviews operations ignore it. Example:
aBcDeFgHiJkLmNoPqRsT12. Never log. Store this as a credential. Do not send it on the
input. Optional.
Allowed values: a secret.

Loyalty API Key

Yotpo Loyalty & Referrals API key from Loyalty settings (separate from the Reviews
utoken). Sent as header X-API-KEY on loyalty_adjust only. Required for loyalty_adjust.
Example: loyalty-api-key-placeholder. Never log. Store this as a credential. Do not send
it on the input. Optional.
Allowed values: a secret.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never
present. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
