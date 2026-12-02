DROPBOX SIGN

What this node is for
This node sends a signature request, reads and lists requests, cancels a request, downloads the files, and reads, lists, and deletes templates in Dropbox Sign API v3. The older product name was HelloSign. The API host is still api.hellosign.com. You are the sender.

How it works
Calls go to https://api.hellosign.com/v3. The API key is sent as HTTP Basic: the key is the username and the password is empty. The send page shows the same pattern, a user name with nothing after the colon.

Send is POST /signature_request/send as a form. This node sends file addresses in file_urls. The send page example also uploads a local file as files. This node has no files field, so use file_urls. Signers are required. Each signer has email_address, name, and order.

Get is GET /signature_request/ and the id. List is GET /signature_request/list. Cancel is POST /signature_request/cancel/ and the id. Files are GET /signature_request/files/ and the id. The file can come back on the file field. Template get is GET /template/ and the id. Template list is GET /template/list. Template delete is POST /template/delete/ and the id.

If you choose listen, the node does not call Dropbox Sign. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the API key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: signature_request_send, signature_request_get, signature_request_list, signature_request_cancel, signature_request_files, template_get, template_list, template_delete, listen.

title
The document title. Optional. Sent on signature_request_send.
Allowed values: text.

subject
The email subject. Optional. Sent on signature_request_send.
Allowed values: text.

signers
Who must sign. Optional on the port. Required for signature_request_send.
Allowed values: a list. Each item has email_address, name, and order. Order is a number. The first signer is often 0.

signature_request_id
The request id. Optional on the port. Required for signature_request_get, signature_request_cancel, and signature_request_files.
Allowed values: the signature request id.

page
Which page to read. Optional. Sent on signature_request_list and template_list.
Allowed values: a number.

page_size
How many rows on a page. Optional. Sent on signature_request_list and template_list.
Allowed values: a number.

file_type
Which kind of file to download. Optional. Sent on signature_request_files.
Allowed values: text the files call accepts. Leave it empty for the default file.

template_id
The template id. Optional on the port. Required for template_get and template_delete.
Allowed values: the template id.

message
The email body. Optional. Sent on signature_request_send.
Allowed values: text.

file_urls
Addresses of the files to send. Optional. Sent on signature_request_send. This is the way this node attaches documents. It does not upload a local file part.
Allowed values: a list of addresses Dropbox Sign can fetch.

cc_email_addresses
People who are copied on the request email. Optional. Sent on signature_request_send.
Allowed values: a list of email addresses.

test_mode
Whether this send is a test. Optional. Sent on signature_request_send. Default false. The send page uses test_mode 1 for a test. This node sends a boolean.
Allowed values: true or false. True does not use signature credits.

signing_redirect_url
Where to send the signer after they sign. Optional. Sent on signature_request_send.
Allowed values: an address.

metadata
Your own keys stored on the request. Optional. Sent on signature_request_send.
Allowed values: an object. The send page shows keys such as custom_id.

client_id
The OAuth app client id when you send on behalf of a user. Optional. Sent on signature_request_send.
Allowed values: the client id, or empty.

use_text_tags
Whether to read text tags in the document. Optional. Sent on signature_request_send. Default false.
Allowed values: true or false.

hide_text_tags
Whether to hide those tags. Optional. Sent on signature_request_send. Use it with use_text_tags. Default false.
Allowed values: true or false.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok.

http_status
The status code from Dropbox Sign.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Requests contain signer email addresses. Do not write those values to a log.
Allowed values: an object.

file
The downloaded signature files, when the call returns a file. Optional.
Allowed values: a file reference. The bytes are not stored inline in this field.

Settings

Operation
Required. The call used when input operation is blank. Default signature_request_send.
Allowed values: signature_request_send, signature_request_get, signature_request_list, signature_request_cancel, signature_request_files, template_get, template_list, template_delete, listen.

Api Key
Required. The API key. Sent as the HTTP Basic username with an empty password. Never log it.
Allowed values: the API key from the Dropbox Sign account.

Timeout Seconds
Optional. How long to wait for connect and read. Default 60.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok. A file download can also fill file. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means signers are missing on a send, or the request id or template id is missing. A send with no file_urls has nothing for the signer to sign.

AUTH_FAILED means the API key was rejected. The password side of Basic authentication stays empty.

RATE_LIMITED means Dropbox Sign asked you to slow down.

A name that starts with HTTP_ and a status number means Dropbox Sign returned an error status. Read http_status. Cancel fails when the request is already complete.

REQUEST_FAILED means the call did not finish, such as a timeout, or a file address that Dropbox Sign could not fetch.
