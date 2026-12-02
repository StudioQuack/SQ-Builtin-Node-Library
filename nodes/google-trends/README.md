GOOGLE TRENDS SEARCH

What this node is for

This node compares search interest, ranks regions, lists related queries and topics, reads daily hot searches, or completes a seed term. Google publishes a Trends API alpha for approved testers. This node does not call that API. It calls the public Trends website, and only after Accept Google terms is yes. Opt-in unofficial connector: blocked unless setting accept_google_terms is true (operator accepts Google's Terms of Service at https://policies.google.com/terms; prefer official Google Ads API, Search Console API, or licensed data partners). Unofficial port of pytrends (no API key, no official Google Trends API).

How it works

Leave Accept Google terms off and the node does not contact Google. Turn it on only if you accept Google's Terms of Service. Then send keywords as a list of one to five strings, even for trending searches and suggestions. The default action is interest over time and the default window is now 7-d. Bursts can return HTTP 429. Google can change or block these unofficial endpoints.

Input port: input

This port is required. Send one object. One Google Trends query object delivered as the input (or the input. REQUIRED field: keywords (JSON array of 1 to 5 strings), required even for trending_searches and suggestions, matching this node. Optional: action, timeframe, geo, category, country, resolution. Unknown action fails with error listing the six names. Example: {"action":"interest_over_time","keywords":["studioquack","workflow engine"],"timeframe":"now 7-d","geo":"US"}.

action
Which unofficial Trends family to call after NID warmup. Omitted/empty defaults to 'interest_over_time'. EXACT accepted values : 'interest_over_time' (TIMESERIES widget then GET /api/widgetdata/multiline; relative interest 0 to 100 over timeframe, one series per keyword), 'related_queries' (RELATED_QUERIES widgets then GET /api/widgetdata/relatedsearches; per-keyword {top,rising} of {query,value}), 'related_topics' (RELATED_TOPICS widgets then same relatedsearches URL; per-keyword {top,rising} flattened maps with '_' like pandas json_normalize, e.g. topic.mid then topic_mid; empty lists are success when Google omits this widget for scraper sessions), 'interest_by_region' (GEO_MAP widget then GET /api/widgetdata/comparedgeo; geoName, geoCode, keyword values; rows with any keyword > 0; cap 50), 'trending_searches' (GET /hottrends/visualize/internal/data keyed by country pn; first 20 strings; still requires keywords), 'suggestions' (GET /api/autocomplete/{urlEncoded keywords[0]} then default.topics). Any other string fails: "Unknown action: {action}. Use interest_over_time, related_queries, related_topics, interest_by_region, trending_searches, or suggestions.". Example: 'interest_by_region'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

keywords
Search terms for Trends comparisonItem (and the autocomplete seed). REQUIRED JSON array of strings, this node fails if keywords is missing or not a list, including when action is trending_searches or suggestions. Each entry is trimmed; blanks dropped; more than 5 are cut to the first 5 (Google's compare limit). Series names in interest_over_time / interest_by_region match these strings. suggestions uses keywords[0] only. Example: ['AI automation','workflow platform']. Invalid: omitting the field, [], or a lone string 'AI automation' (must be a list).
Required. List.
Allowed values: A list.

timeframe
Window copied into every comparisonItem[].time and sent on POST /api/explore. Ignored by trending_searches and suggestions. Omitted/empty defaults to 'now 7-d'. EXACT Google Trends strings (spaces and case matter): 'now 1-H' (past hour), 'now 4-H', 'now 1-d', 'now 7-d' (default, past 7 days), 'today 1-m', 'today 3-m', 'today 12-m', 'today 5-y', 'all' (since 2004). Custom range: 'YYYY-MM-DD YYYY-MM-DD' (start then end, space-separated, inclusive calendar dates). Example: 'today 3-m'. Example custom: '2024-01-01 2024-06-30'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

geo
Geographic filter for comparisonItem[].geo on POST /api/explore (and thus every widget). Omitted or '' = worldwide. EXACT accepted values: ISO 3166-1 alpha-2 country codes, typically uppercase. Examples: 'US' (United States), 'GB' (United Kingdom), 'DE' (Germany), 'IN' (India), 'BR' (Brazil), 'JP' (Japan), 'CA' (Canada), 'AU' (Australia), 'FR' (France), 'MX' (Mexico). Google also accepts some subdivision codes such as 'US-CA' (not alpha-2; only when you know Trends supports that geo). Do not pass hottrends names like 'united_states' here, that belongs on country when action='trending_searches'. Example: 'US'.
Optional. Text.
Allowed values: ISO 3166-1 alpha-2 country codes, typically uppercase.

category
Google Trends category id sent as explore req.category (integer). Restricts interest to that vertical. Omitted/empty/non-numeric defaults to 0 (all categories). Accepted values: non-negative integers from the Trends category picker (same ids pytrends uses). 0 = all. Common ids: 5 = Computers & Electronics, 7 = Finance, 8 = Games, 12 = People & Society, 16 = Science, 18 = Shopping, 20 = Sports. Example: 5.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

country
Hot-trends payload key (pytrends pn) used ONLY when action='trending_searches'. Ignored by every other action. Omitted/empty defaults to 'united_states'. EXACT accepted values are the lowercase underscore English names Google uses as keys in GET /hottrends/visualize/internal/data, not ISO alpha-2. Common keys: 'united_states', 'united_kingdom', 'germany', 'france', 'canada', 'australia', 'india', 'japan', 'brazil', 'mexico', 'italy', 'spain', 'netherlands', 'south_korea', 'indonesia', 'turkey'. Example: 'germany'. Wrong: 'US' or 'United States' (those miss the JSON key).
Optional. Text.
Allowed values: are the lowercase underscore English names Google uses as keys in GET /hottrends/visualize/internal/data, not ISO alpha-2.

resolution
GEO_MAP request.resolution used ONLY when action='interest_by_region'. includeLowSearchVolumeGeos is always true . Omitted/empty defaults to 'COUNTRY'. EXACT accepted values (case-insensitive; sent uppercase): 'COUNTRY' (countries; typical when geo is worldwide), 'REGION' (states/provinces, strongest when geo='US'), 'CITY' (cities), 'DMA' (US Nielsen designated market areas; meaningful mainly when geo='US'). Any other string is forwarded as-is and Google may ignore it. Example: 'REGION'.
Optional. Text.
Allowed values: 'COUNTRY' (countries; typical when geo is worldwide), 'REGION' (states/provinces, strongest when geo='US'), 'CITY' (cities), 'DMA' (US Nielsen designated market areas; meaningful mainly when geo='US').

Output port: output

This port is required. You receive one object. Result object for the chosen action on failure. Success always includes status='ok'. interest_over_time / interest_by_region set data (and data_points or regions_returned). related_queries / related_topics set those objects keyed by keyword. trending_searches sets trending[]. suggestions sets suggestions[]. message appears when a data action has no rows. Example success: {"status":"ok","data_points":7,"data":[{"date":"2026-08-13","AI automation":88}]}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Outcome flag on success. EXACT value: 'ok'. Present on every successful action (including empty related_topics lists and 'No data returned.'). Absent when the payload is a failure object that only has error. Example: 'ok'.
Present on success. Text.
Allowed values: 'ok'.

data_points
Count of timeline rows. Set only when action='interest_over_time' and Google returned timelineData. Integer >= 1. Omitted when data is empty (message is set instead) and omitted for other actions. Example: 7 (now 7-d at daily resolution) or 168 (now 7-d at hourly resolution, depending on Google).
Present when the result includes it. Number.
Allowed values: A number.

data
Row array for interest_over_time and interest_by_region. interest_over_time: [{date:'YYYY-MM-DD' from unix timelineData.time in UTC, keyword: int}, ...], isPartial is dropped. interest_by_region: [{geoName, geoCode, keyword: int}, ...] sorted by geoName, only rows where any keyword value > 0, capped at 50. Empty array plus message='No data returned.' when Google sent no rows. Example over-time: [{"date":"2026-08-13","AI automation":88,"workflow platform":42}]. Example region: [{"geoName":"California","geoCode":"US-CA","AI automation":100}].
Present when the result includes it. List.
Allowed values: A list.

related_queries
Set when action='related_queries'. Object keyed by each input keyword. Each value is {top:[{query,value}], rising:[{query,value}]} from rankedList[0]/[1] rankedKeyword (query and value only). Missing widgets or empty rankedList then empty arrays for that keyword (not an error). Example: {"AI automation":{"top":[{"query":"ai tools","value":100}],"rising":[{"query":"agentic workflow","value":50}]}}.
Present when the result includes it. Object.
Allowed values: One object.

related_topics
Set when action='related_topics'. Object keyed by each input keyword. Each value is {top:[flattened maps], rising:[flattened maps]}. Nested topic objects are flattened with '_' (pandas json_normalize sep='_'), e.g. topic.mid then topic_mid, topic.title then topic_title, topic.type then topic_type, plus value/formattedValue/hasData/link when present. Google frequently returns no RELATED_TOPICS widget (or empty rankedList) for NID/scraper sessions, that is success with empty arrays, not error. Example: {"AI automation":{"top":[{"topic_mid":"/m/0mkz","topic_title":"Artificial intelligence","topic_type":"Topic","value":100}],"rising":[]}}.
Present when the result includes it. Object.
Allowed values: One object.

regions_returned
Length of data after non-zero filter and the 50-row cap. Set when action='interest_by_region' and geoMapData was non-empty (even if every row was zero then 0). Omitted when Google sent no geoMapData (message='No data returned.' instead). Integer 0 to 50. Example: 12.
Present when the result includes it. Number.
Allowed values: A number.

trending
Set when action='trending_searches'. Array of strings: first 20 entries under the country (pn) key of GET /hottrends/visualize/internal/data. If Google stores rows as nested arrays, the first cell of each row is used. Example: ["US election","Olympics","AI chatbot"]. Missing pn key fails with error naming the country.
Present when the result includes it. List.
Allowed values: A list.

suggestions
Set when action='suggestions'. Array copied from default.topics of GET /api/autocomplete/{keywords[0]}. Typical item shape: {mid, title, type} (Google entity mid, display title, entity type). Empty array when topics is missing. Example: [{"mid":"/m/0mkz","title":"Artificial intelligence","type":"Topic"}].
Present when the result includes it. List.
Allowed values: A list.

message
Informational success text when a data action has no rows. EXACT value used: 'No data returned.' Set with status='ok' and data=[] for empty interest_over_time timelineData or empty interest_by_region geoMapData. Not used for empty related_ lists (those are empty arrays under the keyword). Example: 'No data returned.'.
Present when the result includes it. Text.
Allowed values: used: 'No data returned.

Settings

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout in seconds applied to NID warmup, POST /api/explore, and widget/hottrends/autocomplete GETs (HTTPS connect + request timeout). Omitted, empty, or not positive falls back to 30 . Accepted values: positive integers. Raising this does not raise Google's unofficial ~30 req/hour quota. Example: 30. Example slow path: 60.
Optional. Number. Default is 30.
Allowed values: A number. Leave it empty to omit it.

Accept Google Terms of Service
Stored as accept_google_terms. Required opt-in before this node calls unofficial Google Trends HTTP endpoints. Default false: this node returns the error output port and does not contact Google. Set true only if you accept Google's Terms of Service (https://policies.google.com/terms) and will use Trends data solely as those terms allow. Prefer official Google products (Google Ads API, Search Console API) or licensed data partners. This flag is settings only, never an input port.
Optional. Yes or no. Default is no.
Allowed values: Yes or no.

When the call fails

If Accept Google terms is not yes, the node returns an error and does not call Google. A missing keywords list fails before the call. HTTP 429 means you sent too many requests. An empty chart can still succeed with status ok and the message No data returned.
