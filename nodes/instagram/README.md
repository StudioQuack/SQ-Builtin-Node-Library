INSTAGRAM CONNECTOR

What this node is for

This node reads an Instagram professional account, lists conversations and comments, sends a text direct message, and replies to a comment. Live mode calls graph.facebook.com and sends the page access token as the access_token query parameter. Sandbox mode returns sample data and does not call Meta. Speaks https://graph.facebook.com/{version}/ with a Page Access Token (PAT) passed as the access_token query parameter, never as an Authorization header. EXACT mode values: 'sandbox' (default, canned stubs, no HTTP) or 'live' (real Graph calls).

How it works

The default mode is sandbox, which returns canned data and does not call Meta. Set mode to live to call Graph. The page access token stays in settings. Choose an action and send the ids that action requires. list_messages needs a conversation id. send_message needs a recipient id and body. reply_comment needs a comment id and body.

Input port: input

This port is optional. When you send data, send one object. One Instagram Connector request. Purpose: select the Graph action and supply the ids/text that action needs. Required shape is a JSON object (the daemon may wrap it as a one-element list). Fields: action, mode, ig_business_id, page_id, conversation_id, recipient_igsid, media_id, comment_id, body, limit. EXACT action enum: 'get_account_info' or 'list_conversations' or 'list_messages' or 'send_message' or 'list_comments' or 'reply_comment' or 'stats'. EXACT mode override enum: 'sandbox' or 'live'. Example: {"action":"get_account_info"} in sandbox (no token) returns a stub profile.

action
Which Graph operation to run. Purpose: dispatch to one Meta endpoint (or a sandbox stub of the same shape). EXACT accepted values (case-insensitive, stored lower-case): 'get_account_info' (GET /{version}/{ig_business_id}?fields=id,username,name,followers_count,media_count,profile_picture_url,biography, needs ig_business_id or default_ig_business_id in live), 'list_conversations' (GET /{version}/{page_id}/conversations?platform=instagram&fields=id,participants,updated_time, needs page_id or default_page_id in live), 'list_messages' (GET /{version}/{conversation_id}?fields=messages{id,message,from,to,created_time}, conversation_id required even in sandbox), 'send_message' (POST /{version}/{page_id}/messages JSON {recipient:{id:IGSID}, message:{text:body}}, recipient_igsid AND body required; page_id or default_page_id required in live), 'list_comments' (GET /{version}/{media_id}/comments?fields=id,text,username,timestamp,like_count, media_id required in live only; sandbox uses stub-media when omitted), 'reply_comment' (POST /{version}/{comment_id}/replies JSON {message:text}, comment_id AND body required), 'stats' (no HTTP; returns mode, base_url, default ids; never the PAT). Unknown values raise INVALID_INPUT "Unknown action '{a}'. Valid: ['get_account_info', 'list_comments', 'list_conversations', 'list_messages', 'reply_comment', 'send_message', 'stats']" without the Error:Type wrapper. Type: string. Default: 'stats'. Example: 'list_conversations'.
Required. Text.
Allowed values: Text this field accepts.

mode
Optional per-call override of settings.mode. Purpose: run one invoke against Graph (live) or the canned stubs (sandbox) without changing the instance config. EXACT accepted values (case-insensitive): 'sandbox' or 'live'. Blank/omitted keeps the instance config (default 'sandbox'). Any other non-blank string is applied as-is; only the exact value 'live' triggers HTTP . Live + action!='stats' + blank PAT then INVALID_INPUT page_access_token required for live mode (derive from /me/accounts with a User Token holding instagram_manage_messages scope). Type: string. Example: 'live'.
Optional. Text.
Allowed values: 'sandbox' or 'live'.

ig_business_id
Instagram Professional / business account id (numeric string). Purpose: identify which IG account get_account_info should load. Required for action='get_account_info' in live mode unless settings.default_ig_business_id is set; missing in live raises Error: ValueError: ig_business_id required (or default_ig_business_id config). In sandbox, omitted then stub id 'stub-ig-id'. Type: string. Example: '17841400008460000'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

