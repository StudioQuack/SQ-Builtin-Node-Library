Peekalink

What this node is for
This node asks Peekalink for a link preview: the title, description, image, and other metadata for one URL.

How it works
There is one call, preview. The node sends POST https://api.peekalink.io/ with a JSON body that contains link. Your API key is sent as a bearer token and stays on the node. The node does not bypass a paywall and it does not send login cookies. Preview text can contain personal data. It is not copied into logs by this product, and the key is not returned.

Peekalink returns a normalized preview for pages, documents, images, audio, video, and some social links. Repeated requests can be served from Peekalink's cache. This node only sends the link. It does not send extra preview options.

Input port: input
This port is required. Send one object. Do not put the API key here.

link
The address to preview. Text. Required. It must be an absolute https URL. Example: https://www.example.com/article.

Output port: output
You receive this object when Peekalink returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from Peekalink. Example: 200.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. This is the preview. The API key is not included. Treat the body as untrusted page metadata.

Settings

Api Key
Required. Stored as api_key. Your Peekalink key, sent as Authorization Bearer. Store it as a secret.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means link is missing or is not an absolute https URL. AUTH_FAILED means the key was rejected. RATE_LIMITED means the plan limit was hit. An error named HTTP_ and a status code means Peekalink returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A private or login-only page will not include content that sits behind the login. A URL that is not https is rejected.
