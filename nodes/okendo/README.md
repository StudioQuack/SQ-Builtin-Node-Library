Okendo

What this node is for
This node lists reviews, creates a review, and reads survey responses on the Okendo merchant API.

How it works
The node calls https://api.okendo.io/enterprise. It signs in with HTTP basic authentication. The username is the user id and the password is the API key. Both stay on the node. Every request also sends the header okendo-api-version. The default value is 2025-02-01.

Leave operation blank on the input to use the Operation setting.

review_list reads GET /reviews. It can send status, limit, and lastEvaluated. lastEvaluated is the cursor from the previous response, not a page number. The node describes status as a review status string. An example is approved.

review_create sends POST /reviews. This port has no body fields for that call. The node marks this operation as unverified on this surface. Read the response before you rely on it.

survey_get reads GET /surveys/{surveyId}/responses. surveyId is required.

A value of trigger is not an HTTP call. The operations you can select are the three above. Review bodies can contain personal data. Do not log them.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: review_list, review_create, survey_get.

status
A review status filter for review_list. Text. Optional. The node gives approved as an example. Send the status string Okendo documents for your account.

limit
How many reviews to return. Number. Optional. Example: 50. A stored 0 means you have not set a limit.

lastEvaluated
The cursor from a previous review_list response. Text. Optional. Send it to read the next page.

surveyId
The survey id. Text. Required for survey_get.

Output port: output
You receive this object when Okendo returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. This output field is not the review status filter.

http_status
Number. The HTTP status from Okendo. The key is not included.

data
Object. The parsed JSON body. It can contain order and review personal data. Do not log the values. The next cursor, when there is one, is in this object. Copy it into lastEvaluated.

Settings

Operation
Required. The call used when the input does not set operation.
Default: review_list.
Allowed values: review_list, review_create, survey_get.

Api Key
Required. Stored as api_key. The merchant API key, used as the basic-auth password. Store it as a secret.

Username
Required. Stored as username. The user id used as the basic-auth username.

Api Version
Optional. Stored as api_version. The value of the okendo-api-version header.
Default: 2025-02-01.
Allowed values: the dated version your Okendo account expects. The node default is 2025-02-01.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number uses that same default.
Allowed values: a positive number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means surveyId is missing on survey_get. AUTH_FAILED means the username or key was rejected, or the account cannot use the merchant API. RATE_LIMITED means Okendo throttled the call. An error named HTTP_ and a status code means Okendo returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A wrong api version header is rejected. review_create has no fields on this node, so a create that needs a body will not succeed until the product accepts those fields. A stale lastEvaluated cursor fails the next page. Do not log review text or order details from data.
