YOUTUBE SEARCH

What this node is for

Read-only YouTube Data API v3 node. Actions: search (GET /search), video_details (GET
/videos), channel_info (GET /channels), trending (GET /videos?chart=mostPopular).
Requires a Google Cloud API key with YouTube Data API v3 enabled, stored in
configuration api_key (password) and sent only as query parameter key=, never as a
header and never on an INPUT edge. Since 2026-06-01, default quota is 100 search.list
calls/day (own bucket, 1 unit per call), 100 videos.insert calls/day, and 10,000
units/day for all other methods (videos.list and channels.list cost 1 unit each). Quotas
reset midnight Pacific. https://developers.google.com/youtube/v3/determine_quota_cost.
Pagination: pass output.next_page_token back as input.pageToken. This node cannot post
comments (OAuth 2.0 user consent needs a separate write node). Timeout default 20
seconds. Use is subject to the YouTube API Services Terms of Service:
https://developers.google.com/youtube/terms/api-services-terms-of-service.

How it works

Set the action on the input. YouTube Search runs that action and returns the output
fields below. Keep credentials in the settings. The payload is in data. Choose an
action. The API key stays in settings and is sent only as the query parameter key.
Search, video details, and trending return video rows. Channel info returns a channel
object in data. Pass next_page_token back as pageToken to read another search page.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One invoke
object for a single YouTube Data API v3 call. choose action and supply that action's
fields. Accepted: a JSON object. Omit/null/non-object is treated as {} and then fails
the action's required-field check (search needs query or q, and so on). Do not put
api_key here. Example: {"action":"search","query":"workflow engine
comparison","maxResults":10,"order":"relevance"}.

action

select which YouTube Data API v3 method to call. Accepted values:(case-sensitive):
'search' (GET /search?part=snippet; default when this field is omitted or blank),
'video_details' (GET /videos?part=snippet,statistics,contentDetails), 'channel_info'
(GET /channels?part=snippet,statistics,brandingSettings), 'trending' (GET
/videos?part=snippet,statistics,contentDetails&chart=mostPopular). Any other string
fails with output.error "Unknown action: {action}. Use 'search', 'video_details',
'channel_info', or 'trending'.". Whitespace-only is treated as omitted → search.
Example: 'search'. Optional.
Allowed values: search, video_details, channel_info, and trending.

query

full-text search string sent as YouTube parameter q= when action='search'. REQUIRED for
search unless alias 'q' is non-blank (query wins if both are set). Accepted: any
non-empty Unicode string (YouTube search syntax such as intitle: is forwarded as-is).
Omit/blank on search, with q also blank, fails with output.error 'query is required for
search action.'. Ignored for video_details, channel_info, and trending. Example:
'workflow automation'. Optional.
Allowed values: text.

order

search.list sort order (action='search' only). Accepted values: 'relevance' (default
when omitted or blank), 'date', 'rating', 'viewCount', 'title'. Other strings are
forwarded and typically yield HTTP 400 on output.error. Ignored for non-search actions.
Example: 'date'. Optional.
Allowed values: relevance, date, rating, viewCount, and title.

maxResults

page size for action='search' and action='trending' (YouTube maxResults). Accepted:
integer. Default 25 when omitted or not numeric. Upper cap 50 (min(n, 50)); no lower cap
(0 is forwarded). Ignored for video_details and channel_info. Example: 10. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

publishedAfter

search.list publishedAfter filter (inclusive lower bound on video publish time).
Accepted: RFC 3339 / ISO 8601 timestamp as YouTube requires, e.g.
'2026-01-01T00:00:00Z'. Omit/blank = no lower bound (parameter not sent). Invalid
timestamps are forwarded and typically yield HTTP 400. Ignored for non-search actions.
Example: '2026-01-01T00:00:00Z'. Optional.
Allowed values: text.

video_ids

video id list for action='video_details'. Accepted: JSON array of strings, a
comma-separated string, or (if empty) the scalar video_id field. First 50 ids are sent
as videos.list id=. If video_ids is empty/omitted and video_id is also blank, fails with
output.error 'video_ids or video_id is required for video_details action.'. Extra ids
beyond 50 are dropped, not errored. Ignored for other actions. Example: ["dQw4w9WgXcQ"].
Optional.
Allowed values: a list.

channel_id

YouTube channel id (UC…) for action='channel_info' (REQUIRED) and as a search-scope
fallback when action='search' and channelId is blank. Accepted: a channel id string.
Blank on channel_info raises INVALID_INPUT; an unknown id raises an HTTP status code 404
'Channel not found: {id}'. Example: 'UC_x5XG1OV2P6uZZ5FSM9Ttw'. Optional.
Allowed values: text.

regionCode

ISO 3166-1 alpha-2 region. For action='trending' this is required by YouTube and
defaults to 'US' when omitted or blank. For action='search' it is optional (sent only
when non-blank). Accepted: YouTube-supported two-letter codes (US, GB, DE, BR, IN, …).
Invalid codes are forwarded and typically yield HTTP 400. Ignored for video_details and
channel_info. Example: 'US'. Optional.
Allowed values: text.
Default: 'US' when omitted or blank.

type

search.list type filter (action='search' only). Accepted values:YouTube documents:
'video' (default when omitted or blank), 'channel', 'playlist'. Other strings are
forwarded (HTTP 400 likely). When type='channel', video_id on each row may be empty and
url is ''. Ignored for other actions. Example: 'video'. Optional.
Allowed values: video, channel, and playlist.

video_id

single-id fallback for action='video_details' when video_ids is empty. Accepted: a
YouTube video id (typically 11 characters). Ignored when video_ids already has at least
one id. Omit/blank with empty video_ids → 'video_ids or video_id is required for
video_details action.'. Example: 'dQw4w9WgXcQ'. Optional.
Allowed values: text.

pageToken

YouTube search.list pageToken for the next (or previous) page. Accepted: the opaque
token from a previous output.next_page_token. Omit/blank = first page (parameter not
sent). Invalid tokens are forwarded and typically yield HTTP 400. Only used for
action='search'. Example: 'CAUQAA'. Optional.
Allowed values: text.

publishedBefore

search.list publishedBefore filter (exclusive upper bound). Accepted: RFC 3339 / ISO
8601, e.g. '2026-08-01T00:00:00Z'. Omit/blank = no upper bound. Invalid values forwarded
(HTTP 400 likely). Search only. Example: '2026-08-01T00:00:00Z'. Optional.
Allowed values: text.

relevanceLanguage

search.list relevanceLanguage (boost results in this language; not a hard filter).
Accepted: ISO 639-1 two-letter codes YouTube understands. Default 'en' when omitted or
blank (always sent). Invalid codes are forwarded. Search only. Example: 'en'. Optional.
Allowed values: text.

videoDuration

search.list videoDuration filter (YouTube only honors this when type='video'). Accepted
values: 'any' (or omit/blank, parameter not sent), 'short' (under ~4 minutes), 'medium'
(~4 to 20 minutes), 'long' (over ~20 minutes). Other strings are forwarded (HTTP 400
likely). Search only. Example: 'short'. Optional.
Allowed values: any, short, medium, and long.

categoryId

trending videoCategoryId (YouTube videos.list chart=mostPopular). As of Jul 2025
mostPopular is music/movies/gaming-oriented; pass a category for a specific chart.
Accepted: YouTube category id string. Common: '10' Music, '1' Film, '20' Gaming.
Omit/blank = no category filter (parameter not sent). Invalid ids are forwarded.
Trending only. Example: '10'. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Always present. Example success:
{"status":"ok","action":"search","query":"workflow","videos_returned":10,"total_results":1000000,"next_page_token":"CAUQAA","videos":[.]}.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

success marker. Accepted values:on a completed YouTube call: 'ok'. Also 'ok' when
channel_info finds no channel (see data.error). Absent when the node failed
before/during HTTP (missing api_key, unknown action, HTTP 4xx/5xx), those replies have
only error. Example: 'ok'. Required.
Allowed values: ok.

videos_returned

length of videos[] on this page (not the catalog total). Integer ≥ 0. Present for
search, video_details, and trending. Absent for channel_info and for error-only replies.
Example: 10. Optional.
Allowed values: a number.

videos

normalized video rows for search, video_details, and trending. Empty array if YouTube
returned no items. Absent for channel_info and for error-only replies. Description text
is capped at 500 characters. view_count/like_count/comment_count are 64-bit numbers
(YouTube strings can exceed 32-bit int). Example:
[{"video_id":"dQw4w9WgXcQ","title":"…","url":"https://www.youtube.com/watch?v=dQw4w9WgXcQ"}].
Optional.
Allowed values: a list.

video_id

Inside videos. YouTube video id. Search: id.videoId (empty when type=channel/playlist).
Details/trending: item.id. Example: 'dQw4w9WgXcQ'. Optional.
Allowed values: text.

title

Inside videos. snippet.title. Empty string when YouTube omitted it. Example: 'Never
Gonna Give You Up'. Optional.
Allowed values: text.

description

Inside videos. Example: 'The official video…'. Optional.
Allowed values: text.

channel_title

Inside videos. snippet.channelTitle. Example: 'Rick Astley'. Optional.
Allowed values: text.

channel_id

Inside videos. search uses id.channelId or snippet.channelId; video_details uses
snippet.channelId. Example: 'UC…'. Optional.
Allowed values: text.

published_at

Inside videos. snippet.publishedAt (RFC 3339). Example: '2009-10-25T06:57:33Z'.
Optional.
Allowed values: text.

thumbnail

Inside videos. snippet.thumbnails.high.url. Present on search rows only. Empty string if
high thumbnail missing. Example: 'https://i.ytimg.com/vi/…/hqdefault.jpg'. Optional.
Allowed values: text.

url

Inside videos. watch URL. Search: 'https://www.youtube.com/watch?v={video_id}' or ''
when video_id is empty. Details/trending: always concatenated even if id is empty.
Example: 'https://www.youtube.com/watch?v=dQw4w9WgXcQ'. Optional.
Allowed values: text.

tags

Inside videos. snippet.tags capped at 20 (video_details only). Empty array when YouTube
omitted tags. Example: ["music","pop"]. Optional.
Allowed values: a list.

category_id

Inside videos. snippet.categoryId (video_details only). Example: '10'. Optional.
Allowed values: text.

view_count

Inside videos. statistics.viewCount as a 64-bit integer (video_details and trending).
Missing/unparsable → 0. Example: 1500000000. Optional.
Allowed values: a number.

like_count

Inside videos. statistics.likeCount as 64-bit (video_details and trending). Hidden likes
→ 0. Example: 14000000. Optional.
Allowed values: a number.

comment_count

Inside videos. statistics.commentCount as 64-bit (video_details and trending). Disabled
comments → 0. Example: 2000000. Optional.
Allowed values: a number.

duration

Inside videos. contentDetails.duration ISO 8601 (video_details and trending). Example:
'PT3M33S'. Optional.
Allowed values: text.

definition

Inside videos. contentDetails.definition (video_details only). Typical YouTube values:
'hd', 'sd'. Example: 'hd'. Optional.
Allowed values: text.

action

echo of the action that ran. Accepted values: 'search' or 'video_details' or
'channel_info' or 'trending'. Absent on error-only replies. Example: 'search'. Optional.
Allowed values: search, video_details, channel_info, and trending.

query

echo of the search string actually sent as q= (action='search' only). Absent on other
actions and on error-only replies. Example: 'workflow automation'. Optional.
Allowed values: text.

total_results

pageInfo.totalResults from search.list (YouTube's estimate, not an exact count). Search
only. Missing pageInfo → 0. Example: 1000000. Optional.
Allowed values: a number.

next_page_token

YouTube nextPageToken to pass back as input.pageToken. Search only. JSON null when
YouTube omitted it (last page). Example: 'CAUQAA'. Optional.
Allowed values: text.

data

channel_info payload. On a hit: channel_id, title, description (capped 500), custom_url,
published_at, country, subscriber_count, video_count, view_count (counts are 64-bit). An
unknown id raises an HTTP status code 404 instead. Absent for other actions. Example:
{"channel_id":"UC_x5XG1OV2P6uZZ5FSM9Ttw","title":"Google for Developers"}. Optional.
Allowed values: an object.

channel_id (2)

Inside data. channels.list item.id. Example: 'UC_x5XG1OV2P6uZZ5FSM9Ttw'. Optional.
Allowed values: text.

title (2)

Inside data. snippet.title. Example: 'Google for Developers'. Optional.
Allowed values: text.

description (2)

Inside data. snippet.description capped at 500 characters. Example: 'Subscribe to
join…'. Optional.
Allowed values: text.

custom_url

Inside data. snippet.customUrl (handle). Empty when unset. Example: '@GoogleDevelopers'.
Optional.
Allowed values: text.

published_at (2)

Inside data. snippet.publishedAt. Example: '2007-08-23T00:00:00Z'. Optional.
Allowed values: text.

country

Inside data. snippet.country. Empty when hidden. Example: 'US'. Optional.
Allowed values: text.

subscriber_count

Inside data. statistics.subscriberCount as 64-bit. Hidden subscribers → 0. Example:
2300000. Optional.
Allowed values: a number.

video_count

Inside data. statistics.videoCount as 64-bit. Example: 5800. Optional.
Allowed values: a number.

view_count (2)

Inside data. statistics.viewCount as 64-bit. Example: 230000000. Optional.
Allowed values: a number.

region

echoed regionCode used for trending (default 'US'). Trending only. Example: 'US'.
Optional.
Allowed values: text.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

YouTube API Key

Google Cloud API key sent as query parameter key= on every YouTube Data API v3 request
(never an Authorization header, never logged, never placed on an INPUT edge). REQUIRED.
Empty/missing fails with output.error 'api_key is required. Get one from Google Cloud
Console with YouTube Data API v3 enabled.'. Accepted: a Google Cloud API key with
YouTube Data API v3 enabled; restrict the key to that API and to your daemon egress IPs.
Not a client secret, OAuth refresh token, or YouTube cookie. Default quota since
2026-06-01: 100 search.list calls/day (own bucket) plus 10,000 units/day for other
methods (https://developers.google.com/youtube/v3/determine_quota_cost). Example shape
(do not commit a real key): 'AIzaSy…'. Store this as a credential. Do not send it on the
input.
Allowed values: a secret.

Timeout (seconds)

per-call HTTP timeout (connect+read) for YouTube. Accepted: positive integers. Omit, 0,
negative, or non-numeric → 20. Values above the daemon sandbox request budget are still
capped by that budget. Example: 20. Slow-link example: 45. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 20.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Always present. Example
success:
{"status":"ok","action":"search","query":"workflow","videos_returned":10,"total_results":1000000,"next_page_token":"CAUQAA","videos":[.]}.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
