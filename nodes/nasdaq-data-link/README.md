Nasdaq Data Link

What this node is for
This node reads time-series datasets and non-time-series tables from Nasdaq Data Link, formerly Quandl, and it can read dataset metadata without the rows.

How it works
Pick an operation, then send the codes and filters that operation needs. The node calls https://data.nasdaq.com/api/v3 and sends your API key as a query parameter. On success you get status, http_status, and data. A failed call raises an error on the error boundary event. The key never goes on the input and never comes back in the result.

Many tables are licensed. Do not cache them or resell them. The public docs site docs.data.nasdaq.com no longer serves the REST reference. This node still calls the /api/v3 paths below, which is what the product accepts. Nasdaq's client also offers transforms, row caps by another name, bulk zip downloads, and point-in-time reads. This node does not send those.

Leave operation blank on the input to use the Operation setting.

dataset_get reads one time series from /datasets/{database_code}/{dataset_code}.json. database_code and dataset_code are required. Optional filters are start_date, end_date, limit, collapse, and order.

datatable_get reads one table from /datatables/{publisher}/{table}.json. publisher and table are required. Large tables come back one page at a time. Send qopts.per_page for the page size and qopts.cursor_id from the previous response to continue. This node does not send column filters. If you need a smaller page, lower qopts.per_page and follow the cursor.

metadata_get reads the description of a dataset from /datasets/{database_code}/{dataset_code}/metadata.json. database_code and dataset_code are required. It does not return the data rows.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: dataset_get, datatable_get, metadata_get.

collapse
How dataset_get groups the series. Text. Optional. Used only by dataset_get.
Allowed values: daily, weekly, monthly, quarterly, annual.

database_code
The dataset publisher or database code. Text. Required for dataset_get and metadata_get. Example: WIKI.

dataset_code
The dataset code inside that database. Text. Required for dataset_get and metadata_get. Example: FB.

end_date
Last day to include, as YYYY-MM-DD. Text. Optional. Used by dataset_get.

limit
How many rows dataset_get should return. Number. Optional. Example: 100. A stored 0 means you have not set a limit.

order
Sort direction for dataset_get. Text. Optional.
Allowed values: asc, desc.

publisher
The datatable publisher code. Text. Required for datatable_get. Example: ZACKS.

qopts.cursor_id
The cursor from a previous datatable_get response. Text. Optional. Send it to read the next page.

qopts.per_page
How many datatable rows to return on this page. Text. Optional. Example: 10000.

start_date
First day to include, as YYYY-MM-DD. Text. Optional. Used by dataset_get.

table
The datatable code. Text. Required for datatable_get. Example: FC.

Output port: output
You receive this object when Nasdaq Data Link returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from Nasdaq Data Link.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The API key is not included. A datatable page may include the next cursor. Copy that value into qopts.cursor_id for the next call.

Settings

Operation
Required. The call used when the input does not set operation.
Default: dataset_get.
Allowed values: dataset_get, datatable_get, metadata_get.

Api Key
Required. Stored as api_key. Your Nasdaq Data Link key, sent as a query parameter. Store it as a secret. A missing or sample key can return only a sample of a table.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 30 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means a required code is missing, such as database_code and dataset_code, or publisher and table. AUTH_FAILED means the key was rejected. RATE_LIMITED means you sent too many calls, or a table page was too large. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. Premium tables fail or return a sample when the key is not licensed for them. If the cursor is stale, request the first page again and follow the new cursor.
