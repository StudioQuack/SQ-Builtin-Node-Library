GOOGLE DOCS

What this node is for
This node creates a Google Doc, reads one document, and applies a batch of edits through the Docs API v1. Copying a file and exporting it to PDF or another format are Drive calls. Use the Google Drive node for those. You supply an OAuth access token that is already minted.

How it works
Calls go to https://docs.googleapis.com/v1. The token is sent as a bearer token. Create is POST /documents with a title. Get is GET /documents/ and the document id. Batch update is POST /documents/ and the document id and :batchUpdate, with a requests body.

Listen does not call Google. The node describes it as a step that does not open a connection and that tells you to use a message event instead. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used. A blank title, document id, or requests value is dropped and not sent.

Input port: input
This port is required. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: create, get, batch_update, listen.

title
The document title. Optional. Sent on create. A blank value is dropped. There is also a Title setting.
Allowed values: text.

documentId
The document id. Optional on the port. Required for get and batch_update. A blank value is dropped. There is also a Documentid setting.
Allowed values: the Docs document id.

requests
The edits to apply. Optional on the port. Sent on batch_update. The port type is text. A blank value is dropped. There is also a Requests setting.
Allowed values: text that carries the batch update requests array the Docs API expects.

includeTabsContent
Whether get returns every tab. Optional. Sent on get. Default false. There is also an Include tabs setting.
Allowed values: true or false. True returns all tab contents.

suggestionsViewMode
How suggestions appear on get. Optional. Sent on get. There is also a Suggestions view setting.
Allowed values: DEFAULT_FOR_CURRENT_ACCESS, SUGGESTIONS_INLINE, PREVIEW_SUGGESTIONS_ACCEPTED, or PREVIEW_WITHOUT_SUGGESTIONS.

Output port: output
You receive this object when the call succeeds. The token is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Google returns a status from 200 to 299.

http_status
The status code from Google.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the raw text when it is not JSON.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default create.
Allowed values: create, get, batch_update, listen.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it. A public app that reads user documents is under Google's restricted-scope rules.
Allowed values: a token that can call the Docs API.

Title
Optional. The title used when the input title is empty. A blank value is dropped.
Allowed values: text, or empty.

Suggestions view
Optional. The suggestions view used when the input value is empty.
Allowed values: DEFAULT_FOR_CURRENT_ACCESS, SUGGESTIONS_INLINE, PREVIEW_SUGGESTIONS_ACCEPTED, or PREVIEW_WITHOUT_SUGGESTIONS, or empty.

Documentid
Optional. The document id used when the input documentId is empty.
Allowed values: a document id, or empty.

Include tabs
Optional. Whether get returns all tabs when the input value is empty.
Allowed values: true or false, or empty.

Requests
Optional. The batch update body used when the input requests is empty. The type is text.
Allowed values: text that carries the requests array, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means get or batch_update is missing documentId, or requests is not the batch body Docs expects.

AUTH_FAILED means the token was rejected, it expired, or it cannot open that document.

RATE_LIMITED means Google asked you to slow down.

A name that starts with HTTP_ and a status number means Google returned an error status. Read http_status. Listen is not a Docs call. Do not use it when you want to create or read a document.

REQUEST_FAILED means the call did not finish, such as a timeout.
