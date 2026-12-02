Neo4j

What this node is for
This node runs one Cypher statement against a Neo4j database that you host, using Neo4j Query API version 2.

How it works
The node sends a POST to http://localhost:7474/db/{database}/query/v2. There is no address setting, so Neo4j must be reachable at that address and port. The body is a statement and a parameters object. The username and password are sent as HTTP basic authentication. They stay on the node. Do not put the password on the input.

The call needs a database name and a statement. Put them on the input for this run. The node also stores Database, Statement, and Parameters for the same purpose.

Neo4j returns HTTP 202 when it accepts the request, including when the statement itself fails. Authentication failure is HTTP 401. This node treats any HTTP status in the 200 range as success, so a failed statement can still show status ok. Read data for the query error. Neo4j also accepts notification filters, a max execution time, and transaction metadata. This node does not send those fields. A statement must be one line. JSON does not allow a raw line break inside the string. Replace line breaks with spaces.

Use parameters for values that come from people. Putting those values inside the statement text is how Cypher injection happens.

Input port: input
This port is required. Send one object. Do not put the password here.

database
The Neo4j database name. Text. Required for the call. Example: neo4j.

statement
The Cypher statement. Text. Required for the call. Example: MATCH (n:Person) RETURN n LIMIT 10. Keep it on one line.

parameters
Values for the placeholders in the statement, such as a dollar name in the query. Object. Optional. Example: a JSON object with a name field. Leave it empty when the statement has no placeholders.

Output port: output
You receive this object when Neo4j returns a successful HTTP status. That includes HTTP 202. On a connection or authentication failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Also check data, because a statement error can still arrive with status ok.

http_status
Number. The HTTP status from Neo4j. A normal query response is 202. An authentication failure is 401.

data
Object. The JSON body. A successful query has data.fields and data.values. The body can also include bookmarks, notifications, and an error when the statement failed. The password is never copied here.

Settings

Password
Required. Stored as password. The Neo4j password, sent with the username as HTTP basic authentication. Store it as a secret.

Username
Required. Stored as username. The HTTP basic username.
Default: neo4j.

Database
Optional. Stored as database. The database name used when the input does not send one. Example: neo4j. The call still needs a database name from the input or from this setting.

Parameters
Optional. Stored as parameters. A Cypher parameters object used when the input does not send one. Example: an object with a name field.

Statement
Optional. Stored as statement. The Cypher statement used when the input does not send one.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a positive number of seconds.

When the call fails
Check the error on the error boundary event, and also check data when status is ok. INVALID_INPUT means database or statement was missing. AUTH_FAILED means the username or password was rejected (HTTP 401). RATE_LIMITED means Neo4j refused the call for rate. An error named HTTP_ and a status code means Neo4j returned that status. REQUEST_FAILED means the call did not finish, including a timeout or a database that is not listening on localhost port 7474. If status is ok but the statement failed, the explanation is inside data, not in the boundary error.
