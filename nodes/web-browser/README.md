WEB BROWSER

What this node is for

Fetch one public http/https URL and return readable page text. Optional location sets
Accept-Language. Use this when you already have a URL; use Web Search when you only have
a query. Raw HTML is capped at 2000000 bytes; robots.txt at 524288 bytes. Do not use
this node to submit forms, run JavaScript, or read authenticated/cookie-gated pages.
robots.txt is respected by default and cannot be silently skipped.

How it works

Send the input fields. Web Browser returns the output fields below. Send one public http
or https URL. The node fetches the page, removes scripts, styles, and tags, and returns
a title plus readable text. It follows redirects and checks robots.txt unless you turn
that off. It does not run JavaScript, submit forms, or open a page that needs a login.
status blocked_by_robots means the site's robots.txt disallowed the fetch. That is a
finished result, not a failed call.

Input port: input

Send one object on this port. Do not put secrets on this port. REQUIRED field: url.
OPTIONAL field: max_chars (overrides the instance setting max_chars for this call only).
The node reads a JSON object; a one-element list is unwrapped. Missing/empty url raises
INVALID_INPUT 'url is required.'. Do not put configuration knobs here, those are
instance settings (timeout_seconds, user_agent, respect_robots_txt, location). Example:
{"url":"https://example.com/docs","max_chars":8000}.

url

REQUIRED. Trimmed. Empty/missing raises INVALID_INPUT 'url is required.'. Accepted
schemes: exactly 'http' or 'https' (case-insensitive). Path, query, port, and userinfo
may be included; the fragment is not sent. TLS is always verified. Examples:
'https://example.com/docs' 'https://en.wikipedia.org/wiki/Robots.txt'
'http://example.org:8080/path?q=1'. Do not pass a search query here, use the Web Search
node.
Allowed values: text.

max_chars

cap output.content length after regex HTML stripping so the payload stays bounded.
OPTIONAL per-call override of setting max_chars. Accepted values: positive integers
(JSON number or numeric string). When omitted, 0, 0.0, or empty string, the instance
config max_chars is used (default 12000). [truncated]'. Example: 8000. Example to keep
more of a long spec: 20000. This is a payload/DoS bound, do not raise it unbounded.
Independent of the 2000000-byte raw-HTML cap on the HTTP body. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Output port: output

