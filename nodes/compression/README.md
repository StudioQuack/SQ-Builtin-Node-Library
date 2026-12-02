COMPRESSION

What this node is for
This node compresses or decompresses a file on the engine. The formats are zip, gzip, tar, and tgz. It does not call an outside service. A zip entry that tries to escape the archive folder is rejected.

How it works
Send the source file and choose compress or decompress. Set the format. For compress, the node builds an archive. For decompress, the node opens an archive of that format. The result comes back as a file reference on the output. The bytes are not inlined in the workflow data.

The output file name is one path segment. A name that contains a slash or a parent-folder segment is rejected.

A successful run returns status, and file when a file was produced. http_status is absent. A bad input raises a workflow error.

Input port: input
This port is required. Send one object.

file
The source file. Required. For compress, this is the file to put in the archive. For decompress, this is the archive.
Allowed values: a file value the workflow already holds. A path to a file stored for this run is accepted. A content block that carries the bytes is accepted. A bare reference id string is rejected.

format
The archive format. Optional here. When you set it, it overrides the Format setting.
Allowed values: zip, gzip, tar, tgz. Leave it empty to use the setting. The default setting is zip.

file_name
The name of the file this node writes. Optional. One path segment only. If you omit it, the name is taken from the source file name and the format.
Allowed values: a file name with no slash and no parent-folder segment. Example: bundle.zip.

Output port: output
You receive this object when the run finishes.

file
The archive or the extracted file, as a file reference. The bytes stay in the file store.
Allowed values: a file reference, or empty if no file was produced.

status
The success flag.
Allowed values: the exact word ok.

data
Extra result details when the node has them.
Allowed values: an object, or absent.

http_status
Present only for an HTTP call. This node does not make one.
Allowed values: absent on a normal run.

Settings

Operation
Whether to compress or decompress. Required. An operation on the input overrides this when the input sets one.
Default: compress.
Allowed values: compress, decompress.

Format
The archive format. Optional.
Default: zip.
Allowed values: zip, gzip, tar, tgz.

File Name
The output file name. Optional. This is a name, not a file reference. The input file_name overrides it when you send one.
Allowed values: one path segment, such as bundle.zip. Leave it empty to derive the name from the source and the format.

Timeout Seconds
How long the compression may run. Optional. A blank, 0, or negative value is treated as 25.
Default: 25.
Allowed values: a positive number of seconds. Keep it inside the run time limit.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT when the file is missing, the file value is only a bare id, the format is not one of the four, or the output name contains a slash or a parent-folder segment.

Check that decompress is used on an archive of the format you selected. A zip that points outside its own folder is rejected on purpose. A gzip or tar file sent with format zip fails the same way as any other mismatched format.
