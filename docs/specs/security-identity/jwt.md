JWT

What this node is for
This node signs, verifies, or decodes a JSON Web Signature on this engine. It does not call a vendor. The rules it follows are the JWT and JWS specifications. Keys come only from the secret settings. The algorithm none is not available.

How it works
Choose sign, verify, or decode. Sign builds a compact token from the claims and the key for the algorithm. Verify checks the signature and the time claims, and it rejects a token whose audience does not match the audience you set. Decode reads the token without checking the signature. That is unsafe. Use it only when you already trust the token from somewhere else.

HMAC algorithms use the secret. RS256 uses the private key to sign and the public key to verify. ES256 uses the same split. The default algorithm is HS256.

There is no HTTP call, so there is no vendor status code unless a later step adds one. The output can still include http_status, and it is absent when this step did not make an HTTP call.

If the input leaves operation blank, the operation setting is used. You can also omit the operation and let the node infer sign or verify from whether you sent claims or a token.

Input port: input
This port is required. Send one object. Do not put a key on this port.

operation
Which action to run. Optional here. A blank value uses the operation setting, or the node infers from claims versus token.
Allowed values: sign, verify, decode.

claims
The claims to sign. Optional. Used for sign.
Allowed values: an object, such as sub user-1.

token
The compact token. Optional. Required for verify and decode.
Allowed values: a compact JWS string, three parts separated by dots.

audience
The audience you expect. Optional. Used for verify. There is also an Audience setting.
Allowed values: text, such as api.example.com. A token with a different aud is rejected.

Output port: output
You receive this object when the step succeeds. Keys are never included.

status
Whether the step succeeded.
Allowed values: the exact word ok.

data
The result. A sign returns the token. A verify returns the claims when the signature and the checks pass. A decode returns the claims without a trust decision.
Allowed values: an object. It is absent when there is nothing to return.

http_status
A status code only when a step made an HTTP call. This node does not.
Allowed values: absent for sign, verify, and decode.

Settings

Operation
Required. The action used when the input does not choose one. Default sign.
Allowed values: sign, verify, decode.

Alg
Optional. The signature algorithm. Default HS256.
Allowed values: HS256, HS384, HS512, RS256, or ES256. The value none is not offered.

Secret
Optional. The HMAC secret for HS256, HS384, and HS512. Never log it.
Allowed values: the shared secret, or empty when you are using a key pair.

Private Key
Optional. The PEM private key for RS256 or ES256 signing. Never log it.
Allowed values: a PEM private key, or empty.

Public Key
Optional. The PEM public key for RS256 or ES256 verify. Never log it.
Allowed values: a PEM public key, or empty.

Clock Skew Seconds
Optional. How far exp and nbf may differ from the current time. Default 60.
Allowed values: a number of seconds.

Audience
Optional. The expected aud when the input audience is empty.
Allowed values: text, or empty.

Timeout Seconds
Optional. The run budget. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the token or the claims in data. A failure raises an error the workflow can catch, and the keys are removed from the message.

INVALID_INPUT means sign has no claims, verify or decode has no token, the algorithm does not match the key you set, or the token is not a compact JWS.

AUTH_FAILED means the signature does not match, the token is expired beyond the clock skew, or the audience does not match. A decode does not fail for a bad signature. Do not treat a decoded token as trusted.

RATE_LIMITED does not come from a vendor here.

A name that starts with HTTP_ does not apply to this local step.

REQUEST_FAILED means the step did not finish inside the timeout.
