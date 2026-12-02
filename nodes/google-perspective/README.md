GOOGLE PERSPECTIVE

What this node is for

This node scores a comment for toxicity and related attributes with the Perspective Comment Analyzer. The scores are not a ban and not a moderation decision. operation=analyze returns attribute scores only (TOXICITY and related attributes), not a ban engine and not a moderator decision.

How it works

The node calls https://commentanalyzer.googleapis.com. The credential in settings is sent in the x-goog-api-key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

analyze
Sends POST https://commentanalyzer.googleapis.com/v1alpha1/comments:analyze. You must send comment.

Input port: input

This port is required. Send one object. Official AnalyzeComment JSON. comment.text is required. requestedAttributes typically {"TOXICITY":{}}. Do not put api_key here. Example: {"comment":{"text":"Thanks for the helpful reply."},"requestedAttributes":{"TOXICITY":{}},"doNotStore":true,"languages":["en"]}.

comment
Comment.text object {text, type?}. Required. type EXACT: PLAIN_TEXT or HTML. Example: {"text":"This is a comment.","type":"PLAIN_TEXT"}.
Optional. Object. Required when you run analyze.
Allowed values: PLAIN_TEXT or HTML.

requestedAttributes
Map of attribute then {scoreThreshold?}. Keys: TOXICITY, SEVERE_TOXICITY, IDENTITY_ATTACK, INSULT, PROFANITY, THREAT, … Example: {"TOXICITY":{}}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

languages
ISO 639-1 codes (en, es, fr, …). Omit to auto-detect. Production TOXICITY languages include ar, zh, cs, nl, en, fr, de, hi, id, it, ja, ko, pl, pt, ru, es.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

doNotStore
If true, Perspective must not store comment/context. Set true for private text or content from anyone under 13. Default false on the API if omitted.
Optional. Yes or no.
Allowed values: Yes or no.

spanAnnotations
If true, return per-span scores. Default false.
Optional. Yes or no.
Allowed values: Yes or no.

context
The node sends it in the JSON body for analyze. Leave it blank to omit it.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

sessionId
The node sends it in the JSON body for analyze. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

communityId
The node sends it in the JSON body for analyze. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

clientToken
The node sends it in the JSON body for analyze. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data.attributeScores (probability scores 0 to 1). Scores only, the workflow must not treat a score as an automatic ban. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. attributeScores.NAME.summaryScore.value is the probability score.
Present when the result includes it. Object.
Allowed values: One object.

Settings

API key
Stored as api_key. Perspective / Google Cloud API key. Sent as x-goog-api-key. StudioQuack secret. Never on input. Never logged. New usage requests closed after February 2026; API ends 2026-12-31.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 25. Floor 1.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
