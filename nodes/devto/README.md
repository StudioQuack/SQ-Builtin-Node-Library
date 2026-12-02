DEV.TO SEARCH

What this node is for
Browse and filter public DEV.to articles via the Forem REST API (https://dev.to/api). v0 is
deprecated; v1 is current and requires Accept: application/vnd.forem.api-v1+json
(https://developers.forem.com/api). DEV.to (Forem) - Tech Community Articles.

How it works
Choose articles or latest. Articles applies the tag, username, and popularity filters. Latest
returns recent articles and ignores those filters. The node calls the public DEV.to article
lists. A key is optional and, when set, is sent as the api-key header. Page and per page walk
the results. On success, status is ok, articles_returned is the count on this page, and articles
is the page. The Forem page says version 1 requires an Accept header of
application/vnd.forem.api-v1+json, and that version 0 is deprecated. This node's definition says
the call does not send that Accept header, and it requests /api/articles and
/api/articles/latest. Public article lists work without a key. An optional key is sent as the
api-key header.

Input port: input
This port is required. Send one object.

action
Which Forem list to fetch. Accepted values (case-sensitive, lowercase): 'articles', 'latest'.
'articles' (default when omitted or blank) GET https://dev.to/api/articles and applies
tag/tags/tags_exclude/username/top/state/collection_id. 'latest' GET
https://dev.to/api/articles/latest and ignores all tag/username/top/state/collection filters
(only page + per_page). Any other string fails with output.error 'Unknown action: {action}. Use
articles or latest.' Example: 'articles'.
Optional. Text.

tag
Tag filter for action='articles' only (ignored on 'latest'). Normalization: split on commas,
whitespace, or plus ([,\s+]+), lowercase, strip, drop empties. One remaining slug is sent as
Forem query param tag (the single-tag param that combines with top). Two or more slugs are sent
as tags joined with ', ' instead. Ignored entirely when tags is also present (tags wins even if
it normalizes empty). Example: 'python' or 'machine-learning'.
Optional. Text.

tags
Multi-tag filter for action='articles' only (ignored on 'latest'). When present, normalized
slugs are sent as Forem query param tags (joined with ', ') and the tag field is not sent. Same
normalization as tag (split on commas, whitespace, or plus; lowercase). Use this for an explicit
multi-tag search. Example: 'ai, python' or 'machine-learning+nlp' becomes tags=ai, python.
Optional. Text.

tags_exclude
Tags to exclude for action='articles' only (ignored on 'latest'). Normalized like tags and sent
as Forem tags_exclude when at least one slug remains after split/lowercase/strip. Empty/blank is
omitted. Example: 'discuss, watercooler'.
Optional. Text.

username
Forem author username for action='articles' only (ignored on 'latest'). Sent as query param
username. Forem rule: state is combinable ONLY with username . if state is set and this field is
omitted, state is skipped (avoids a Forem 404) and a helper warning is logged. Combinable with
tag/tags. Example: 'ben'.
Optional. Text.

top
Most-popular window in days for action='articles' only (ignored on 'latest'). When present and
truthy (non-zero / non-empty), sent as integer Forem param top (articles with the most reactions
in the last N days). Combinable with tag / tags. Forem does not combine top with state . do not
set both. Omitted when missing or 0. Example: 7 for the past week.
Optional. A number.

per_page
Page size. Default: instance config default_per_page (30). action='articles' (GET /api/articles)
caps at 1000; action='latest' (GET /api/articles/latest) caps at 100. The handler sends
min(per_page, that cap). Values above the cap are truncated, not rejected. Example: 30.
Optional. A number.

page
1-based page index sent on both actions. Default: 1 when omitted or blank. Combine with per_page
to walk results. Example: 1.
Optional. A number.

state
Forem article state for action='articles' only (ignored on 'latest'). Accepted values: 'fresh',
'rising', 'all'. 'fresh' = recent with few reactions; 'rising' = gaining traction; 'all' = no
extra state filter on that author's articles. Forem rule: combinable ONLY with username. If
username is missing, this field is NOT sent (prevents Forem 404) and a warning is logged. Do not
pair with top. Example: 'rising'.
Optional. Text.

collection_id
Forem series/collection id for action='articles' only (ignored on 'latest'). When present and
truthy, sent as integer query param collection_id. Omitted when missing or 0. Example: 12345.
Optional. A number.

Output port: output
This port is required. You receive one object.

status
Operation status. Accepted value 'ok' on success. Absent when the payload is a failure object
that only contains error. Do not treat a missing status as success. Example: 'ok'.
Required. Text.

articles_returned
Count of objects in articles[] for this page (not a site-wide total). Integer. Present on
success; absent on failure. Equals articles.length. Example: 10.
Optional. A number.

articles
Page of mapped article objects. action='articles' each object: id, title, description, url,
canonical_url, published_at, positive_reactions_count, comments_count, reading_time_minutes,
tag_list (list), author_name (user.name), author_username (user.username). action='latest' omits
canonical_url, reading_time_minutes, author_username (same as the Python node). Missing strings
default to '' and missing counts to 0. tag_list is copied from Forem (usually a string array).
Empty array when Forem returned []. Present on success.
Optional. A list.

Settings

API Key
Optional Forem / DEV.to API key from https://dev.to/settings/extensions (Generate API Key). When
non-blank, sent on every request as header api-key (literal header name . not Authorization, not
Bearer). Public list endpoints work with this empty; a key raises rate limits. Never logged,
never copied onto output, never placed in query strings. Leave empty for unauthenticated public
access. Type: string.
Optional. Text.

Timeout (seconds)
HTTP request timeout in seconds for each Forem GET (request timeout on the shared client).
Default: 25 when omitted or blank. A non-positive value is treated as 25 by the HTTP helper.
Keep this at or below the engine stateful request budget (typically 300s) or the engine fails
the node first. Example: 25.
Optional. A number.

Default Per Page
Default page size used when input.per_page is omitted. Default: 30. This is not the API cap:
action='articles' still sends min(n, 1000); action='latest' still sends min(n, 100). Example:
30.
Optional. A number.

When the call fails
On success, status is ok. A failure does not set status to ok. An action other than articles or
latest is rejected. Check the action, the page size, and the key if you set one. Articles caps
per page at 1000 and latest caps it at 100. Values above the cap are shortened, not rejected.
State is sent only when username is also set. Do not pair state with top.
