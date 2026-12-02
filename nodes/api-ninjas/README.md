API Ninjas

What this node is for

Official API Ninjas reference subset only: quotes (v2), trivia, facts, jokes, riddles, bucketlist (v1). Not the whole 140-API catalog.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the X-Api-Key header. The service address starts at https://api.api-ninjas.com. Quotes may be third-party copyright. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

quotes
Quotes. Method GET. Path /v2/quotes. Query fields: categories, author, and limit.

trivia
Trivia. Method GET. Path /v1/trivia. Query fields: category and limit.

facts
Facts. Method GET. Path /v1/facts. Query fields: limit.

jokes
Jokes. Method GET. Path /v1/jokes. Query fields: limit.

riddles
Riddles. Method GET. Path /v1/riddles. Query fields: limit.

bucketlist
Bucketlist. Method GET. Path /v1/bucketlist.

Input port: input

This port is required. Send one object. Per-invoke fields for API Ninjas. Do not put secrets here. Example: {"operation":"quotes"}.

operation
Overrides config operation. Accepted values: quotes, trivia, facts, jokes, riddles, bucketlist. Example: 'quotes'.
Optional.
Allowed values: quotes, trivia, facts, jokes, riddles, or bucketlist. Default is quotes.

categories
Quotes categories (comma). Example: wisdom,success.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

author
Quotes author filter. Example: Einstein.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

category
Trivia category. Example: general.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Result count (often premium). Example: 1.
Optional.
Allowed values: a number. Default is 0.

Output port: output

This port is required. You receive one object. the engine result: {status,http_status,data} on 2xx. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx.  Absent on failure. Example: 'ok'.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
HTTP status from the provider. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body (or raw text if not JSON). the engine places the provider payload here. Example: provider object.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: quotes, trivia, facts, jokes, riddles, bucketlist. Example: 'quotes'.
Required.
Allowed values: quotes, trivia, facts, jokes, riddles, or bucketlist. Default is quotes.

Api Key
API Ninjas X-Api-Key. Commercial use needs a paid plan. https://api-ninjas.com/
Required.
Allowed values: the secret value.

Timeout Seconds
Connect+read timeout seconds. Default 25. <=0 falls back to 25. Example: 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
