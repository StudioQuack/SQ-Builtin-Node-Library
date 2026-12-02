PDF.CO

What this node is for
This node merges, splits, and converts PDFs, adds text, extracts text, makes a barcode, and turns HTML or a web address into a PDF, through PDF.co. You send addresses or HTML. You do not paste the PDF bytes into the node. The result file lives on PDF.co for a limited time. Do not send protected health information unless you have an agreement that covers that upload.

How it works
Calls go to https://api.pdf.co/v1. The API key is sent in the header x-api-key. The body is JSON. PDF.co says the names are case-sensitive and that these calls do not take query parameters.

Merge is POST /pdf/merge. The merge page requires url. Several files go in that one url value, separated by commas. This node also has urls. That value is written onto url in the body. If you set urls, that is the url PDF.co receives.

Split is POST /pdf/split. Convert is POST /pdf/convert/to/ and the target format. Add text is POST /pdf/edit/add. Extract text is POST /pdf/convert/to/text. A barcode is POST /barcode/generate. HTML to PDF is POST /pdf/convert/from/html. A page to PDF is POST /pdf/convert/from/url.

async defaults to false, on this node and on the merge page. False waits and returns the result address in data. True returns a job id and runs in the background. callback is only used when async is true. PDF.co posts to that address when the job finishes. This node does not poll the job for you.

There is no webhook listener operation. A callback address is just a field on the body.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the API key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

name
A name for the result. Optional. Sent on pdf_merge, html_to_pdf, and url_to_pdf.
Allowed values: text.

url
The source file or page. Optional on the port. Required for pdf_merge, pdf_split, and url_to_pdf. Also sent on pdf_convert, pdf_add_text, and pdf_extract_text.
Allowed values: an address PDF.co can fetch. For a merge, several addresses separated by commas. The merge page uses that same comma-separated url.

target_format
The convert target, used in the path. Optional. Sent on pdf_convert. The setting default is jpg when the input is blank.
Allowed values: csv, json, text, jpg, or png. The node names those and leaves room for other PDF.co targets. Do not invent a target the path will not accept. The setting default is jpg.

urls
Another way to pass merge sources. Optional. Sent on pdf_merge, and copied onto the url field of the body. There is also a urls setting.
Allowed values: comma-separated addresses, the same form as url.

pages
Which pages to use. Optional. Sent on pdf_split and pdf_convert.
Allowed values: text the call accepts, such as a page range. Leave it empty to use the whole file when the call allows that.

annotations
The text to add. Optional. Sent on pdf_add_text.
Allowed values: text that describes the annotations PDF.co expects for /pdf/edit/add.

value
The text to encode in the barcode. Optional on the port. Required for pdf_barcode.
Allowed values: text.

type
The barcode symbology, sent as type. Optional. Sent on pdf_barcode. barcode_type is copied onto this same body field.
Allowed values: a barcode type name, such as Code128.

barcode_type
The barcode symbology under this node's name. Optional. Copied onto type in the body. There is also a barcode type setting.
Allowed values: a barcode type name, such as Code128. Set this or type, not two different values.

html
The HTML to turn into a PDF. Optional on the port. Required for html_to_pdf.
Allowed values: HTML text.

async
Whether PDF.co should return before the work finishes. Optional. Sent on every call. Default false.
Allowed values: true or false. True returns a job id. False waits for the result.

callback
Where PDF.co should post when an async job finishes. Optional. Sent on every call. The merge page says this applies only when async is true.
Allowed values: an address, or empty.

password
The password of an encrypted source PDF. Optional. Sent on every call. Never log it.
Allowed values: the PDF password, or empty.

httpusername
The user name when the source address itself requires HTTP Basic. Optional. Sent on every call.
Allowed values: text, or empty.

httppassword
The password when the source address requires HTTP Basic. Optional. Sent on every call. Never log it.
Allowed values: text, or empty.

expiration
How long PDF.co keeps the result, in minutes. Optional. Sent on every call. The stored default is 0.
Allowed values: a number of minutes, such as 60. 0 means you did not set a lifetime on this field.

Output port: output
You receive this object when the call succeeds. Secrets are never included.

status
Whether the call succeeded. This field is required on the port.
Allowed values: the exact word ok. PDF.co can also put its own error text inside data while the HTTP status is success. Read data.

http_status
The status code from PDF.co.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A finished call includes a url for the result file. An async call includes a job id. Do not treat a base64 dump as the file field.
Allowed values: an object.

file
A file reference when the node stores the result that way. Optional.
Allowed values: a file reference. The bytes are not stored inline, and they are not stored as base64 in this field.

Settings

Operation
Required. The call used when input operation is blank. Default pdf_merge.
Allowed values: pdf_merge, pdf_split, pdf_convert, pdf_add_text, pdf_extract_text, pdf_barcode, html_to_pdf, url_to_pdf.

Api Key
Required. Sent as x-api-key. Never log it.
Allowed values: the API key from the PDF.co dashboard.

Urls
Optional. A stored comma-separated url list for pdf_merge. Same meaning as the input urls.
Allowed values: comma-separated addresses, or empty.

Target Format
Optional. The convert target when the input target_format is blank. Default jpg.
Allowed values: csv, json, text, jpg, or png, or another target you have confirmed PDF.co accepts on /pdf/convert/to/.

Barcode Type
Optional. A stored barcode type. Copied onto type when the call is built from settings.
Allowed values: a barcode type name, such as Code128, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 120. Convert and merge can be slow when async is false.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key and passwords are removed from the message.

INVALID_INPUT means url is missing on merge, split, or url to PDF, html is missing on html to PDF, value is missing on a barcode, or target_format is empty on a convert and the setting is empty too.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means PDF.co asked you to slow down.

A name that starts with HTTP_ and a status number means PDF.co returned an error status. Read http_status. A body can also say the source address was unreachable or the PDF password was wrong while the node status is still ok. Read data.url only after the body says the job succeeded.

REQUEST_FAILED means the call did not finish. Raise Timeout Seconds, or set async true and use callback or the job id in data.
