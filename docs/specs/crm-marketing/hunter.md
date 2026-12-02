HUNTER

What this node is for

Official Hunter REST API v2 at https://api.hunter.io. api_key sent as header X-API-KEY
(never as a query string). Catalog: domain.search, email.finder, email.verifier only (no
Discover/Sequences). Returned professional emails are personal data, the operator is an
independent controller and must have a lawful basis.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the X-API-KEY header.

Calls go to https://api.hunter.io.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

domain.search
Emails found for a domain or company name. The node calls GET
https://api.hunter.io/v2/domain-search. The query string includes domain, company,
limit, offset, type, seniority, department, and required_field.

email.finder
Most likely email for a person at a domain. The node calls GET
https://api.hunter.io/v2/email-finder. The query string includes domain, company,
first_name, last_name, full_name, and linkedin_handle.

email.verifier
Deliverability check for one address. The node calls GET
https://api.hunter.io/v2/email-verifier. Required: email. The query string includes
email.

Input port: input

This port is required. Send one object.
Query fields matching Hunter v2 names. domain.search needs domain or company.
email.finder needs domain, company plus a name. email.verifier requires email. Do not
put api_key here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: domain.search, email.finder, and email.verifier. Default is
domain.search.

domain
Company domain e.g. example.com. e.g. stripe.com. Company domain. Used when the
operation is domain.search and email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

company
Company name if domain unknown. Company name. Used when the operation is domain.search
and email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
domain.search page size 1, 100 (Hunter max 100). Used when the operation is
domain.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
domain.search pagination offset (0, 10000). Used when the operation is domain.search.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

type
personal, generic. Used when the operation is domain.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

seniority
Comma-separated: junior, senior, executive. Used when the operation is domain.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

department
Comma-separated slugs: executive, it, finance, management, sales, legal, support, hr,
marketing, communication, education, design, health, operations, product, research,
consulting, administrative, procurement. Used when the operation is domain.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

required_field
Comma-separated: full_name, position, phone_number (each email must include listed
fields). Used when the operation is domain.search.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
email.finder given name unless full_name or linkedin_handle. Used when the operation is
email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
email.finder family name unless full_name or linkedin_handle. Used when the operation is
email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

full_name
Alternative to first_name+last_name. Alternative to first+last. Used when the operation
is email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

linkedin_handle
Public identifier. Operator must comply with that network's ToS for how they obtained
it. Used when the operation is email.finder.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
email.verifier address. Empty to local required error, no HTTP. Required for
email.verifier.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (Hunter data+meta).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included. Hunter data: domain, organization, pattern,
emails[] (value, type, confidence, first_name, last_name, position, department,
linkedin, verification). email, score, first_name, last_name, position, twitter,
linkedin_url, sources[], verification. status
(valid/invalid/accept_all/webmail/disposable/unknown), score, email, regexp, gibberish,
disposable, webmail, mx_records, smtp_server, smtp_check, block, sources[].
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: domain.search, email.finder, and email.verifier. Default is
domain.search.

API key
Stored as api_key. Hunter API key. Sent only as header X-API-KEY. Never query-string.
Test key test-api-key is allowed (dummy payloads). Dashboard: hunter.io API. This is a
secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
