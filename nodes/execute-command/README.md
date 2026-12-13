EXECUTE COMMAND

What this node is for
Runs an allowlisted argv list inside the node-library container (Podman sandbox). Never the
engine host. Sandbox argv (default off).

How it works
This runs an allowlisted program inside the node sandbox. It does not run on the host, and it
does not start a shell. It stays off until Enabled is true. argv is the argument list, and the
first item must be on the allowlist. An empty allowlist is refused. The working directory must
stay inside the sandbox workspace. A non-zero exit code is a normal result. Check exit_code,
stdout, stderr, and timed_out.

Operations

exec
Runs the argv list. This is the only operation.

Input port: input
This port is required. Send one object.

argv
argv[0] is the executable basename (or path whose basename is allowlisted). Never interpolated
into a shell. Example: ["echo","hello"]. If you set this, it overrides the setting with the same
name.
Required. A list.

stdin
Purpose: optional UTF-8 bytes written to the child's stdin, then closed. Secrets must not be
placed here from config. If you set this, it overrides the setting with the same name.
Optional. Text.

working_dir
Purpose: workspace-relative cwd. Absolute paths, .., and a symlink whose real path leaves the workspace are refused.
Example: 'out'. If you set this, it overrides the setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Present on success. Accepted value: 'ok'. Set even when exit_code is non-zero.
Optional. Text.

exit_code
Child exit status. -1 if the process was still alive after a timeout kill. Non-zero is a normal
result.
Optional. A number.

stdout
UTF-8 stdout, capped at 65536 bytes.
Optional. Text.

stderr
UTF-8 stderr, capped at 65536 bytes.
Optional. Text.

timed_out
True when the wall-clock budget expired and the child was killed.
Optional. Yes or no.

Settings

Operation
Which capability to run. Accepted values: exec. Required. Example: 'exec'.
Required. A choice.
Allowed values: exec.
Default: exec.

Enabled
Master switch. Default false. The node refuses every invoke until this is true. Input cannot
enable it.
Required. A choice.
Allowed values: false, true.

Allowlist
JSON array (or comma list) of allowed executable basenames. Required. Empty list refuses.
Example: '["echo","true"]'.
Required. Text.

Argv
Argument vector. argv[0] must be on the allowlist. Example: ["echo","hello"]. The input value
wins. The input value overrides this when both are set.
Optional. A list.

Stdin
UTF-8 bytes written to the child stdin. The input value wins. The input value overrides this
when both are set.
Optional. Text.

Working Dir
Default workspace-relative cwd when input.working_dir is blank. A path whose real target leaves the workspace is refused, including a symlink. The input
value overrides this when both are set.
Optional. Text.

Timeout Seconds
Fallback run budget in seconds when timeout_ms is blank/0. Positive integer. Blank/0/negative
becomes 15s via timeout_ms default.
Optional. A number.

When the call fails
A non-zero exit code is still a normal result, and status stays ok. Read exit_code, stdout,
stderr, and timed_out. stdout and stderr are each capped at 65536 bytes. timed_out is true when
the time budget killed the program, and exit_code is then -1. The run fails with INVALID_INPUT
when the node is disabled, the allowlist is empty, argv is missing, or the program is not
allowlisted. A path that leaves the sandbox is refused. Secrets are left out of the error text.