page_id
Facebook Page id linked to the IG Professional account. Purpose: Instagram Messaging conversations and DM send are Page-scoped on Graph. Required for action='list_conversations' and action='send_message' in live mode unless settings.default_page_id is set; missing in live raises Error: ValueError: page_id required (or default_page_id config). Sandbox uses 'stub-page' when omitted. Type: string. Example: '123456789012345'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

conversation_id
Conversation id returned by list_conversations (Graph id, often t_…). Purpose: list_messages fetches DMs inside one thread. REQUIRED for action='list_messages' in both sandbox and live . Missing then Error: ValueError: conversation_id required. Type: string. Example: 't_1234567890'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

recipient_igsid
Instagram-scoped user id (IGSID) of the DM recipient. Purpose: send_message addresses Graph recipient.id. REQUIRED for action='send_message' (with body) in sandbox and live. IGSIDs appear in list_conversations participants.data[].id. Missing igsid or body then Error: ValueError: recipient_igsid and body required for send_message. Type: string. Example: '12345678901234567'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

media_id
IG media id (feed post, reel, or story media). Purpose: list_comments reads /{media_id}/comments. Required for action='list_comments' in live mode; missing in live then Error: ValueError: media_id required for list_comments. Sandbox does NOT require it (uses 'stub-media' when omitted). Type: string. Example: '17912345678901234'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

comment_id
Existing comment id from list_comments (or a prior Graph payload). Purpose: reply_comment POSTs /{comment_id}/replies. REQUIRED for action='reply_comment' together with body, in sandbox and live. Missing comment_id or body then Error: ValueError: comment_id and body required for reply_comment. Type: string. Example: '17891234567890123'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

body
Message or reply text. Purpose: send_message posts message.text; reply_comment posts {message:body}. REQUIRED for action='send_message' and action='reply_comment'. UTF-8; Meta DM text is typically bounded (~1000 bytes), oversize is rejected by Graph in live, not by this node. Empty string fails validation (Error: ValueError: …). Type: string. Example: 'Thanks for reaching out, we will follow up shortly.'
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
Maximum rows for list actions. Purpose: list_conversations and list_comments pass this as Graph limit=; sandbox list_conversations returns min(limit, 3) stub rows. Type: integer. Default: 25. Not clamped by this node (Graph may reject out-of-range values in live). Example: 10.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

You receive one object here when the port is connected. Instagram Connector response object (the port value is this object, not a wrapper). Purpose: success is {status:'ok', action:echo, result:stub or Graph JSON}; failures raise a workflow error. Never contains page_access_token. Example success: {"status":"ok","action":"stats","result":{"mode":"sandbox","base_url":"sandbox://instagram","default_page_id":null,"default_ig_business_id":null}}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Set to 'ok' when the action ran (sandbox stub or live Graph 2xx). EXACT success value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

action
Echo of the dispatched action (lower-case). EXACT values: 'get_account_info' or 'list_conversations' or 'list_messages' or 'send_message' or 'list_comments' or 'reply_comment' or 'stats'. Example: 'stats'.
Present when the result includes it. Text.
Allowed values: 'get_account_info' or 'list_conversations' or 'list_messages' or 'send_message' or 'list_comments' or 'reply_comment' or 'stats'.

