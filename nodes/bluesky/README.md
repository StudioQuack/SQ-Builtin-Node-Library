BLUESKY SEARCH

What this node is for
This node searches public Bluesky posts, searches people, and reads one author's feed. It is read only. It does not post, like, or reply. You own the Bluesky credentials stored for this node, and you have to follow Bluesky's terms and rate limits.

How it works
The Bluesky HTTP API reference documents these reads as app.bsky.feed.searchPosts, app.bsky.actor.searchActors, and app.bsky.feed.getAuthorFeed. Unauthenticated reads can use the public AppView at https://public.api.bsky.app. That is what this node does when both the handle and the app password are empty. The public AppView can answer HTTP 403 while Bluesky is reducing load.

When both the handle and the app password are set, the node creates a session with POST https://bsky.social/xrpc/com.atproto.server.createSession and then calls https://api.bsky.app/xrpc with Authorization Bearer and the access token. It does not fall back to the public host on that path. The official reference also describes sending authenticated reads through the account's own personal data server. This node calls https://api.bsky.app instead. The token is used for this run only. It is not cached and it is not written to the output.

Choose search_posts, search_actors, or get_author_feed. Any other action does not call Bluesky. The output error says to use one of those three names.

Pass the cursor from the previous output back as the next input cursor until the cursor is null. Do not mix cursors across actions.

A successful call returns status ok plus posts or actors, a count, and a cursor. A failed call raises a workflow error, or returns an error on the output when the action or a required field is missing before the HTTP call.

Input port: input
This port is required. Send one object.

action
Which search to run. Optional. Blank means search_posts.
Allowed values: search_posts, search_actors, get_author_feed. The names are case sensitive. search_posts calls app.bsky.feed.searchPosts and needs query. search_actors calls app.bsky.actor.searchActors and needs query. get_author_feed calls app.bsky.feed.getAuthorFeed and needs actor.

query
The search text for search_posts and search_actors. It is sent as the XRPC parameter q. If query is blank, the node also reads a field named q. q is not its own field in the form. get_author_feed ignores query.
Allowed values: a search string. A phrase such as workflow automation is valid. Blank on search_posts or search_actors fails that action before the call.

sort
How search_posts ranks posts. Ignored by the other two actions. Optional.
Allowed values: latest or top. Blank means latest, which is newest first. top ranks by engagement. Any other string is forwarded to Bluesky and the AppView may reject it.

since
The inclusive start of the search_posts time window. Ignored by the other actions. Optional. Blank omits the filter.
Allowed values: a date YYYY-MM-DD, or an ISO-8601 datetime. A date expands to UTC midnight on that day. Bluesky rejects a bare date, which is why this node expands it. A datetime is sent in UTC with milliseconds and a Z suffix. A value with no zone is treated as UTC.

until
The end of the search_posts time window. Ignored by the other actions. Optional. Blank omits the filter.
Allowed values: a date YYYY-MM-DD, or an ISO-8601 datetime. A date expands to UTC midnight on the next calendar day, so the named day is included. A datetime is sent as that instant, with no extra day. Use a full timestamp when the cutoff is a specific moment.

lang
A language filter for search_posts. Ignored by the other actions. Optional. Blank omits the parameter.
Allowed values: a two-letter ISO 639-1 code that searchPosts accepts, such as en, es, or ja.

limit
How many items to return. Optional. If you omit it, the Default Limit setting is used. That setting defaults to 50. Values above 100 are capped at 100, which is the XRPC maximum. Applies to all three actions.
Allowed values: a whole number from 1 to 100.

cursor
The pagination token from the previous page of the same action. Optional. Blank on the first page.
Allowed values: the cursor string from the previous output, unchanged. When the previous cursor is null or missing, there is no further page.

actor
Whose feed to read for get_author_feed. Ignored by the other actions. Required for that action.
Allowed values: a handle, including a custom-domain handle, or a DID. Example handle: user.bsky.social.

Output port: output
You receive this object when the call succeeds. The access token and the app password are never on this object.

status
The success flag. Required on success.
Allowed values: the exact word ok.

posts_returned
How many posts are in this page. Present for search_posts and get_author_feed.
Allowed values: a whole number from 0 up to the limit you asked for. Absent for search_actors and on failure.

actors_returned
How many actors are in this page. Present for search_actors only.
Allowed values: a whole number from 0 up to the limit. Absent for the post actions and on failure.

cursor
The token for the next page of this same action.
Allowed values: a non-empty opaque string, or null when this is the last page. Pass a non-empty string back as input cursor. Do not reuse it for a different action.

posts
The posts for search_posts and get_author_feed. Absent for search_actors.
Allowed values: a list. A search_posts item has uri, text, created_at, like_count, repost_count, reply_count, author_handle, author_display_name, indexed_at, and embed. embed is the AT Protocol embed object, or null. A get_author_feed item has uri, text, created_at, like_count, repost_count, reply_count, and author_handle. Counts are whole numbers and default to 0.

actors
The profiles for search_actors. Absent for the post actions.
Allowed values: a list. Each item has handle, display_name, description, followers_count, follows_count, posts_count, and avatar. avatar is a CDN address or an empty string. Counts are whole numbers and default to 0.

Settings

Bluesky Handle
The account identifier for createSession. Optional. Required together with the app password when you want the authenticated host. If both this and the app password are blank, the node uses the public AppView.
Allowed values: a handle, a custom-domain handle, or the email Bluesky accepts for login, after trimming spaces. Example: yourname.bsky.social. Create the app password in the Bluesky app settings.

Bluesky App Password
The app password exchanged for a short-lived access token. Optional. This is the app password, not the account login password. If it is blank, the node skips the session and uses the public API. Store it as a secret. It is never written to the output.
Allowed values: the app password string from Bluesky settings. A 401 from createSession means the handle or the app password is wrong.

Timeout (seconds)
How long to wait for createSession and for each search request. Optional. A missing, 0, or non-numeric value is treated as 25. A 429 or 403 can wait 2 seconds, then 4, then 6, on top of this budget.
Default: 25.
Allowed values: a positive whole number of seconds.

Default Limit
The page size when the input omits limit. Optional. The effective size is still capped at 100.
Default: 50.
Allowed values: a whole number. A non-numeric value is treated as 50.

When the call fails
The workflow raises an error for an error boundary event when the HTTP call fails. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Before the call, a bad action or a missing query or actor is reported on the output as an error and Bluesky is not called. search_posts and search_actors need query. get_author_feed needs actor.

A 401 on createSession means the handle or the app password is wrong. Generate an app password in the Bluesky settings and use that, not the login password. A 403 on the public host can mean Bluesky is reducing unauthenticated load. Set both credentials and retry. A 429 means you are over the rate limit. The node waits and retries a few times. Keep the cursor from the same action, and keep since and until in the shapes above.
