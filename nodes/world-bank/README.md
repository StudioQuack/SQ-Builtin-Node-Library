WORLD BANK

What this node is for

Operations: indicator_get, country_list, catalog_search.
https://datahelpdesk.worldbank.org/knowledgebase/articles/889392-about-the-indicators-api-documentation.
World Bank Indicators API v2. No key. Attribution to World Bank. Dataset licences still
apply. Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.worldbank.org/v2. This call does not send an API key. On success
the output has status ok, the HTTP status, and data with the parsed body. Leave optional
fields blank when you are not using them. Keep credentials in the settings. Indicators
API v2 does not use an API key. Version 1 is retired. A sample call is
https://api.worldbank.org/v2/country/all/indicator/SP.POP.TOTL. This node uses the v2
base.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

indicator_get

GET https://api.worldbank.org/v2/country/{country}/indicator/{indicator}?format=json.
Requires country and indicator. Path fields: country and indicator. Query fields: date,
per_page, page, and mrv.

country_list

GET https://api.worldbank.org/v2/country?format=json. No input field is marked required.
Query fields: per_page, page, region, and incomeLevel.

catalog_search

GET https://api.worldbank.org/v2/indicator?format=json. No input field is marked
required. Query fields: per_page, page, and source.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One World Bank
request. Set operation plus the fields that operation requires. Do not put secrets on
this port. Example: {"operation":"indicator_get"}.

operation

Which official HTTP operation to run. Accepted values: indicator_get or country_list or
catalog_search. Default: first listed or instance operation. Example: 'indicator_get'.
Optional.
Allowed values: indicator_get, country_list, and catalog_search.
Default: first listed or instance operation.

country

Country. Indicator_get requires it in the URL path. Optional here. Required for
indicator_get.
Allowed values: text.

date

Date. Indicator_get can send it as a query parameter. Optional.
Allowed values: text.

incomeLevel

IncomeLevel. Country_list can send it as a query parameter. Optional.
Allowed values: text.

indicator

Indicator. Indicator_get requires it in the URL path. Optional here. Required for
indicator_get.
Allowed values: text.

mrv

Mrv. Indicator_get can send it as a query parameter. Optional.
Allowed values: text.

page

Page. Indicator_get can send it as a query parameter. country_list can send it as a
query parameter. catalog_search can send it as a query parameter. Optional.
Allowed values: text.

per_page

Per page. Indicator_get can send it as a query parameter. country_list can send it as a
query parameter. catalog_search can send it as a query parameter. Optional.
Allowed values: text.

region

Region. Country_list can send it as a query parameter. Optional.
Allowed values: text.

source

Source. Catalog_search can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: {status:'ok', http_status, data}.
Secrets never echoed. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is omitted. Accepted values: indicator_get,
country_list, catalog_search. Required.
Allowed values: indicator_get, country_list, and catalog_search.
Default: indicator_get.

Timeout Seconds

Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
