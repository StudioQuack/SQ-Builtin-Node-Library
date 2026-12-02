Abstract API

What this node is for

Abstract API official API via the engine (the operation list). Operations: ip_geolocate, phone_validate, email_validate, vat_validate, exchange_live, company_enrich, holiday_list.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Docs: https://docs.abstractapi.com. Company Enrichment is Version 2 (https://docs.abstractapi.com/api/company-enrichment). Per-product AbstractAPI terms and keys. Phone/email are PII.

The calls you can run

ip_geolocate
Ip geolocate. Method GET. Path ipgeolocation.abstractapi.com/v1/. The call requires ip_geolocation_api_key. Query fields: ip_address and ip_geolocation_api_key.

phone_validate
Phone validate. Method GET. Path phonevalidation.abstractapi.com/v1/. The call requires phone and phone_validation_api_key. Query fields: phone and phone_validation_api_key.

email_validate
Email validate. Method GET. Path emailvalidation.abstractapi.com/v1/. The call requires email and email_validation_api_key. Query fields: email and email_validation_api_key.

vat_validate
Vat validate. Method GET. Path vat.abstractapi.com/v1/. The call requires vat_number and vat_api_key. Query fields: vat_number and vat_api_key.

exchange_live
Exchange live. Method GET. Path exchange-rates.abstractapi.com/v1/live/. The call requires exchange_rates_api_key. Query fields: base and exchange_rates_api_key.

company_enrich
Company enrich. Method GET. Path companyenrichment.abstractapi.com/v2. The call requires domain and company_enrichment_api_key. Query fields: domain and company_enrichment_api_key.

holiday_list
Holiday list. Method GET. Path holidays.abstractapi.com/v1/. The call requires country and holidays_api_key. Query fields: country, year, month, day, and holidays_api_key.

Input port: input

This port is required. Send one object. One Abstract API request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"ip_geolocate"}.

operation
Which official HTTP operation to run. Accepted values: ip_geolocate, phone_validate, email_validate, vat_validate, exchange_live, company_enrich, holiday_list. Default: first listed or instance operation. Example: 'ip_geolocate'.
Optional.
Allowed values: ip_geolocate, phone_validate, email_validate, vat_validate, exchange_live, company_enrich, or holiday_list. Default is first.

base
Currency base for exchange_rates. Example: USD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

country
ISO country for holidays. Example: US.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

day
Holiday day 1 to 31.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

domain
Domain for company_enrichment or similar. Example: example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
Email for email_validate. Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ip_address
IPv4/IPv6 for ip_geolocate. Example: 8.8.8.8.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

month
Holiday month 1 to 12.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

phone
E.164 phone for phone_validate. Example: +14155552671.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

vat_number
VAT number for vat_validate. Example: DE123456789.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

year
Holiday year. Example: 2026.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: {status:'ok', http_status, data}. Secrets never echoed. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is omitted. Accepted values: ip_geolocate, phone_validate, email_validate, vat_validate, exchange_live, company_enrich, holiday_list.
Required.
Allowed values: ip_geolocate, phone_validate, email_validate, vat_validate, exchange_live, company_enrich, or holiday_list. Default is ip_geolocate.

IP Geolocation Api Key
Abstract IP Geolocation API key, sent as query api_key by ip_geolocate (ipgeolocation.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Phone Validation Api Key
Abstract Phone Validation API key, sent as query api_key by phone_validate (phonevalidation.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Email Validation Api Key
Abstract Email Validation API key, sent as query api_key by email_validate (emailvalidation.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

VAT Validation Api Key
Abstract VAT Validation API key, sent as query api_key by vat_validate (vat.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Exchange Rates Api Key
Abstract Exchange Rates API key, sent as query api_key by exchange_live (exchange-rates.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Company Enrichment Api Key
Abstract Company Enrichment API key, sent as query api_key by company_enrich (companyenrichment.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Public Holidays Api Key
Abstract Public Holidays API key, sent as query api_key by holiday_list (holidays.abstractapi.com). Abstract issues a distinct key per API, so this key works only for that product. Required only when that operation runs; leave blank otherwise. Bind a StudioQuack secret; never log, never put on INPUT. Example:.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Timeout Seconds
Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Default is 20.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
