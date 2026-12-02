MIRO

What this node is for
This node creates, reads, updates, copies, and lists boards, and creates a shape, reads one item, and lists items on a board, through the Miro REST API v2. A production OAuth app needs Miro app review. Board export can be restricted by Miro.

How it works
Calls go to https://api.miro.com/v2. The access token is sent as a bearer token. Create board is POST /boards. Get board is GET /boards/ and the board id. Update is PATCH that path. Copy is PUT /boards with the query copy_from set to the source board id, and a name in the body. List boards is GET /boards. Create shape is POST /boards/ and the board id /shapes. Get item is GET /boards/ and the board id /items/ and the item id. List items is GET /boards/ and the board id /items.

Listen does not call Miro. The node describes it as a step that tells you to use a message event instead. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: board_create, board_get, board_update, board_copy, board_list, item_create_shape, item_get, item_list, listen.

name
The board name. Optional. Sent on board_create, board_update, and board_copy.
Allowed values: text, such as Sprint board.

description
The board description. Optional. Sent on board_create and board_update.
Allowed values: text.

policy
Who can see a new board. Optional. Sent on board_create.
Allowed values: an object. An example is sharingPolicy with access private and inviteToAccountAndBoardLinkAccess no_access.

board_id
The board. Optional on the port. Required for board_get, board_update, item_create_shape, item_get, and item_list.
Allowed values: the Miro board id.

limit
How many rows to return. Optional. Sent on board_list and item_list. The stored default is 0.
Allowed values: a positive number up to 50.

offset
How many boards to skip. Optional. Sent on board_list. The stored default is 0.
Allowed values: a number.

data
The shape content. Optional. Sent on item_create_shape.
Allowed values: an object. An example is shape rectangle and content Hello.

position
Where the shape sits. Optional. Sent on item_create_shape.
Allowed values: an object with x, y, and origin. Origin center is one example, with x 0 and y 0.

geometry
The shape size. Optional. Sent on item_create_shape.
Allowed values: an object with width and height, such as width 200 and height 100.

item_id
The item to read. Optional on the port. Required for item_get.
Allowed values: the item id.

cursor
The next page of items. Optional. Sent on item_list.
Allowed values: the cursor from the previous item list. Leave it empty for the first page.

copy_from
The board to copy. Optional on the port. Required for board_copy. There is also a Copy From setting.
Allowed values: the source board id.

Output port: output
You receive this object when the call succeeds. The token is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Miro returns a status from 200 to 299.

http_status
The status code from Miro.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the raw text when it is not JSON.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default board_create.
Allowed values: board_create, board_get, board_update, board_copy, board_list, item_create_shape, item_get, item_list, listen.

Access Token
Required. An OAuth access token minted outside this node. Sent as a bearer token. Never log it. A production app needs Miro review.
Allowed values: a token that can call the boards you use.

Copy From
Optional. The source board id used when the input copy_from is empty.
Allowed values: a board id, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a board or item call is missing board_id, a copy is missing copy_from, an item read is missing item_id, or limit is above 50.

AUTH_FAILED means the token was rejected or the app is not allowed to use that board.

RATE_LIMITED means Miro asked you to slow down.

A name that starts with HTTP_ and a status number means Miro returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
