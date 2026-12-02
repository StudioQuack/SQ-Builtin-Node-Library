GOOGLE SEARCH CONSOLE

What this node is for

Official Search Console API: Webmasters v3 (www.googleapis.com/webmasters/v3) for sites,
sitemaps, searchAnalytics; Search Console v1 URL Inspection
(searchconsole.googleapis.com). Auth: OAuth access token as Bearer (customer supplies a
current token). Scope webmasters.readonly or webmasters. site.add adds the property to
the user's list, it does not complete verification.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the OAuth access token on the Authorization header, with the prefix
Bearer.

Calls go to https://.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 60
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

site.list
List properties the user can access. The node calls GET
https:/www.googleapis.com/webmasters/v3/sites.

site.add
Add a site resource (verification still required). The node calls PUT
https:/www.googleapis.com/webmasters/v3/sites/{siteUrl}. Text in braces is filled from
the setting or the input field with that name. Required: siteUrl.

searchAnalytics.query
Clicks/impressions/CTR/position. The node calls POST
https:/www.googleapis.com/webmasters/v3/sites/{siteUrl}/searchAnalytics/query. Text in
braces is filled from the setting or the input field with that name. Required: siteUrl,
startDate, and endDate. The body also includes dimensions, type, dimensionFilterGroups,
aggregationType, rowLimit, startRow, and dataState when those values are set.

sitemap.list
Listed sitemaps. The node calls GET
https:/www.googleapis.com/webmasters/v3/sites/{siteUrl}/sitemaps. Text in braces is
filled from the setting or the input field with that name. Required: siteUrl. The query
string includes sitemapIndex.

sitemap.submit
Submit sitemap URL. The node calls PUT
https:/www.googleapis.com/webmasters/v3/sites/{siteUrl}/sitemaps/{feedpath}. Text in
braces is filled from the setting or the input field with that name. Required: siteUrl
and feedpath.

urlInspection.inspect
Indexing status for one URL. The node calls POST
https:/searchconsole.googleapis.com/v1/urlInspection/index:inspect. Required:
inspectionUrl and siteUrl. The body also includes languageCode when those values are
set.

Input port: input

This port is required. Send one object.
Per-operation fields. siteUrl is URL-prefix (https://www.example.com/) or
sc-domain:example.com; path-encoded. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: site.list, site.add, searchAnalytics.query, sitemap.list,
sitemap.submit, and urlInspection.inspect. Default is site.list.

siteUrl
Verified property string. Path-encoded. Falls back to config siteUrl. Required for
site.add, searchAnalytics.query, sitemap.list, sitemap.submit, and
urlInspection.inspect.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

startDate
searchAnalytics.query start YYYY-MM-DD (Pacific Time). Required for
searchAnalytics.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

endDate
searchAnalytics.query end YYYY-MM-DD inclusive. Required for searchAnalytics.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dimensions
date, query, page, country, device, searchAppearance, hour. Used when the operation is
searchAnalytics.query.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

type
web (default), image, video, news, discover, googleNews. Used when the operation is
searchAnalytics.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

rowLimit
1, 25000; default 1000; cap 5000 in this node. Used when the operation is
searchAnalytics.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

startRow
Offset for searchAnalytics.query. Used when the operation is searchAnalytics.query.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

dataState
final (default), all, hourly_all. Used when the operation is searchAnalytics.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

feedpath
Full sitemap URL for sitemap.submit (path-encoded). Required for sitemap.submit.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sitemapIndex
Optional parent sitemap index when listing children. Used when the operation is
sitemap.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

inspectionUrl
Absolute URL for urlInspection.inspect. Must belong to siteUrl. Required for
urlInspection.inspect.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

languageCode
Optional inspect language, e.g. en-US. Used when the operation is urlInspection.inspect.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

dimensionFilterGroups
[{ groupType: "and", filters: [{ dimension, operator, expression }] }]. Used when the
operation is searchAnalytics.query.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

aggregationType
auto, byPage, byProperty, byNewsShowcasePanel. Used when the operation is
searchAnalytics.query.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. HTTP 403 often means site
not verified.

status
HTTP status.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Search Analytics query strings can be personal, do not log row keys.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: site.list, site.add, searchAnalytics.query, sitemap.list,
sitemap.submit, and urlInspection.inspect. Default is site.list.

OAuth access token
Stored as access_token. Google OAuth access token. Scope
https://www.googleapis.com/auth/webmasters.readonly or webmasters. Customer supplies a
current token. Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Site URL
Stored as siteUrl. Default property URL or sc-domain: when INPUT omits siteUrl.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 60
(searchAnalytics).
Optional. The value is a number.
Allowed values: a number. Default is 60.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.
