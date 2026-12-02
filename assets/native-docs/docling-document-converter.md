DOCLING DOCUMENT CONVERTER

What this node is for
Docling Document Converter turns uploaded documents into text on the engine's own
Docling server. Category: tool. Version 1.0.0. Use it between DuckBot Start and an AI
Agent when the model should read a PDF, a DOCX, an image, or another document the
converter accepts.

How it works
You pick the engine that converts the file, and the output format. The conversion runs
on that engine's local Docling service. Document bytes are not sent to the control
plane. The engine is the one the workflow is deployed to, or another engine you own when
you pick one under Docling Engine. Docling is installed with the engine and turned on
per environment from Engine Settings, General. The public Docling project can also
export HTML, JSON, and other forms. This node accepts markdown or text, because those
are the choices the product stores.

Input port: docling_input
This port is required. Send the files to convert.

files
One file item per document. The shape matches an AI Agent file.
This field is required. It is a file.
Allowed values: one or more files.

kind
Part of files. The kind of file.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of files. The media type, such as application/pdf or image/png.
This field is optional.
Allowed values: any text.

source
Part of files. How the bytes are carried.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of files. The base64 payload when source is base64, or an absolute URL when source is url.
This field is optional.
Allowed values: any text.

name
Part of files. The original file name.
This field is optional.
Allowed values: any text.

Output port: docling_output
This port is required. You receive the converted text, and the same content as a file,
in the same order as the input files.

texts
One converted item per input file. The data is markdown by default, or plain text when
Output format is text. Map this into prompts.
This field is required. It is a file.
Allowed values: one converted file item per input file.

kind
Part of texts. The kind of file.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of texts. The media type, such as application/pdf or image/png.
This field is optional.
Allowed values: any text.

source
Part of texts. How the bytes are carried.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of texts. The base64 payload when source is base64, or an absolute URL when source is url.
This field is optional.
Allowed values: any text.

name
Part of texts. The original file name.
This field is optional.
Allowed values: any text.

files
The same converted content as a markdown or text file, for a sandbox input or DuckBot
End attachments.
This field is optional. It is a file.
Allowed values: one file item per converted document.

kind
Part of files. The kind of file.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of files. The media type, such as application/pdf or image/png.
This field is optional.
Allowed values: any text.

source
Part of files. How the bytes are carried.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of files. The base64 payload when source is base64, or an absolute URL when source is url.
This field is optional.
Allowed values: any text.

name
Part of files. The original file name.
This field is optional.
Allowed values: any text.

Settings

Docling Engine
Which engine converts the document. The list is your own engines that have Docling
enabled (Engine Settings, General) in this workflow's context. There is no implicit host
choice: pick an engine. Picking an engine other than the one the workflow runs on
converts there instead. The request travels from engine to engine, and that engine must
allow this one on the Docling port (Engine Settings, Access and Security, Network Access
Control). Stored name: target_env.
This setting is optional. Leave it empty until you pick an engine.
Allowed values: an engine listed for you that has Docling enabled.

Output format
markdown keeps headings and tables and publishes a markdown file. text asks for the
plain-text body and publishes a txt file. An AI Agent prompt expects markdown. Stored
name: output_format.
This setting is optional. The default is markdown.
Allowed values: markdown or text.

When the call fails
Turn Docling on for the engine before you deploy a flow that converts documents. If it
is off, the node fails with DOCLING_DISABLED and names that setting. A conversion that
breaks fails with DOCLING_FAILED. Those are different outcomes: one means the feature is
switched off, the other means the converter did not finish. A failed edge mapping fails
the node and does not convert the unmapped payload. The old free-text endpoint parameter
is not part of this node. The server address is the engine's local Docling service.
