SSH

What this node is for

SSH-2 session to a customer host: exec, download, upload. Keys are password-typed config only. Download/upload use type file (ref-id). Known_hosts (content or fingerprint) is required. Unknown or mismatched host keys are refused. Ssh-rsa (SHA-1 signatures) is not offered; RFC 8332 rsa-sha2-256/512 or Ed25519.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port. Operation names: exec, download, or upload.

The SSH connection protocol uses an exec request for a remote command. This node also uploads and downloads files. A host key that is missing or that does not match is refused.

Input port: input

This port is required. Send one object. One SSH operation. Purpose fields (host, command, remote_path, file) override config when set. Secrets stay in settings. Example operation: 'exec'.

operation
exec or download or upload. Overrides config operation when set.
Optional.
Allowed values: text.

host
Remote hostname or IP for this invoke. Overrides config host when set.
Optional.
Allowed values: text.

command
Single remote command string for exec. Runs on the remote host only. Newlines rejected.
Optional.
Allowed values: text.

remote_path
Remote file path for download/upload. Path segment '.' is rejected.
Optional.
Allowed values: text.

file
Platform file ref for upload (input). Type file. Never inline bytes on the wire.
Optional.
Allowed values: a file.

Output port: output

You receive one object on this port when the node finishes. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

file
Result file ref when the operation produces a file. Type file (platform ref-id). Never inline bytes.
Optional.
Allowed values: a file.

status
Present on success.
Optional.
Allowed values: ok.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Optional.
Allowed values: an object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Optional.
Allowed values: a number.

Settings

Operation
Which capability to run. Required. Example: 'exec'.
Required.
Default: exec.
Allowed values: exec, download, or upload.

Host
Remote hostname or IP. Required.
Required.
Allowed values: text.

Port
SSH port. Default 22.
Optional.
Default: 22.
Allowed values: a number.

User
SSH username. Required.
Required.
Allowed values: text.

Auth Type
password or key. Default key.
Optional.
Default: key.
Allowed values: password or key.

Password
SSH password when auth_type=password. Password-typed config only. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Private Key
OpenSSH private key PEM when auth_type=key. Password-typed config only. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Passphrase
Passphrase for an encrypted private_key. Password-typed config only. Never logged.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Known Hosts
OpenSSH known_hosts content or a host-key fingerprint (SHA256:… / MD5:…). Required. Unknown or mismatched host keys are refused. No trust-on-first-use. ssh-rsa (SHA-1) is not offered.
Required.
Allowed values: text.

Timeout Seconds
Connect+read / run budget in seconds. Positive integer. Blank/0/negative becomes 25, cap 60. Example: 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

If the host key is missing or does not match, the login is refused, or the command fails, the run fails. Check the host, the user, the key, and known hosts. INVALID_INPUT means a required field was empty. REQUEST_FAILED means the session did not finish. The error does not include secrets.
