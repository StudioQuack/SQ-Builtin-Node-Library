FTP

What this node is for
List/download/upload/delete/rename on SFTP (preferred), explicit FTPS (AUTH TLS + PROT P), or
plain FTP (only when allow_plain_ftp=true). Handler FtpNode. FTP / SFTP file transfer.

How it works
List, download, upload, delete, or rename a remote file. SFTP is the default. FTPS is explicit
TLS. Plain FTP stays closed until Allow Plain FTP is true. SFTP requires Known Hosts and refuses
a host key that does not match. The default port is 22 for SFTP and 21 for FTP and FTPS.
Downloads and uploads use a file reference. A path that contains a parent segment is refused.

Operations

list
Lists a remote directory.

download
Downloads a remote file into a file reference.

upload
Uploads a file reference to the remote path.

delete
Deletes a remote path.

rename
Renames a remote path to the new path.

Input port: input
This port is required. Send one object.

operation
list, download, upload, delete, rename. Overrides config operation when set.
Optional. Text.
Allowed values: list, download, upload, delete, rename.

host
Server hostname or IP for this invoke. Overrides config host when set. If you set this, it
overrides the setting with the same name.
Optional. Text.

remote_path
Remote path. Path segment '..' is rejected.
Optional. Text.

new_path
Destination for rename.
Optional. Text.

file
Platform file ref for upload (input). Type file.
Optional. A file.

Output port: output
This port is required. You receive one object.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline
bytes.
Optional. A file.

status
Present on success. Accepted value: 'ok'.
Optional. Text.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional. An object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional. A number.

Settings

Operation
Which capability to run. Accepted values: list, download, upload, delete, rename. Required.
Example: 'list'.
Required. A choice.
Allowed values: list, download, upload, delete, rename.
Default: list.

Protocol
sftp (preferred, default), ftps (explicit AUTH TLS + PROT P), ftp (cleartext RFC 959, requires
allow_plain_ftp=true). Default sftp.
Optional. A choice.
Allowed values: sftp, ftp, ftps.

Host
Server hostname. Required. The input value overrides this when both are set.
Required. Text.

Port
Default 22 SFTP / 21 FTP and FTPS.
Optional. A number.

User
Username. Required.
Required. Text.

Password
Password. Password-typed config only. Never logged. Store this as a secret. Do not send it on
the input.
Optional. A secret.

Private Key
SFTP private key PEM. Password-typed config only. Never logged. Store this as a secret. Do not
send it on the input.
Optional. A secret.

Passphrase
Passphrase for an encrypted SFTP private_key. Password-typed config only. Never logged. Store
this as a secret. Do not send it on the input.
Optional. A secret.

Known Hosts
SFTP only. OpenSSH known_hosts content or host-key fingerprint. Required for sftp. Unknown or
mismatched keys are refused.
Optional. Text.

Allow Plain FTP
Permit cleartext FTP (protocol=ftp). Default false. Required true before a non-TLS FTP
connection is opened.
Optional. Yes or no.

Passive
FTP passive mode. Default true. Active FTP (PORT) is not supported.
Optional. A choice.
Allowed values: false, true.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25, cap 60.
Example: 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required value is missing or not
allowed. AUTH_FAILED means the server rejected the username, password, or key. REQUEST_FAILED
means the connection did not finish, including a timeout. SFTP refuses a missing or mismatched
host key. Plain FTP is refused unless Allow Plain FTP is true. Secrets are left out of the error
text.
