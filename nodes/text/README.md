TEXT

What this node is for

Replace, regex, split, join, case, trim, template, slug, strip_html. strip_html is not a
crawler.

How it works

Set the operation on the node, or send operation on the input. Text runs that operation
and returns the output fields below. The payload is in data. A regular expression that
runs too long stops at the timeout. strip_html removes tags from the text you already
have. It does not fetch a page.

Operations

Each name below is a value of the operation setting.

replace

Finds pattern in text and writes replacement. If pattern contains regular expression
metacharacters, other than a lone dot, it is read as a regular expression. limit caps
how many replacements run. 0 means no extra cap beyond the size limit.

regex

Runs pattern as a regular expression on text. flags accepts i, m, and s.

split

Splits text on separator. When separator is blank and pattern is set, the split uses
pattern.

join

Joins the items list with separator. text alone is not enough.

case

Rewrites text in the case you set: upper, lower, title, camel, or snake.

trim

Removes whitespace from both ends of text.

template

Fills replacement from the values object.

slug

Turns text into a slug.

strip_html

Removes tags from text and keeps the words. This does not fetch a page.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Text
operation. Set operation (or rely on config). Secrets stay in settings. Example
operation: 'replace'.

text

Source text. Required for most ops.
Allowed values: text.

pattern

Literal search string for operation replace; treated as regex when it contains regex
metacharacters (not a lone '.'). With separator, splits on pattern and rejoins with
separator. Optional.
Allowed values: text.

replacement

Replacement or template. Optional.
Allowed values: text.

separator

split/join separator. Optional.
Allowed values: text.

case

upper or lower or title or camel or snake. Optional.
Allowed values: upper, lower, title, camel, and snake.

values

Template variables for operation template. Example: {"name":"Ana"}. Optional.
Allowed values: an object.

items

Array to join for operation join (text alone is not enough). Example: ["a","b"].
Optional.
Allowed values: a list.

Output port: output

The node returns one object on this port. Result as JSON (status/data). Secrets
redacted. File-producing ops also set file (type file). Errors raise a workflow error
for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status
code, REQUEST_FAILED); secrets are redacted.

status

Present on success. Accepted values: 'ok'. Optional.
Allowed values: ok.

data

Operation payload (parsed JSON or engine result). Absent when unused. Optional.
Allowed values: an object.

http_status

HTTP status when the op is an official HTTP call. Absent for in-process ops. Optional.
Allowed values: a number.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Which capability to run. Accepted values: replace or regex or split or join or case or
trim or template or slug or strip_html. Required. Example: 'replace'.
Allowed values: replace, regex, split, join, case, trim, template, slug, and strip_html.
Default: replace.

Flags

Regex flags: i, m, s. Example: 'i'. Optional.
Allowed values: text.

Limit

Max splits/replacements. Default 0 (unlimited, still size-capped). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 0.

Values

Template variables for operation template. Example: {"name":"Ana"}. Optional.
Allowed values: an object.

Items

Array to join for operation join (text alone is not enough). Example: ["a","b"].
Optional.
Allowed values: a list.

Timeout Seconds

Connect+read / run budget in seconds. Positive integer. Blank/0/negative → 25. Keep at
or below the sandbox request budget. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Result as JSON
(status/data). Secrets redacted. File-producing ops also set file (type file). Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
