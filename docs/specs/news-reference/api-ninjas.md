API NINJAS

What this node is for
This node gets quotes, trivia, facts, jokes, riddles, and one bucket-list item from API Ninjas. It is a small slice of that catalog, not every API Ninjas product. Quotes can be someone else's copyright. Do not treat them as text you own.

How it works
Calls go to https://api.api-ninjas.com. The key is sent in the header X-Api-Key, which the quotes page requires. Quotes are GET /v2/quotes. Trivia, facts, jokes, and riddles are GET /v1/ and that name. Bucket list is GET /v1/bucketlist with no query on this node.

The quotes page also offers exclude categories, a work filter, and other paging. This node sends categories, author, and limit only.

Commercial use needs a paid API Ninjas plan. Limit is often a premium feature on the quotes page.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: quotes, trivia, facts, jokes, riddles, bucketlist.

categories
Which quote categories to include. Optional. Sent on quotes. The quotes page treats a comma-separated list as categories the quote must match.
Allowed values: text, such as wisdom,success. Leave it empty for no category filter.

author
A quote author filter. Optional. Sent on quotes. The quotes page says this is a partial match.
Allowed values: text, such as Einstein.

category
A trivia category. Optional. Sent on trivia.
Allowed values: text, such as general.

limit
How many results to ask for. Optional. Sent on quotes, trivia, facts, jokes, and riddles. The stored default is 0. The quotes page marks limit as optional and premium.
Allowed values: a number, such as 1. Leave 0 only if you mean not to send a useful count.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when API Ninjas returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from API Ninjas.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the raw text when it is not JSON.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default quotes.
Allowed values: quotes, trivia, facts, jokes, riddles, bucketlist.

Api Key
Required. Sent as X-Api-Key. Never log it.
Allowed values: the key from API Ninjas. A free key may reject commercial use or a limit.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a category or limit is not in the form that call accepts.

AUTH_FAILED means the key was rejected or the plan does not include that call.

RATE_LIMITED means API Ninjas asked you to slow down.

A name that starts with HTTP_ and a status number means API Ninjas returned an error status. Read http_status. A premium limit on a free key is a common cause.

REQUEST_FAILED means the call did not finish, such as a timeout.
