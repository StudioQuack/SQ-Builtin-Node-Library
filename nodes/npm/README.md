npm

What this node is for
This node reads package metadata and search results from the public npm registry, and it can read or set a dist-tag.

How it works
The node calls https://registry.npmjs.org. The token is sent as a bearer token and stays on the node. Public reads do not need a token at npm. This node still requires the Token setting. Use a real token. dist_tag_set will fail without one, and it may also need a one-time password.

A scoped name must encode the slash as %2F. Example: @scope%2Fpkg.

Leave operation blank on the input to use the Operation setting.

package_get reads GET /{pkg}. pkg is required. The body is the package document: name, description, dist-tags, versions, and time.

package_versions reads the same path, GET /{pkg}. pkg is required. npm also offers GET /{package}/{version} for one version. This node does not call that path. The versions live in the package document.

package_search reads GET /-/v1/search. It sends text, size, and from. size defaults to 20 at npm and cannot be more than 250. from is how many hits to skip. The answer has objects, a total, and a score. You can put qualifiers in text, such as author:, maintainer:, scope:, keywords:, not:unstable, not:insecure, is:unstable, and is:insecure. npm also accepts quality, popularity, and maintenance weights from 0 to 1. This node does not send those three.

dist_tag_get reads GET /-/package/{pkg}/dist-tags. pkg is required. The body maps tag names to versions. latest is the usual tag.

dist_tag_set sends PUT /-/package/{pkg}/dist-tags/{tag}. pkg, tag, and version are required. The body is the version as a JSON string, including the quote characters, such as the characters quote, 1.2.3, quote. If the value leaves without those quotes, npm will not accept it. When the token uses two-factor authentication for writes, send otp. It is placed in the header npm-otp.

Input port: input
This port is required. Send one object. Do not put the token or the one-time password in a place that gets logged. otp is a field on this port because the call needs it. Prefer the Otp setting when you can.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: package_get, package_versions, package_search, dist_tag_get, dist_tag_set.

pkg
The package name. Text. Required for package_get, package_versions, dist_tag_get, and dist_tag_set. Example: left-pad. A scoped name must use %2F in place of the slash.

text
The search text for package_search. Text. Optional. Example: react hooks. Qualifiers such as author: and keywords: belong in this string.

tag
The dist-tag name. Text. Required for dist_tag_set. Examples: latest, next, beta.

version
The version to point the tag at. Text. Required for dist_tag_set. The body must be a JSON string, quotes included. Example: 1.2.3, sent with the surrounding quote characters if they are not added for you.

otp
The one-time password for dist_tag_set when the token requires it. Text. Optional. Sent as the header npm-otp. Example: 123456.

size
How many search hits to return. Number. Optional. Used by package_search.
Default at npm: 20.
Allowed values: a number up to 250. A stored 0 means you have not set a size, and npm then uses 20.

from
How many search hits to skip. Number. Optional. Used by package_search. Example: 0.

Output port: output
You receive this object when the registry returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from the registry.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The token is not included.

Settings

Operation
Required. The call used when the input does not set operation.
Default: package_get.
Allowed values: package_get, package_versions, package_search, dist_tag_get, dist_tag_set.

Token
Required. Stored as token. An npm access token, sent as Authorization Bearer. Store it as a secret. Public package reads do not need a token at the registry. This setting is still required. dist_tag_set needs a token that can write.

Pkg
Optional. Stored as pkg. The package name used when the input does not send one. Encode a scoped slash as %2F.

From
Optional. Stored as from. The search offset used when the input does not send one. Example: 0.

Size
Optional. Stored as size. The search page size used when the input does not send one.
Default at npm when unset: 20. Maximum: 250.

Text
Optional. Stored as text. The search text used when the input does not send one.

Otp
Optional. Stored as otp. The one-time password sent as npm-otp on dist_tag_set. Example: 123456.

Version
Optional. Stored as version. The version assigned by dist_tag_set when the input does not send one. Send it as a JSON string, quotes included.

Tag
Optional. Stored as tag. The dist-tag name used when the input does not send one. Examples: latest, next, beta.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means pkg, tag, or version is missing for that operation. AUTH_FAILED means the token was rejected or cannot write tags. RATE_LIMITED means the registry throttled the call. An error named HTTP_ and a status code means the registry returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A scoped name with a raw slash in the path is rejected. A dist-tag body without the JSON quotes is rejected. A search size above 250 is rejected. A write token with two-factor authentication fails until otp is set.
