CLEARBIT

What this node is for
Clearbit looks up a company or a person through the Clearbit Enrichment API on the
legacy hosts dated 2019-12-19. The label is Clearbit Enrichment (legacy hosts,
2019-12-19). Category: CRM and Marketing. Version 1.0.0.

How it works
Choose one operation and send the lookup. The key is an API key sent as a Bearer token.
You own that legacy key. Clearbit was acquired by HubSpot. The legacy enrichment hosts
still answer. New API keys are not issued. HubSpot Breeze is not a second copy of this
node. The Logo API is retired. The node library does not publish a node definition file
for this built-in, so the operations below are the ones named on the catalog document.

company.autocomplete
Suggests companies from a partial name.

company.lookup
Looks up one company.

person.lookup
Looks up one person. This is personal data. Map and keep only the fields the workflow needs.

Input port
The catalog does not publish the input fields one by one. Send one enrichment request
for the operation you chose. Do not put the API key on the input. Store the key as a
secret binding. Do not place it in the graph as a literal.

Output port
The catalog does not publish the output fields one by one. You receive the enrichment
result for that operation. There is one output, the same general shape as the other CRM
enrichment nodes.

Settings
The catalog does not publish a settings list beyond the operation and the legacy key.
The key is required for a live call and is sent as a Bearer token.
Allowed values for the operation: company.autocomplete, company.lookup, or person.lookup.
Allowed values for the key: a legacy Clearbit key you already hold.

When the call fails
Check that the key is a legacy Clearbit key and that the operation is one of the three
above. Do not point this node at a newly issued HubSpot token and expect the 2019-12-19
enrichment contract. Do not log the key or a full person record you do not need.
