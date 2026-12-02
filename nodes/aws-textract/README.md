AWS TEXTRACT

What this node is for
This node reads text and structure from a document with Amazon Textract. Use detect_text for lines and words, analyze_document for forms, tables, queries, signatures, and layout, analyze_expense for receipts and invoices, and analyze_id for identity documents. Identity documents and many expense fields are personal data. Keep the result only as long as the workflow needs it.

How it works
Pick an operation and send the document. The node signs the call with Signature Version 4 and posts JSON to https://textract.REGION.amazonaws.com. The target header is Textract.DetectDocumentText, Textract.AnalyzeDocument, Textract.AnalyzeExpense, or Textract.AnalyzeID.

Send the file as Bytes or as an S3 object that Textract can read. JPEG, PNG, PDF, and TIFF are the formats this node accepts. The synchronous calls on this node are the ones Amazon documents for a single request. A document that is too large for a synchronous call is rejected. Amazon's synchronous limit is 10 MB.

A successful call returns status, http_status, and data. A failed call raises a workflow error.

Input port: input
This port is required. Send one object.

operation
Which Textract call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: detect_text, analyze_document, analyze_expense, analyze_id.

Document
The file for detect_text, analyze_document, and analyze_expense. Amazon requires it for those calls. Leave it empty for analyze_id, which uses DocumentPages.
Allowed values: an object with Bytes, or an object with S3Object. S3Object has Bucket, Name, and an optional Version. JPEG, PNG, PDF, or TIFF.

DocumentPages
The pages for analyze_id. This is the field AnalyzeID uses instead of Document.
Allowed values: a list of page objects. Each page is Bytes or S3Object, in the same shape as Document. These pages are identity documents.

FeatureTypes
Which kinds of structure analyze_document should return. Required for analyze_document. Lines and words are always included as well.
Allowed values: a list of TABLES, FORMS, QUERIES, SIGNATURES, LAYOUT. TABLES returns table and cell blocks. FORMS returns key and value pairs, including checkboxes. QUERIES returns answers and needs QueriesConfig. SIGNATURES returns signature locations. LAYOUT returns layout blocks.

QueriesConfig
The questions for analyze_document when FeatureTypes includes QUERIES. Optional for other feature lists.
Allowed values: an object with a Queries list. Each query has Text, and can have Alias and Pages. Leave it empty when you are not asking queries.

AdaptersConfig
Custom adapters for analyze_document. Optional.
Allowed values: an object with an Adapters list. Each adapter has AdapterId, Version, and Pages. Leave it empty to use the base model only.

Output port: output
You receive this object when the call succeeds.

status
The success flag.
Allowed values: the exact word ok.

http_status
The HTTP status code from Textract.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed Textract response. detect_text and analyze_document put results in Blocks. analyze_expense puts results in ExpenseDocuments. analyze_id puts results in IdentityDocuments. DocumentMetadata includes the page count when Amazon sends it.
Allowed values: an object. Expense and identity fields can contain personal data.

Settings

Operation
Which Textract call this instance runs. Required. An operation on the input overrides this value.
Default: detect_text.
Allowed values: detect_text, analyze_document, analyze_expense, analyze_id.

AWS access key ID
The access key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: an IAM access key id.

AWS secret access key
The secret key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: the secret that belongs to the access key.

AWS session token
A temporary token from AWS STS. Optional. When you set it, the node adds the header x-amz-security-token. Leave it empty for a long-lived key.
Allowed values: a session token, or empty.

AWS region
The region in the host name textract.REGION.amazonaws.com. Required.
Default: us-east-1.
Allowed values: an AWS region where Textract is available. Example: us-east-1.

Timeout (seconds)
How long to wait for the connection and the response. Optional.
Default: 60.
Allowed values: a number of seconds. The smallest useful value is 1.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the access key, secret key, region, and that the key may call the Textract action you chose. Send Document for detect_text, analyze_document, and analyze_expense. Send DocumentPages for analyze_id. analyze_document also needs FeatureTypes. Add QueriesConfig when the feature list includes QUERIES. Use JPEG, PNG, PDF, or TIFF, and keep a synchronous file at or below 10 MB. If Amazon cannot read the S3 object, check the bucket name, the object key, and that Textract can read that object. A throttling error means the account throughput limit was exceeded. Retry later.
