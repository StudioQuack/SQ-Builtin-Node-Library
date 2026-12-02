Reddit Search

What this node is for

Search Reddit posts and read subreddit listings for community intelligence. Purpose: pull titles, snippets, scores, and permalinks from Reddit into a workflow without a separate script. Official Data API Wiki ( unauthenticated traffic is blocked; OAuth2 is required (~100 QPM per client id, averaged over 10 minutes). Public JSON (no credentials; old.reddit.com then www.reddit.com) is deprecated and often 403-blocked. Register a 'script' app at commercial use needs a separate Reddit agreement ( revised 2026-07-20). EXACT actions: 'search' (default, full-text; optional subreddit scope) or 'listing' (hot/new/top/rising of one subreddit). Tokens, passwords, and client_secret are never logged or returned. Example input: {"action":"search","query":"workflow automation","subreddit":"artificial","sort":"relevance","time":"week","limit":25}. Use is subject to Reddit Developer Terms: Prefer OAuth2.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port.

Reddit blocks Data API traffic that is not authenticated with OAuth. Authenticated clients are limited to about 100 queries per minute, averaged over 10 minutes.

Input port: input

This port is required. Send one object. One Reddit operation. Purpose: choose search vs listing and pass query, subreddit, sort/time filters, page size, and optional pagination token after. Delivered as the input object (or currentNode.inputList targetPortValue=input). Required for search: query (alias q). Required for listing: subreddit. Example: {"action":"listing","subreddit":"artificial","listing":"hot","limit":25}.

action
Which Reddit operation to run. Purpose: full-text search vs a subreddit listing feed. 'search' (default) hits /search or /r/{subreddit}/search when subreddit is set. 'listing' hits /r/{subreddit}/{listing} and requires subreddit. Any other string fails with error "Unknown action: {action}. Use 'search' or 'listing'.". Example: 'search'.
Optional.
Allowed values: search or listing.

query
Full-text search string (Reddit search syntax is allowed, e.g. title:"workflow" self:yes). Purpose: the q= parameter for action=search. Required when action is 'search' (or omitted, which defaults to search). Alias: input field 'q' is used when query is blank. Missing both returns {"error":"query is required for search action."}. Ignored for action=listing. Example: 'workflow automation'.
Optional.
Allowed values: text.

subreddit
Subreddit name without the r/ prefix. Purpose: scope search (restrict_sr=true) or select the listing feed. Required when action is 'listing'; missing returns {"error":"subreddit is required for listing action."}. Optional for search (omit for site-wide search). Example: 'artificial'.
Optional.
Allowed values: text.

sort
Search-result sort (action=search only; sent as sort=). Purpose: rank hits by relevance vs activity. Default: 'relevance'. Other strings are forwarded to Reddit unchanged. Ignored for action=listing. Example: 'top'.
Optional.
Default: relevance.
Allowed values: relevance, hot, top, new, or comments.

time
Time window for search and for listing=top (sent as t=). Purpose: limit results to a recency bucket. Default: 'day'. Other strings are forwarded to Reddit unchanged. Example: 'week'.
Optional.
Default: day.
Allowed values: hour, day, week, month, year, or all.

limit
Maximum posts to return in this page (sent as limit=). Purpose: bound payload size. Default: 25. Capped at 100 (min(limit, 100)). Example: 25.
Optional.
Default: 25.
Allowed values: a number.

listing
Subreddit feed type when action is 'listing' (path /r/{subreddit}/{listing}). Purpose: pick Reddit's built-in ranking. Default: 'hot'. Any other value is treated as 'hot'. Ignored for action=search. Example: 'rising'.
Optional.
Default: hot.
Allowed values: hot, new, top, or rising.

after
Reddit listing pagination cursor (a fullname such as t3_abc123). Purpose: fetch the next page; send the previous output.after. Omitted or blank = first page. Example: 't3_1abcdef'.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Normalized Reddit listing. Purpose: success object {status, auth_mode, posts_returned, after, posts}. auth_mode is 'oauth' or 'public'. after is the next-page fullname (may be null). posts is an array of normalized post objects. This port never contains access_token, password, or client_secret. Example success: {"status":"ok","auth_mode":"public","posts_returned":2,"after":"t3_xyz","posts":[{"title":"Hello","permalink":" Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on success only. Purpose: confirm the Reddit call completed. Example: 'ok'.
Required.
Allowed values: on success: 'ok.

auth_mode
Which transport was used. Purpose: tell the workflow whether OAuth2 or public JSON answered. Omitted on error. Example: 'oauth'.
Optional.
Allowed values: oauth or public.

posts_returned
Count of objects in posts for this page (not a site-wide total). Purpose: pagination bookkeeping. Example: 25.
Optional.
Allowed values: a number.

after
Reddit fullname cursor for the next page (data.after). Purpose: pass through to the next invoke as input.after. Null/omitted when Reddit reports no further page. Example: 't3_1abcdef'.
Optional.
Allowed values: text.

posts
Normalized post rows from listing children[].data. Purpose: stable field names for downstream nodes. Each object has title, selftext (capped at 500 chars), url, permalink ( score (long), num_comments (long), created_utc, subreddit, author, is_self, link_flair_text (may be null). Example: [{"title":"Show HN:.","score":120,"subreddit":"artificial"}].
Optional.
Allowed values: a list.

title
This is inside posts. Post title. Purpose: headline for ranking or display. Empty string when Reddit omits it. Example: 'We replaced our cron jobs with a self-hosted workflow'.
Optional.
Allowed values: text.

selftext
This is inside posts. Self-post body, truncated to 500 characters (Python [:500]). Purpose: snippet without a huge payload. Empty for link posts. Example: 'We hit rate limits after.'.
Optional.
Allowed values: text.

url
This is inside posts. Outbound or Reddit URL on the post (data.url). Purpose: open the linked resource. Example: '.
Optional.
Allowed values: text.

permalink
This is inside posts. Canonical comments-page URL: + data.permalink. Purpose: cite the thread. Example: '.
Optional.
Allowed values: text.

score
This is inside posts. Net upvotes (long). Purpose: rank by community interest. Default 0 when missing. Example: 42.
Optional.
Allowed values: a number.

num_comments
This is inside posts. Comment count (long). Purpose: thread-activity filter. Default 0 when missing. Example: 18.
Optional.
Allowed values: a number.

created_utc
This is inside posts. UTC unix timestamp from Reddit (seconds, may be fractional). Purpose: recency sort downstream. 0 when missing. Example: 1710000000.
Optional.
Allowed values: a number.

subreddit
This is inside posts. Subreddit name without r/. Purpose: group results. Example: 'artificial'.
Optional.
Allowed values: text.

author
This is inside posts. Reddit username (no u/ prefix). Purpose: attribution. May be '[deleted]'. Example: 'spez'.
Optional.
Allowed values: text.

is_self
This is inside posts. True when the post is a text self-post; false for link posts. Purpose: filter content type. Default false when missing. Example: true.
Optional.
Allowed values: true or false.

link_flair_text
This is inside posts. Link flair label from Reddit. Purpose: topic tagging. May be null when the post has no flair. Example: 'Discussion'.
Optional.
Allowed values: text.

Settings

Client ID (Optional)
Reddit OAuth2 client id from a 'script' app. Purpose: switch from deprecated public JSON to oauth.reddit.com (~100 QPM). OAuth mode is used only when BOTH client_id AND client_secret are non-blank; otherwise public mode (often blocked). Never logged or returned. Example: 'AbCdEfGhIjKlMo'.
Optional.
Allowed values: text.

Client Secret (Optional)
Reddit OAuth2 client secret (shown when you click edit on the app at reddit.com/prefs/apps). Purpose: HTTP Basic with client_id against Required together with client_id for OAuth; ignored in public mode. Never logged or returned. Example: a 27-character secret from the apps page.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Reddit Username (Optional)
Reddit account username without u/. Purpose: password grant (grant_type=password) when BOTH username and password are set; otherwise the token request uses grant_type=client_credentials. Leave empty for app-only OAuth or public mode. Example: 'studioquack'.
Optional.
Allowed values: text.

Reddit Password (Optional)
Reddit account password for password grant (used only when username is also set). Purpose: user-context OAuth for a script app. If 2FA is enabled, append the TOTP as 'password:123456'. Never logged or returned. Leave empty for client_credentials or public mode. Example: 'hunter2:123456'.
Optional.
Allowed values: a secret. Do not put this value on the input port.

User Agent
HTTP User-Agent sent on every Reddit request (token, OAuth GET, and public GET). Purpose: satisfy Reddit's unique-UA rule; generic agents are rate-limited (429) or blocked. Format: 'platform:appid:version (by /u/yourusername)'. Default: 'StudioQuack:v1.0 (by /u/studioquack)'. Change this to your own Reddit username in production. Example: 'StudioQuack:mywf:v1.0 (by /u/yourname)'.
Optional.
Default: StudioQuack:v1.0 (by /u/studioquack).
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout in seconds (token POST and listing GET). Purpose: bound hangs. Default: 25. Values = 0 fall back to 25. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
