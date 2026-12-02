CODECOV

What this node is for

Codecov API via this node. Docs: https://docs.codecov.com/reference.

How it works

Calls go to https://api.codecov.io. The node sends an Authorization Bearer header using the token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

repo_get
GET /api/v2/{service}/{owner}/repos/{repo}/. Requires service, owner, and repo.

commit_get
GET /api/v2/{service}/{owner}/repos/{repo}/commits/{sha}/. Requires service, owner, repo, and sha.

coverage_get
GET /api/v2/{service}/{owner}/repos/{repo}/commits/{sha}/. Requires service, owner, repo, and sha.

flag_list
GET /api/v2/{service}/{owner}/repos/{repo}/flags/. Requires service, owner, and repo.

compare
GET /api/v2/{service}/{owner}/repos/{repo}/compare/. Requires service, owner, and repo. Query fields: base, head, and pullid.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. EXACT values: repo_get, commit_get, coverage_get, flag_list, compare. Prefer the instance config operation select.
Optional.
Allowed values: text.

service
gh, gl, or bb.
Optional on the form. Required for repo_get, commit_get, coverage_get, flag_list, and compare.
Allowed values: text.

owner
Org or user.
Optional on the form. Required for repo_get, commit_get, coverage_get, flag_list, and compare.
Allowed values: text.

repo
Repository name.
Optional on the form. Required for repo_get, commit_get, coverage_get, flag_list, and compare.
Allowed values: text.

sha
Commit SHA. Must be exactly 40 hexadecimal characters (full Git object id) for commit_get and coverage_get.
Optional on the form. Required for commit_get and coverage_get.
Allowed values: text.

base
base goes on the query string for compare.
Optional.
Also sent on compare.
Allowed values: text.

head
head goes on the query string for compare.
Optional.
Also sent on compare.
Allowed values: text.

pullid
Pull request number for compare, as an alternative to base + head. Example: 42.
Optional.
Also sent on compare.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success {status:ok, http_status, data}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body from the official API, or raw text.
Optional.
Allowed values: an object.

Settings

Operation
Official API operation. EXACT: repo_get, commit_get, coverage_get, flag_list, compare.
Required.
Default: repo_get.
Allowed values: repo_get, commit_get, coverage_get, flag_list, compare.

Token
Codecov API token. Authorization: Bearer.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
