PRESTASHOP

What this node is for
This node reads and writes one resource on a PrestaShop shop through the shop webservice. Use it for records the webservice key is allowed to see, such as products, orders, or customers. The key applies to the whole shop, so limit that key inside PrestaShop before you use it here.

How it works
Set the shop hostname, the webservice key, and an operation. The hostname has no scheme and no path. The node calls that host under /api/, then the resource name. The key is sent as HTTP Basic: the key is the username and the password is empty. PrestaShop documents the same sign-in, and says not to put the key in the address.

A list is GET /api/ and the resource. One record is GET /api/, the resource, and the id. A create is POST of XML to /api/ and the resource. An update is PUT of XML to /api/, the resource, and the id. A delete is DELETE on that same path. Reads can ask for JSON. Creates and updates stay XML, which matches the webservice. If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: resource_list, resource_get, resource_create, resource_update, resource_delete.

id
The record id used in the path. Optional on the port. Required for resource_get, resource_update, and resource_delete.
Allowed values: the id the shop assigned.

resource
The resource name after /api/. Optional on the port. Required for every operation.
Allowed values: a resource this key may call. Opening /api/ on the shop lists those resources, for example products or orders. This node does not keep its own list.

output_format
How a read should come back. Optional. Sent on resource_list and resource_get.
Allowed values: text. Send JSON when you want JSON. Leave it empty to take the shop default, which is XML.

display
Which fields to return. Optional. Sent on resource_list and resource_get.
Allowed values: text the shop accepts as the display query.

filter
A list filter. Optional. Sent on resource_list.
Allowed values: text the shop accepts as the filter query.

limit
How the list is limited. Optional. Sent on resource_list. The port type is a number.
Allowed values: a number. PrestaShop documents this query as a start and count pair. This node sends a number, because that is the type it accepts.

sort
List order. Optional. Sent on resource_list.
Allowed values: text. A typical value looks like [id_DESC].

date
Whether the list should apply date filters. Optional. Sent on resource_list. Default false.
Allowed values: true or false.

xml
The raw body for a write. Optional on the port. Required for resource_create and resource_update.
Allowed values: XML text. Wrap the record in a prestashop element, then the resource element, such as customer and firstname. The webservice does not take a JSON body for writes.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when the shop returns a status from 200 to 299.

http_status
The status code from the shop.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. It can contain customer or order details. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default resource_list.
Allowed values: resource_list, resource_get, resource_create, resource_update, resource_delete.

Api Key
Required. The webservice key from the shop back office. Sent as the HTTP Basic username with an empty password. Never log it.
Allowed values: the key you created for this shop.

Store Host
Required. The shop hostname only.
Allowed values: a hostname such as shop.example.com.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a field that operation needs is missing or not in the accepted form. Check resource, and id or xml when that call needs them.

AUTH_FAILED means the key was rejected. Confirm the key, the hostname, and that the key is allowed to use that resource. The shop also needs to receive the Authorization header.

RATE_LIMITED means the shop asked you to slow down.

A name that starts with HTTP_ and a status number means the shop returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout. Raise Timeout Seconds if the shop is slow, or check the hostname.
