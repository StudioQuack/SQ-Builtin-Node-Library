GOOGLE SEARCH CONSOLE

What this node is for

This node lists and adds Search Console sites, queries search analytics, submits and lists sitemaps, and inspects a URL. Analytics and sitemaps use the Webmasters v3 host. URL inspection uses the Search Console v1 host. Auth: OAuth access token as Bearer (customer supplies a current token). Scope webmasters.readonly or webmasters.

How it works

The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

site.list
Sends GET https://www.googleapis.com/webmasters/v3/sites. No input field is required beyond the settings.

site.add
Sends PUT https://www.googleapis.com/webmasters/v3/sites/{siteUrl}. You must send siteUrl.

searchAnalytics.query
Sends POST https://www.googleapis.com/webmasters/v3/sites/{siteUrl}/searchAnalytics/query. You must send siteUrl, startDate, and endDate.

sitemap.list
Sends GET https://www.googleapis.com/webmasters/v3/sites/{siteUrl}/sitemaps. You must send siteUrl.

sitemap.submit
Sends PUT https://www.googleapis.com/webmasters/v3/sites/{siteUrl}/sitemaps/{feedpath}. You must send siteUrl and feedpath.

urlInspection.inspect
Sends POST https://searchconsole.googleapis.com/v1/urlInspection/index:inspect. You must send inspectionUrl and siteUrl.

Input port: input

This port is required. Send one object. Per-operation fields. siteUrl is URL-prefix (https://www.example.com/) or sc-domain:example.com; path-encoded. Do not put access_token here. Example: {"operation":"site.list"}.

operation
Overrides config operation when non-blank. EXACT: 'site.list' or 'site.add' or 'searchAnalytics.query' or 'sitemap.list' or 'sitemap.submit' or 'urlInspection.inspect'.
Optional. Text.
Allowed values: site.list, site.add, searchAnalytics.query, sitemap.list, sitemap.submit, or urlInspection.inspect.

siteUrl
Verified property string. Path-encoded. Falls back to config siteUrl.
Optional. Text. Required when you run site.add, searchAnalytics.query, sitemap.list, sitemap.submit, or urlInspection.inspect.
Allowed values: Text this field accepts. Leave it empty to omit it.

startDate
searchAnalytics.query start YYYY-MM-DD (Pacific Time).
Optional. Text. Required when you run searchAnalytics.query.
Allowed values: Text this field accepts. Leave it empty to omit it.

endDate
searchAnalytics.query end YYYY-MM-DD inclusive.
Optional. Text. Required when you run searchAnalytics.query.
Allowed values: Text this field accepts. Leave it empty to omit it.

dimensions
date, query, page, country, device, searchAppearance, hour.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

type
web (default), image, video, news, discover, googleNews.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

rowLimit
1 to 25000; default 1000; cap 5000 in this node.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

startRow
Offset for searchAnalytics.query.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

dataState
final (default), all, hourly_all.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

feedpath
Full sitemap URL for sitemap.submit (path-encoded).
Optional. Text. Required when you run sitemap.submit.
Allowed values: Text this field accepts. Leave it empty to omit it.

sitemapIndex
Optional parent sitemap index when listing children.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

inspectionUrl
Absolute URL for urlInspection.inspect. Must belong to siteUrl.
Optional. Text. Required when you run urlInspection.inspect.
Allowed values: Text this field accepts. Leave it empty to omit it.

languageCode
Optional inspect language, e.g. en-US.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

dimensionFilterGroups
[{ groupType: "and", filters: [{ dimension, operator, expression }] }].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

aggregationType
auto, byPage, byProperty, byNewsShowcasePanel.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. HTTP 403 often means site not verified. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Search Analytics query strings can be personal, do not log row keys.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank.
Required. Choice. Default is site.list.
Allowed values: site.list, site.add, searchAnalytics.query, sitemap.list, sitemap.submit, or urlInspection.inspect.

OAuth access token
Stored as access_token. Google OAuth access token (StudioQuack secret). Scope https://www.googleapis.com/auth/webmasters.readonly or webmasters. Customer supplies a current token. Never log or place on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Site URL
Default property URL or sc-domain: when input omits siteUrl.
Optional. Text. Required when you run site.add, searchAnalytics.query, sitemap.list, sitemap.submit, or urlInspection.inspect.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 60 (searchAnalytics). Keep below the daemon invoke budget.
Optional. Number. Default is 60.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
