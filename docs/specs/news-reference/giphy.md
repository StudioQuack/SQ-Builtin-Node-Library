GIPHY

What this node is for
This node searches GIFs, reads trending GIFs, translates a phrase into a GIF, picks a random GIF, and reads one GIF by id. It uses the GIPHY GIF API only. There are no sticker calls. Do not scrape giphy.com.

How it works
Calls go to https://api.giphy.com. The key is sent as the query api_key, which the endpoint page requires. Search is GET /v1/gifs/search. Trending is GET /v1/gifs/trending. Translate is GET /v1/gifs/translate. Random is GET /v1/gifs/random. One GIF is GET /v1/gifs/ and the id.

The endpoint page says rating accepts g, pg, pg-13, and r, and that omitting it returns every rating. It says the default limit is 25. A beta key is about 100 calls an hour, and one table on that page caps limit at 50 for a beta key.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, trending, translate, random, gif_get.

q
The search words. Optional on the port. Required for search. Maximum 50 characters.
Allowed values: text, such as cheeseburgers.

s
The phrase to translate into a GIF. Optional on the port. Required for translate.
Allowed values: text, such as excited.

limit
How many GIFs to return. Optional. Sent on search and trending. The stored default is 0. The endpoint page defaults this to 25.
Allowed values: a number. A beta key may be capped at 50.

offset
How many GIFs to skip. Optional. Sent on search and trending. The stored default is 0.
Allowed values: a number.

rating
The content rating. Optional. Sent on search, trending, translate, and random.
Allowed values: g, pg, pg-13, or r. Leave it empty to receive every rating, which is what the endpoint page does when rating is omitted.

lang
The search language. Optional. Sent on search.
Allowed values: an ISO 639-1 code, such as en.

tag
A tag for a random GIF. Optional. Sent on random.
Allowed values: text, such as cats.

gif_id
The GIF to read. Optional on the port. Required for gif_get.
Allowed values: the GIPHY id.

bundle
Which renditions to return. Optional. Sent on search. The endpoint page uses this to limit renditions.
Allowed values: messaging_non_clips, sticker_layering, or clips_grid_picker.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when GIPHY returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from GIPHY.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. It contains GIF metadata and image addresses, not a promise you can republish the file however you like.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, trending, translate, random, gif_get.

Api Key
Required. Sent as the query api_key. Never log it.
Allowed values: the key from the GIPHY developer dashboard.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means search is missing q, translate is missing s, gif_get is missing gif_id, q is longer than 50 characters, or rating or bundle is not one of the values above.

AUTH_FAILED means the key was rejected.

RATE_LIMITED means GIPHY asked you to slow down. A beta key is about 100 calls an hour.

A name that starts with HTTP_ and a status number means GIPHY returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
