Node Test Emulator

What this node is for
This node runs one test of another node's script or built app against a mock of the engine helper. Use it to check a Python, JavaScript, TypeScript, or Java node without calling a real workflow.

How it works
Send one test on the input. The report always comes back on the output port, including when the test fails. A separate error port is set only when the emulator could not start the test.

Python, JavaScript, and TypeScript use mode script. The emulator writes the source, provides a mock helper named studioquack, and runs it with a time limit. The script must publish results by calling returnResult with a list of items. Each item is a port name and a value. Read inputs with getInputValuesByPortValue and the port name. That call returns a list. Read a setting with getParameterValueByShortCode and the setting's short code. Call a function port with execute, the port name, and a payload. If that port has no mock, the helper warns on the error stream, records the call, and returns an empty object. Do not add a command-line entry point. Variable and provider ports are not available.

Java uses mode build. files must include a Containerfile or a Dockerfile at the workspace root, plus every source file the image needs. The engine builds that image, runs it, and collects the outputs. The app should listen for one invoke request, or print one line per result and exit. The line shape is portValue, then the port name, then :::result:, then the value. The emulator compares what came back with expected_output.

If you omit mode, Java is treated as build and the other languages as script. The language and the mode must agree. python, javascript, and typescript must use script. java must use build.

The mock does not call a real sub-workflow. Function ports return only what you put in mock_function_responses.

Keep the timeout at or below the engine request budget, about 300 seconds. A longer test can be killed by the engine before the emulator finishes.

Input port: input
This port is required. Send one object.

language
Which runtime to test. Text. Required.
Default: python.
Allowed values: python, javascript, typescript, java. Matching ignores case, and the stored value is lowercase.
The value must also be in Allowed languages. python, javascript, and typescript must use mode script. java must use mode build.

mode
How to run the test. Text. Required.
Default: script.
Allowed values: script, build.
If you omit it, java becomes build and the other languages become script. A mismatch with language fails before the test starts.

script
The source under test. Text. Required when mode is script. Ignored when mode is build.
Default: a tiny script that returns the text emulator-ok on a port named result.
The mock helper is already in scope. The script must call returnResult.

files
The build workspace. List. Required when mode is build. Each item has path and content.
Default: an empty list.

path
The file path inside the workspace. Text. Required on each file. A relative path with no parent escape and no leading slash. Examples: Containerfile, Dockerfile, src/main/java/Index.java. Empty paths, absolute paths, and paths that climb out of the workspace are rejected. One file must be Containerfile or Dockerfile at the workspace root.

content
The full text of that file. Text. Required on each file. This is the file body, not a path on the host. An empty string writes an empty file.

input_data
Values for the inputs of the node under test. Object. Optional.
Default: an empty object.
Keys are the port names that script would pass to getInputValuesByPortValue. Each value is wrapped as a one-item list unless it is already a list. Example: an object whose key is in and whose value is an object with a and b. Do not put language, mode, or script in here.

configuration
Setting overrides for this one test, keyed by short code. Object. Optional.
Default: an empty object.
The mock checks this object first. You can also override this emulator for one test with default_timeout_seconds, max_log_chars, verbose, or allowed_languages.

mock_function_responses
What execute should return, keyed by the function port name. Object. Optional.
Default: an empty object.
The value can be an object, a list, or a single value. A call with no mock warns, is logged with mocked set to false, and returns an empty object.

expected_output
What the outputs should be, keyed by port name. Object. Optional.
Default: an object with result set to emulator-ok.
Leave it null or omit it to skip the comparison. Then output_matches is true when the process succeeded. Numbers 1 and 1.0 count as equal. A mismatch does not by itself fill the error string. It fills differences.

timeout_seconds
How many seconds this one test may take. Number. Optional.
Default: 0, which means use Default timeout.
Zero or a negative number also uses the setting. On expiry the test is stopped, test_passed is false, and error names the timeout. Do not set this above the engine budget of about 300 seconds.

Output port: output
This port is required. You always receive the report, including when the test fails. Branch on test_passed.

