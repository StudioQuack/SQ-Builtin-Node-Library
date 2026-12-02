FLICKR

What this node is for
This node uses the official Flickr REST (api_key query, format=json&nojsoncallback=1).
photo_search, photo_get, people_get. Flickr API.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.flickr.com. The node sends Api Key as a query parameter. A successful call returns
status ok, the HTTP status, and the provider body in data. Listen or trigger operations wait for
an incoming event instead of calling out. The provider first sends a challenge that this node
answers.

Operations

photo_search
The node sends GET /services/rest?method=flickr.photos.search&format=json&nojsoncallback=1. No
extra field is required.

photo_get
The node sends GET /services/rest?method=flickr.photos.getInfo&format=json&nojsoncallback=1.
Required: photo_id.

people_get
The node sends GET /services/rest?method=flickr.people.getInfo&format=json&nojsoncallback=1.
Required: user_id.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: photo_search, photo_get, people_get, trigger.
Example: 'photo_search'.
Optional. Text.
Allowed values: photo_search (Photo Search), photo_get (Photo Get), people_get (People Get),
trigger (Trigger (Incoming)).

text
Free-text search. Example: lighthouse. Used by photo_search.
Optional. Text.

tags
Comma tags. Example: sunset,ocean. Used by photo_search.
Optional. Text.

license
Flickr licence id. Example: 4 (CC BY). Used by photo_search.
Optional. Text.

per_page
Page size. Example: 20. Used by photo_search.
Optional. A number.

page
1-based. Example: 1. Used by photo_search.
Optional. A number.

photo_id
photo_get REQUIRED. Example: 123456789. Required for photo_get.
Optional. Text.

user_id
NSID for people_get / search. Example: 132365033@N08. Required for people_get.
Optional. Text.

sort
photo_search sort. Accepted values: date-posted-asc, date-posted-desc, date-taken-asc,
date-taken-desc, interestingness-desc, interestingness-asc, relevance. Used by photo_search.
Optional. Text.

min_upload_date
photo_search min_upload_date unix timestamp. Used by photo_search.
Optional. Text.

extras
photo_search extras, comma-separated (url_o, owner_name, ...). Used by photo_search.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on HTTP 2xx. Accepted values: 'ok'. Absent on failure. Example: 'ok'.
Optional. Text.

http_status
HTTP status from the provider. Example: 200.
Optional. A number.

data
Parsed JSON body (or raw text if not JSON). Example: provider object.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: photo_search, photo_get,
people_get, trigger. Example: 'photo_search'.
Required. A choice.
Allowed values: photo_search (Photo Search), photo_get (Photo Get), people_get (People Get),
trigger (Trigger (Incoming)).

Api Key
Flickr API key (query api_key). Public read. Commercial use may need Flickr permission.
https://www.flickr.com/services/api/ Store this as a secret. Do not send it on the input.
Required. A secret.

Timeout Seconds
Connect+read timeout seconds. Default 25. 0 or less falls back to 25. Example: 25.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
