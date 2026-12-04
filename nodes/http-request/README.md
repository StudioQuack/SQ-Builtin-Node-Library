HTTP REQUEST

What this node is for

This node sends one HTTP call to an absolute http or https address you supply. Use it when you need a specific method, headers, or body. Methods are limited to GET, POST, PUT, PATCH, DELETE, HEAD, and OPTIONS. Egress is governed by the daemon's network posture (SSRF guard); this node never bypasses engine network rules.

How it works

Send an absolute http or https URL. The default method is GET. Headers on the input override the default headers on the same name. A JSON object body is sent as JSON. body_text sends raw text and wins over a string body. TLS verification stays on unless the verify TLS setting is the text false. The engine still applies its own network rules. A success response is a short preview plus the status code.

Input port: input

This port is optional. When you send data, send one object. HTTP call. Required: url (non-empty absolute http or https URL). Optional: method (default GET; allowlist GET or POST or PUT or PATCH or DELETE or HEAD or OPTIONS), headers (object merged on top of defaultHeaders), body (object then JSON body; string then raw text body), body_text (string then raw body). body_text wins over body-as-string. If both JSON and text bodies resolve, the node sends only the JSON body. Port output is a map {result, http_status} on 2xx.

method
Purpose: HTTP verb sent by the the node handler (stored upper-case after trim). Default: 'GET' when omitted, null, or blank. EXACT accepted values (case-insensitive): 'GET' (read, typically no body), 'POST' (create or submit JSON/form), 'PUT' (replace a resource), 'PATCH' (partial update), 'DELETE' (remove a resource), 'HEAD' (headers only), 'OPTIONS' (CORS/preflight or allowed-methods probe). Any other verb (TRACE, CONNECT, PROPFIND, custom tokens, …) is rejected with result 'HTTP Request Error: method not allowed: {METHOD}' and is not sent, the node does not forward arbitrary verbs . Example: 'GET'. Example write: 'POST'. Example rejected: 'TRACE'.
Optional. Text.
Allowed values: 'GET' (read, typically no body), 'POST' (create or submit JSON/form), 'PUT' (replace a resource), 'PATCH' (partial update), 'DELETE' (remove a resource), 'HEAD' (headers only), 'OPTIONS' (CORS/preflight or allowed-methods probe).

url
Purpose: absolute request URL passed to HTTPS. REQUIRED. Empty, missing, or whitespace-only fails with result='URL is missing' (no request is sent). EXACT accepted schemes: 'http' and 'https' only (java.net.http has no other adapters). Include path, query string, and port as needed. Missing or non-http(s) scheme returns result 'HTTP Request Error: unsupported URL scheme: {scheme or (none)}' without throwing. Malformed URIs return 'HTTP Request Error: {message}'. Examples: 'https://httpbin.org/get', 'https://api.example.com/v1/items?limit=10', 'http://127.0.0.1:8080/health'. Rejected examples: 'ftp://files.example.com/a', 'example.com/path' (no scheme). Do not pass a search query; this is not a crawler.
Required. Text.
Allowed values: Text this field accepts.

headers
Purpose: per-call HTTP headers merged on TOP of configuration defaultHeaders (call keys win on conflict). Accepted values: a JSON object of string then string, a JSON object string, or omit/{}. Invalid JSON is treated as {}. After merge, if no User-Agent is present (case-insensitive), Chrome/120 on Windows NT 10.0 is set AND, only then, if Accept is missing it is set to 'text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,/;q=0.8' AND if Accept-Language is missing it is set to 'en-US,en;q=0.9' . Authorization values are sent but never logged. Example: {"Accept":"application/json","Authorization":"Bearer TOKEN","X-Request-Id":"abc-123"}. Example to override UA: {"User-Agent":"MyAgent/1.0"}. Omit or {} when defaults are enough.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