test_passed
Boolean. Required. True only when the code finished successfully, the expected output matched or was skipped, and the emulator set no error. False on a timeout, a non-zero exit, a build failure, a missing returnResult, or a comparison mismatch.

script_success
Boolean. Required. True when the code finished successfully, whether or not the comparison matched. A script can succeed and still fail the test when the outputs differ.

output
Object. The actual outputs, keyed by port name. Null when the process produced nothing. This is what is compared with expected_output.

output_matches
Boolean. Required. True when expected_output was skipped or the comparison found no differences. False when differences is not empty. Combine it with script_success. A match does not by itself mean the script ran.

differences
List. One text line per comparison failure. Empty when output_matches is true. Lines name a missing key, an unexpected key, a list length, a type mismatch, or a value mismatch, and they include the path.

invocation_log
List. Every mock-helper call. An execute entry has port_value, payload, and mocked. Use it to see which function ports were called and which had no mock.

stdout
Text. What the process printed, cut to Max log characters. Empty when nothing was printed.

stderr
Text. The error stream, including the warning when a function port has no mock, plus compiler and runtime traces. Cut to Max log characters.

error
Text. The emulator or process failure for this test. Empty when the run finished without that kind of error. A comparison mismatch does not fill this. Examples: the script exited with an error, the test timed out, the image build failed, files has no Containerfile or Dockerfile, or returnResult was never called.

execution_time_ms
Number. Required. How many milliseconds the test took, including a Java image build. Example: 842.

language
Text. Required. The language that ran: python, javascript, typescript, or java. Empty only when the emulator failed before it could start.

mode
Text. Required. The mode that ran: script or build. Empty only when the emulator failed before it could start.

build_log
Text. Present only for build. The image build log, cut to Max log characters. Empty if the build was not attempted. Absent for script.

image_built
Boolean. Present only for build. True when the image build succeeded. The container can still fail afterward. False when the Dockerfile was missing or the build failed. Absent for script.

Output port: error
This port is optional. The port value is the text itself, not an object. It is an empty string after a test that started, including a test that failed. Those failures are on the output port. The text is non-empty only when the emulator could not start: the body was not JSON, language or mode or script or files was missing, the language is not allowed, the mode does not match the language, or an unexpected internal failure. Do not trust the output port when this text is non-empty.

error
Text. The same string as the port value. Empty after a completed test. It does not include secrets.

Settings

Default timeout (seconds)
Optional. Stored as default_timeout_seconds. The time limit when the input leaves timeout_seconds empty, zero, or negative. It covers the script run and, for Java, the image build and the invoke.
Default: 60.
Allowed values: a positive number of seconds. Zero or a negative number uses 60. Keep it at or below about 300 seconds.

Max log characters
Optional. Stored as max_log_chars. How much of stdout, stderr, and build_log is kept. Longer text is cut and marked truncated.
Default: 20000.
Allowed values: a positive number. Zero or a negative number uses 20000. This only limits what is returned. It does not change when the script is killed.

Verbose
Optional. Stored as verbose. When true, the emulator writes one dispatch line to its own log. That line is not inside the test's stderr.
Default: false.
Allowed values: the text true or the text false.

Allowed languages
Optional. Stored as allowed_languages. A comma-separated list. The input language is rejected unless it appears here. Matching ignores case. Spaces around commas are removed.
Default: python,javascript,typescript,java.
An empty string uses those four. Tokens that are not one of the four are ignored. Example to skip Java: python,javascript,typescript.

When the call fails
Read the error port first. If it is non-empty, the test never started. If it is empty, read output.test_passed. A false value with a filled output.error is a timeout, a crash, a build failure, or a script that never called returnResult. A false value with an empty output.error and a non-empty differences list is a comparison mismatch. script_success can still be true in that case. A language that is not in Allowed languages fails before the run. Java without a Containerfile or Dockerfile fails the build. A path that leaves the workspace is rejected. A timeout at the engine budget fails the node before the emulator can report. Raise Default timeout only for a slow Java build, and keep it under that budget.