The node returns one object on this port. Single OUTPUT port. Success status values:
'ok' (page text in content, title set, metadata.content_type/status_code present) or
'blocked_by_robots' (robots.txt disallowed this user-agent+URL; the page was NOT
fetched; this is a successful outcome with error 'Fetch disallowed by robots.txt').
Downstream nodes should branch on status for robots denial, not on HTTP 200 of the
invoke. Example ok: {"status":"ok","url":"https://example.

status

Outcome of this invocation. tell downstream nodes whether content is trustworthy.
Accepted values:on success: 'ok' or 'blocked_by_robots'. Validation, non-2xx,
timeout/IO, and unexpected exceptions raise a workflow error. Always present on a
successful return. Example: 'ok'. Optional.
Allowed values: ok and blocked_by_robots.

url

URL associated with the result. show what was actually retrieved (redirects) or what was
rejected. On status='blocked_by_robots' this is the requested URL unchanged. Example:
'https://example.com/page'. Optional.
Allowed values: text.

title

Page title extracted from the raw HTML (before full-page strip). a short label for the
fetched document. stripped; else empty string ''. Present on status='ok'. Absent on
blocked_by_robots. Does not decode HTML entities (&amp; stays). Example: 'Example
Domain'. Optional.
Allowed values: text.

content

give agents page wording without markup or scripts. Truncated to max_chars with suffix
'. [truncated]' when longer. Present on status='ok'. Absent on blocked_by_robots.
Example: 'Example Domain This domain is for use in illustrative examples.'. Optional.
Allowed values: text.

metadata

Fetch diagnostics object. record HTTP and robots outcome without putting HTML in logs.
Always present on status='ok' and status='blocked_by_robots'. On status='ok' also
includes content_type and status_code. Includes location when the location config is
non-empty (trimmed). Example: {"content_type":"text/html;
charset=utf-8","status_code":200,"fetched_at":"2026-08-20T18:00:00Z","robots":"allowed","location":"us"}.
Optional.
Allowed values: skipped, allowed, disallowed, and unreachable.

content_type

Inside metadata. tell callers whether the body was HTML, XHTML, or something else that
was still regex-stripped. Present on status='ok'. Absent on blocked_by_robots. Empty
string when the origin omitted the header. Examples: 'text/html; charset=utf-8',
'application/xhtml+xml', 'text/plain'. Optional.
Allowed values: text.

status_code

Inside metadata. HTTP status code of the page GET after redirects. confirm the origin
accepted the request. Present on status='ok' only (non-2xx raises a workflow error with
message 'Web browser HTTP error: HTTP for url: '). Accepted values: integers 200 to 299.
Example: 200. Optional.
Allowed values: a number.

fetched_at

Inside metadata. UTC timestamp when the robots decision or page fetch completed. audit
when this snapshot was taken. ending in Z). Present on status='ok' and
status='blocked_by_robots'. Example: '2026-08-20T18:02:11.123Z'. Optional.
Allowed values: text.

robots

Inside metadata. robots.txt outcome for this host. Accepted values: 'allowed' or
'disallowed' or 'unreachable' or 'skipped'. 'allowed' = robots.txt was fetched and
permitted this URL. 'disallowed' = blocked_by_robots (page not fetched). 'unreachable' =
robots.txt could not be retrieved (fail-open). 'skipped' = robots.txt was not applied
for this fetch and a warning was logged. Example: 'allowed'. Optional.
Allowed values: allowed, disallowed, unreachable, and skipped.

location

Inside metadata. Echo of setting location when it was non-empty after trim. record which
Accept-Language mapping was applied. Same codes as the location config (e.g. 'us', 'tr',
'de', 'gb', 'uk'). Absent when location is empty (no Accept-Language header was sent).
Example: 'us'. Optional.
Allowed values: text.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Timeout Seconds

Accepted values: positive integers (JSON number or numeric string).
Non-numeric/empty/missing falls back to 25. Default: 25. Example: 25. Example for slow
origins: 45. Values that are too large stall the sandbox thread; keep under 60 unless
the origin is known-slow. Applies independently to each HTTP call (robots.txt and page),
not as a shared wall clock. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Default Max Characters

default maximum characters of regex-stripped page text when input.max_chars is omitted,
0, or empty. Accepted values: positive integers. Default: 12000. Example: 12000. Example
for short summaries: 4000. Input max_chars overrides this per call. Truncation suffix is
exactly '. [truncated]'. This is a payload/DoS bound on the OUTPUT object, separate from
the 2000000-byte raw HTML cap. [truncated]'. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 12000.

User Agent

Accepted values: any non-empty User-Agent string. Default: 'Mozilla/5.0 (Windows NT
10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0
Safari/537.36'. Example (identify the agent): 'StudioQuack-DuckNodeForge/1.0'.
robots.txt rules are user-agent-specific, changing this can change blocked_by_robots
outcomes. Never log this value if a caller stuffs a secret into it. Optional.
Allowed values: text.
Default: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36.

Respect robots.txt

Unknown or blank values are treated as true. A fetch that is disallowed returns
status='blocked_by_robots' and the page is not retrieved. Unreachable robots.txt is
fail-open (metadata.robots='unreachable'). Turning this setting off is an operator
decision that is logged as a warning on every fetch; the operator remains responsible
for the target site's terms. This library does not instruct operators to disable
robots.txt. Example: true. Optional.
Allowed values: false and true.
Default: true.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Single OUTPUT port.
Success status values: 'ok' (page text in content, title set,
metadata.content_type/status_code present) or 'blocked_by_robots' (robots.txt disallowed
this user-agent+URL; the page was NOT fetched; this is a successful outcome with error
'Fetch disallowed by robots.txt'). Downstream nodes should branch on status for robots
denial, not on HTTP 200 of the invoke.