body
Purpose: request body. Accepted values: a JSON object/dict, a string, another non-null scalar/array, or omit. A JSON object/dict is serialized with Json.write and sent as UTF-8 (Content-Type application/json is added when missing). A string is sent as UTF-8 raw bytes unless body_text is a string. Any other non-null non-dict type is str()'d and sent as UTF-8 text. If both a JSON body and a text body resolve, the node sends only the JSON body (HttpClient has one publisher). Example JSON object: {"query":"bpmn","max_results":5}. Example PATCH: {"status":"published"}. Example string: 'plain text payload'. Omit for GET/HEAD when no payload is needed.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

body_text
Purpose: raw request body as a UTF-8 string. Accepted values: any the node/JSON string (including empty). Applied only when the value is a string; numbers/objects on this field are ignored. Sent only when body is not a JSON object/dict. Content-Type is NOT auto-set, set it in headers (e.g. 'application/x-www-form-urlencoded', 'text/plain', 'application/xml'). Difference vs body: never serialized as JSON. Example form: 'grant_type=client_credentials&scope=read'. Example XML: 'hello'. Example plaintext: 'ping'. Omit for GET/HEAD.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

You receive one object here when the port is connected. Formatted HTTP response map on port output for 2xx: result (preview text) and http_status (numeric). Credential header values are redacted from error messages. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

result
Purpose: human-readable response preview on output.result for 2xx. SUCCESS shape EXACTLY: 'HTTP {METHOD} {url}\nStatus: {status}\nContent-Type: {content_type}\n\nBody:\n{body_preview}'. {METHOD} is the allowlisted upper-case verb; {url} is the input URL; {status} is the numeric status; {content_type} is the Content-Type header lower-cased (empty if missing). Body: if the bytes parse as a JSON object or array they are re-serialized with Json.write (compact); otherwise raw text. Preview longer than 200000 characters is cut and suffixed with '... [truncated]'. this node also caps the HTTP read at 200000 bytes (DoS bound). Example: 'HTTP GET https://httpbin.org/get\nStatus: 200\nContent-Type: application/json\n\nBody:\n{"url":"https://httpbin.org/get"}'. No stack traces in this value.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Numeric HTTP status from the Status: line in result when the call returned 2xx.
Present when the result includes it. Number.
Allowed values: A number.

Settings

Timeout Seconds
Stored as timeoutSecondsDefault. Purpose: connect + request timeout in seconds for every call (both HttpClient connectTimeout and request timeout). Default: 20 when omitted, blank, or not numeric, the node toInt never throws on a bad value could raise and fail the node). Accepted values: any number or numeric string; non-numeric then 20. Values below 1 are clamped to 1 by the HTTP helper. Example: 20. Example for a slow API: 45. Example invalid 'abc' then 20.
Optional. Number. Default is 20.
Allowed values: A number. Leave it empty to omit it.

Verify TLS
Stored as verifyTLSDefault. Purpose: whether to verify the server TLS certificate. Default: true (verify). EXACT disable rule: only the string 'false' (any case, surrounding whitespace ignored) disables verification. Only the text false turns verification off. 'true', '1', 'yes', '0', empty, and any other token all VERIFY. Options: 'false' or 'true'. Example: true. Set 'false' only for lab hosts with self-signed certs, disabling verification is not for production and is lab-only. When SQ_DISALLOW_INSECURE_TLS=true, the value false is refused.
Optional. Choice. Default is true.
Allowed values: false or true.

Default Headers
Stored as defaultHeaders. Purpose: headers applied to every call, then overridden by input.headers (call wins). Accepted values: a JSON object string, an already-decoded object/map, or empty. Invalid JSON is treated as {}. Example: '{"Accept":"application/json","X-Client":"studioquack"}'. Example with auth (prefer a secret manager in production): '{"Authorization":"Bearer TOKEN"}'. Do not put secrets in this field if the instance config is shared. Merged keys keep the casing given; User-Agent / Accept / Accept-Language presence is checked case-insensitively after the merge. Authorization values are never logged.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

A missing URL, a URL that is not absolute http or https, or a method outside GET, POST, PUT, PATCH, DELETE, HEAD, and OPTIONS fails before a request is sent. A response that is not a success status fails the run. Credential header values are left out of the error. A timeout means the server did not answer inside the timeout setting.
