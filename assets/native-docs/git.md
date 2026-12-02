GIT

What this node is for
Git runs the git command line inside the sandbox. The label is git CLI in sandbox.
Category: Utilities and Core. Version 1.0.0. It has no BPMN type and no palette icon
key.

How it works
The official Git manual describes the git command line. This node runs that command line
inside the sandbox on the engine the workflow is deployed to. It does not invoke git on
the host filesystem. It is not the GitHub or GitLab API node. Those nodes call the
vendor HTTP APIs. Credentials used by the command line belong to you and stay in secret
bindings. The node library does not publish a list of subcommands, ports, or settings.

Input port
The catalog does not name the input fields. Point the command at the sandbox workspace,
not at a host path outside that workspace.

Output port
The catalog does not name the output fields. The command's result is what the next step can map.

Settings
The catalog does not publish configuration parameters. The icon is the CC0 Git mark.

When the call fails
Check that the step is supposed to clone, fetch, or commit with the git command line,
that credentials are secret bindings, and that the path stays inside the sandbox
workspace. Use the GitHub or GitLab node when the step should call that product's HTTP
API instead of a local repository.
