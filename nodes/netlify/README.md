Netlify

What this node is for
This node creates, reads, lists, and cancels Netlify deploys, and it reads, lists, and deletes sites. It can also receive a Netlify webhook.

How it works
Pick an operation. The node calls https://api.netlify.com/api/v1 with your personal access token as a bearer token. On success you get status, http_status, and data. A failed call raises an error on the error boundary event. The token stays on the node.

Leave operation blank on the input to use the Operation setting.

deploy_create sends POST /sites/{site_id}/deploys. site_id is required. files is a map of file path to SHA1 digest, which is how Netlify starts a digest deploy. draft is whether the deploy stays a draft. This node does not upload the file bytes after that. Netlify answers with the files you still need to upload. Deploy calls are limited by Netlify to 3 a minute and 100 a day. Requests longer than 30 seconds are cut off by Netlify. This node has no separate async flag.

deploy_get reads one deploy with GET /deploys/{deploy_id}. deploy_id is required.

deploy_list reads deploys for a site with GET /sites/{site_id}/deploys. site_id is required.

deploy_cancel stops a deploy with POST /deploys/{deploy_id}/cancel. deploy_id is required.

site_get reads one site with GET /sites/{site_id}. site_id is required.

site_list reads the sites this token can see with GET /sites.

site_delete removes a site with DELETE /sites/{site_id}. site_id is required. This cannot be undone.

listen does not call Netlify. It receives an inbound webhook. Choose listen on the node, set the Webhook Key, and start the workflow from a message event. The input port is not used for that run. The event arrives on the output.

Input port: input
This port is required for the HTTP operations. Send one object. Do not put the token here. When the operation is listen, this port is blocked.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: deploy_create, deploy_get, deploy_list, deploy_cancel, site_get, site_list, site_delete, listen.

site_id
The Netlify site id. Text. Required for deploy_create, deploy_list, site_get, and site_delete. Example: a site id from Netlify.

deploy_id
The deploy id. Text. Required for deploy_get and deploy_cancel.

files
The digest map for deploy_create. Object. Optional. Each key is a file path and each value is the SHA1 of that file. This node sends the map. It does not upload the files.

draft
Whether deploy_create stays a draft. Boolean. Optional.
Default on the input: false.
Allowed values: true or false.

Output port: output
You receive this object when Netlify returns a successful HTTP status. A webhook run puts the event in data. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from Netlify.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. For a new digest deploy, look here for the deploy id and the list of files Netlify still needs.

Settings

Operation
Required. The call used when the input does not set operation.
Default: deploy_create.
Allowed values: deploy_create, deploy_get, deploy_list, deploy_cancel, site_get, site_list, site_delete, listen.
Choosing listen shows the Webhook Key and blocks the input port. The workflow then starts from a message event.

Token
Required. Stored as token. A Netlify personal access token, sent as Authorization Bearer. Store it as a secret. Resetting the Netlify password invalidates tokens created before the reset. A team that requires single sign-on denies a token unless you granted that team when you created the token.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget. Netlify itself stops a request that runs longer than 30 seconds.

Webhook Key
Optional. Stored as webhook_key. Binds an inbound webhook to this node. Used when Operation is listen.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means a required id is missing, such as site_id or deploy_id. AUTH_FAILED means the token was rejected or cannot see that team. RATE_LIMITED means you passed Netlify's limit, including the tighter deploy limit. An error named HTTP_ and a status code means Netlify returned that status. REQUEST_FAILED means the call did not finish, including a timeout. site_delete is permanent. If a digest deploy comes back without the files you expected, this node only created the deploy record. Uploading each file is a later Netlify call that this node does not make.
