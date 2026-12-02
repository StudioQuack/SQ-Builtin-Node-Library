STAMPED

What this node is for
This node lists reviews, creates a review, and reads NPS for a Stamped store. It uses the Reviews V2 calls. Stamped also documents a V3 API for Loyalty 2.0. This node does not call that V3 API.

How it works
Calls go to https://stamped.io. The store hash is in the path for the dashboard calls. Review list is GET /api/v2/ and the store hash /dashboard/reviews. NPS is GET /api/v2/ and the store hash /dashboard/nps/. A new review is POST /api/reviews3.

This node signs dashboard calls with HTTP Basic. The API key is the username and the API secret is the password. Stamped's current overview says to send a private key in the header stamped-api-key, together with the shop id. This node does not send that header. It sends Basic authentication, because that is how the node is defined.

The public create call can also take apiKey and sId on the query string. Prefer the stored API key. If you send apiKey on the input, that input value is the one that is used.

There is no webhook listener on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: review_list, review_create, nps.

search
Text to search in the dashboard review list. Optional. Sent on review_list.
Allowed values: text. Leave it empty to skip the filter.

rating
A rating filter for the list. Optional. Sent on review_list.
Allowed values: text the dashboard list accepts. Leave it empty to skip the filter.

state
A state filter for the list. Optional. Sent on review_list.
Allowed values: text the dashboard list accepts. Leave it empty to skip the filter.

page
Which page of reviews to read. Optional. Sent on review_list.
Allowed values: a number.

apiKey
A public storefront key on the create query. Optional. Sent on review_create. Prefer the Api Key setting. If this input is set, it wins over the setting of the same name.
Allowed values: text.

sId
The store id on the create query. Optional. Sent on review_create. Use the Store Hash setting when that value is your store id.
Allowed values: the store id.

email
The reviewer email. Optional on the port. Required for review_create. This is personal data. Do not log it.
Allowed values: an email address.

author
The name shown on the review. Optional. Sent on review_create.
Allowed values: text.

reviewRating
The star rating. Optional on the port. Required for review_create. The stored default is 0, which is not a valid star rating.
Allowed values: a number from 1 to 5.

reviewTitle
The review title. Optional. Sent on review_create.
Allowed values: text.

reviewMessage
The review text. Optional on the port. Required for review_create.
Allowed values: text.

productId
The product the review is about. Optional. Sent on review_create.
Allowed values: the product id in the store.

productName
The product name. Optional. Sent on review_create.
Allowed values: text.

productSKU
The product SKU. Optional. Sent on review_create.
Allowed values: text.

location
Where the reviewer is. Optional. Sent on review_create.
Allowed values: text.

dateCreated
When the review was written, for a backfill. Optional. Sent on review_create.
Allowed values: an ISO date and time, such as 2026-01-15T12:00:00Z.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Stamped returns a status from 200 to 299.

http_status
The status code from Stamped.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Reviews contain names and email addresses. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default review_list.
Allowed values: review_list, review_create, nps.

Api Secret
Required. The private secret. Sent as the HTTP Basic password. Never log it.
Allowed values: the private API secret from Stamped.

Api Key
Required. Sent as the HTTP Basic username. Also used as the public key when the create input does not set apiKey.
Allowed values: the API key from the Stamped dashboard, under review integrations.

Store Hash
Required. The shop id in the dashboard path, and the usual sId for a new review.
Allowed values: the ShopId or store hash from Stamped.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the secret is removed from the message.

INVALID_INPUT means a create is missing email, reviewRating, or reviewMessage, or the rating is outside 1 to 5.

AUTH_FAILED means the key, the secret, or the store hash was rejected. This node uses Basic authentication, not the stamped-api-key header described on the Stamped overview.

RATE_LIMITED means Stamped asked you to slow down.

A name that starts with HTTP_ and a status number means Stamped returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