result
Action payload. Sandbox: object with mode='sandbox' plus action-specific stub fields (never HTTP). Live: raw Graph JSON for that endpoint (fields vary by action). stats result: {mode, base_url, default_page_id, default_ig_business_id}, base_url is https://graph.facebook.com/{version} in live else sandbox://instagram; default ids are JSON null when unset; never includes the PAT. Example sandbox get_account_info: {"mode":"sandbox","id":"stub-ig-id","username":"studioquack_ig","name":"StudioQuack","followers_count":1234,"media_count":42}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Mode
Default connector mode for every invoke. Purpose: keep design-time graphs on stubs until a PAT is configured. EXACT accepted values (case-insensitive): 'sandbox' (default, canned stub shapes, zero HTTP to Meta) or 'live' (https://graph.facebook.com/{version}/ with access_token=PAT). Per-call input.mode overrides this when non-blank. Live + action!='stats' requires a non-blank page_access_token on THIS config. Example: 'sandbox'.
Optional. Text. Default is sandbox.
Allowed values: 'sandbox' (default, canned stub shapes, zero HTTP to Meta) or 'live' (https://graph.

Page Access Token (PAT)
Page Access Token used as access_token=PAT on every live Graph call (query parameter only; never an Authorization header). Purpose: authenticate as the Facebook Page that owns the linked Instagram Professional account. Required scopes (Facebook Login flow): instagram_basic, instagram_manage_messages, pages_manage_metadata. Alternative (Instagram Login / Business Login): instagram_business_basic + instagram_business_manage_messages. How to obtain: (1) developers.facebook.com then My Apps then Create App then Business type. (2) Add Messenger and/or Instagram and connect the Facebook Page linked to the IG Professional account. (3) Have a Page admin grant the scopes, this yields a User Access Token. (4) GET https://graph.facebook.com/v26.0/me/accounts?access_token=USER_TOKEN, each Page entry includes a PAT. (5) For a long-lived PAT, first exchange the User Token at GET /v26.0/oauth/access_token?grant_type=fb_exchange_token&client_id=APP_ID&client_secret=APP_SECRET&fb_exchange_token=USER_TOKEN, then re-call /me/accounts. App Review is required for production assets you do not own. Keep the PAT on this password field; never on edges; this node never logs or returns it. Blank in live (except stats) then INVALID_INPUT page_access_token required for live mode (derive from /me/accounts with a User Token holding instagram_manage_messages scope). Example: omit in sandbox; paste the /me/accounts access_token value only in live.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Graph API Version
Meta Graph API version path segment inserted as https://graph.facebook.com/{version}/…. Purpose: pin the Graph surface this instance talks to. Latest Graph is v26.0 (released 2026-07-29; https://developers.facebook.com/docs/graph-api/changelog/versions). Accepted shape (enforced): 'v' followed only by digits and dots, e.g. 'v26.0', 'v25.0', 'v23.0'. Any other string (including path fragments like '../' or 'v26.0/me') is replaced with 'v26.0' as a path-injection guard (handler fallback). v23.0 remains supported until 2027-10-08. Type: string. Default: 'v26.0'. Example: 'v26.0'.
Optional. Text. Default is v26.0.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout for live Graph GET/POST (connect+read via SocialHttp). Purpose: bound hung Meta calls so the sandbox thread is not blocked indefinitely. Missing, zero, or negative then 25. Type: integer seconds. Default: 25. Example: 25. Live Graph still applies Meta's own rate limits independently of this value.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Default Page ID
Fallback Facebook Page id when input.page_id is blank. Purpose: avoid repeating the Page id on every list_conversations / send_message invoke. Used in live when those actions run; echoed on stats as default_page_id (JSON null when blank). Does not replace conversation_id, media_id, or comment_id. Type: string. Example: '123456789012345'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Default IG Business ID
Fallback Instagram Professional account id when input.ig_business_id is blank. Purpose: pin get_account_info to one IG account per instance. Used in live get_account_info; echoed on stats as default_ig_business_id (JSON null when blank). Type: string. Example: '17841400008460000'.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

When the call fails

Sandbox still requires conversation id, recipient id, comment id, and body on the actions that need them. Live mode also needs the page token and the account or page id. A Graph 401 or 403 means the token is missing, expired, or not a Page token for that Instagram account. The token is left out of the output.
