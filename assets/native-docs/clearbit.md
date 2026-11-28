# Clearbit

## Overview

Clearbit calls the Clearbit Enrichment API as published for the legacy hosts dated 2019-12-19. Label: Clearbit Enrichment (legacy hosts, 2019-12-19). Category: CRM & Marketing. Version 1.0.0. Job type: `custom-script-executor`. Palette icon key: `person_search`.

Clearbit was acquired by HubSpot. The legacy enrichment hosts still answer. New API keys are not issued. HubSpot Breeze is not a second copy of this node. The Logo API is retired.

## Operations

| Operation | Meaning |
| --- | --- |
| `company.autocomplete` | Suggest companies from a partial name. |
| `company.lookup` | Look up one company. |
| `person.lookup` | Look up one person. |

Auth is an API key sent as a Bearer token. The customer owns that legacy key.

## Ports

One input and one output, the same shape as the other CRM enrichment nodes.

## Usage notes

- Person lookup is personal data. Map and retain only the fields the workflow needs.
- Do not point this node at a newly issued HubSpot token and expect the 2019-12-19 enrichment contract.
- Store the key as a secret binding. Do not place it in the graph as a literal.
