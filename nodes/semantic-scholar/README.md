Semantic Scholar Search

What this node is for

Look up scholarly papers, citing/cited works, and authors on the Semantic Scholar Academic Graph (GET/POST Purpose: academic retrieval inside a workflow without a custom HTTP node. EXACT accepted input.action values (case-sensitive): 'search' or 'paper_details' or 'citations' or 'references' or 'author' or 'batch'. Omit or blank action becomes 'search'. Optional instance api_key is sent only as HTTP header x-api-key when non-blank (never logged). Official limits ( unauthenticated traffic shares a public pool documented at 1000 req/s (further throttled under load); an API key starts at 1 request/second across all endpoints (higher after review). Request a key. Example: {"action":"search","query":"attention is all you need","limit":10}.

How it works

Set the settings, then send one object on the input port. If the input includes operation, that value overrides the setting. The node returns one object on the output port.

Semantic Scholar documents paper search on the Academic Graph. The query is plain text. An API key, when you have one, is sent in the x-api-key header.

Input port: input

This port is required. Send one object. Per-invoke Academic Graph request, delivered as the input object (or currentNode.inputList with targetPortValue=input). Purpose: select one action and supply the identifiers/filters that action requires. EXACT action values (case-sensitive): 'search' or 'paper_details' or 'citations' or 'references' or 'author' or 'batch' (omit/blank becomes 'search'). query may be sent as alias 'q'. paper_ids may be a JSON string array or a comma-separated string. openAccessPdf is honored for search even though it is not a schema field (truthy becomes query param openAccessPdf=). Unknown action fails listing the six names. Example: {"action":"search","query":"graph neural networks","limit":10,"year":"2020-2024"}.

action
Which Academic Graph operation to run. Purpose: dispatch to one HTTP endpoint. Any other string fails with error "Unknown action: … Use 'search', 'paper_details', 'citations', 'references', 'author', or 'batch'.". Omit, blank, or missing becomes 'search'. Example: 'citations'.
Optional.
Allowed values: text.

query
Keyword query for paper search. Purpose: sent as GET /paper/search?query= when action='search'. Alias: input 'q' is used when 'query' is blank/missing. REQUIRED for search. blank/missing both query and q fails with error 'query is required for search action.'. Ignored for other actions. Example: 'transformer attention is all you need'.
Optional.
Allowed values: any non-empty Unicode string.

paper_id
Identifier of one paper. Purpose: path segment for paper_details, citations, and references (URL-encoded). DOI:10.18653/v1/N1from 8 to 3011), 'ARXIV:' / 'ArXiv:', 'PMID:', 'CorpusId:', 'ACL:', 'MAG:'. REQUIRED when action is paper_details (error: 'paper_id is required. Use DOI:xxx, ArXiv:xxx, PMID:xxx, or S2 paper ID.'), citations, or references (error: 'paper_id is required for action.'). Ignored for search/author/batch. Example: 'DOI:10.1038/nature14539'.
Optional.
Allowed values: text.

paper_ids
Bulk paper identifiers for action='batch'. Purpose: JSON body {"ids":[.]} on POST /paper/batch (truncated to 500). Empty/missing fails with 'paper_ids array is required for batch action. Max 500.'. More than 500 ids are truncated, not rejected. Ignored for other actions. Example array: ["DOI:10.1038/nature14539","649def34f8be52c8b66281af98ae884c09aef7b9"]. Example string: 'DOI:10.1038/nature14539,ARXIV:1706.03762'.
Optional.
Allowed values: text.

author_id
Semantic Scholar author identifier. Purpose: path segment for GET /author/{id} when action='author' (URL-encoded). REQUIRED for author. blank/missing fails with 'author_id is required for author action.'. Ignored for other actions. Example: '1741101'.
Optional.
Allowed values: text.

fields
Comma-separated paper field projection for search, paper_details, and batch. Purpose: query param fields= on those calls. Omit/blank becomes the node default paper field set (title through referenceCount, including tldr and openAccessPdf). citations/references ignore this and always request title,authors,year,citationCount,externalIds,venue. author ignores this and always requests name,affiliations,paperCount,citationCount,hIndex,externalIds. Example: 'title,year,citationCount,externalIds'.
Optional.
Allowed values: text.

limit
Page size for search, citations, and references. Purpose: query param limit= (capped per action). Omit/blank/non-numeric becomes 100. search is capped with min(limit, 100). citations and references are capped with min(limit, 1000). Ignored for paper_details, author, and batch. Example: 10. Example for a citation crawl page: 200.
Optional.
Allowed values: integers.

offset
Zero-based pagination offset for search, citations, and references. Purpose: query param offset=. Omit/blank/non-numeric becomes 0. Ignored for paper_details, author, and batch. Combined with limit to walk result windows (search also returns total_results). Example: 0. Example next page after limit=100: 100.
Optional.
Allowed values: integers ≥ 0.

year
Publication-year filter for action='search' only. Purpose: query param year= when non-blank. Blank/omitted becomes no year filter. Ignored for other actions. Example: '2020-2024'. Example single year: '2024'.
Optional.
Allowed values: text.

venue
Venue filter for action='search' only. Purpose: query param venue= when non-blank. 'Nature,Science'). Blank/omitted becomes no venue filter. Ignored for other actions. Example: 'NeurIPS'. Example multi: 'ICML,ICLR'.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success always has status='ok' and action equal to the dispatch value. Extra keys by action: search becomes query, total_results, papers_returned, offset, papers[]; paper_details becomes paper; citations becomes paper_id, citations_returned, citations[]; references becomes paper_id, references_returned, references[]; author becomes author; batch becomes papers_returned, papers[] (JSON array root, including null slots). Example success: {"status":"ok","action":"search","query":"gnn","total_results":1200,"papers_returned":10,"offset":0,"papers":[{"paperId":"abc","title":"…"}]}. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Outcome flag on a successful call. Purpose: let downstream nodes branch without parsing error. Absent on failure (use error instead). Never 'error'. failures omit this key. Example: 'ok'.
Required.
Allowed values: accepted value on success: 'ok.

papers_returned
Count of paper objects in this response page. Purpose: length of output.papers without scanning the array. Present for action='search' (len of data[]) and action='batch' (len of the JSON array root, including nulls for unknown ids). Integer ≥ 0. Absent for paper_details, citations, references, author. Example: 10.
Optional.
Allowed values: a number.

total_results
Estimated total matches for the search query (not the page size). Purpose: pagination against papers_returned + offset. Present only for action='search' (API field total, default 0). Integer ≥ 0. Example: 18420.
Optional.
Default: 0.
Allowed values: a number.

papers
Paper objects from search (API data[]) or batch (JSON array root). Purpose: titles, authors, ids, and requested fields for downstream nodes. Each element is a raw Semantic Scholar paper object (keys depend on fields; typically paperId, title, authors[], year, abstract, citationCount, venue, externalIds, openAccessPdf, tldr). Batch may include JSON null for an unknown id. Present for search and batch. Example: [{"paperId":"649def34f8be52c8b66281af98ae884c09aef7b9","title":"Attention Is All You Need","year":2017}].
Optional.
Allowed values: a list.

citations
Papers that cite the requested paper_id. Purpose: citation graph one hop outbound. Present only for action='citations'. Each element is the raw citingPaper object (not the wrapper {citingPaper:.}); missing citingPaper becomes {}. Fields requested: title,authors,year,citationCount,externalIds,venue. Pair with citations_returned (array length) and paper_id. Example: [{"paperId":"…","title":"Follow-on work","year":2019,"citationCount":42}].
Optional.
Allowed values: a list.

references
Papers cited by the requested paper_id. Purpose: citation graph one hop inbound (bibliography). Present only for action='references'. Each element is the raw citedPaper object; missing citedPaper becomes {}. Same field set as citations. Pair with references_returned and paper_id. Example: [{"paperId":"…","title":"Prior work","year":2015}].
Optional.
Allowed values: a list.

author
Author profile from GET /author/{id}. Purpose: name, affiliations, and bibliometrics for action='author'. Present only for that action. Raw API object; default fields: name, affiliations, paperCount, citationCount, hIndex, externalIds (plus authorId). Example: {"authorId":"1741101","name":"Ashish Vaswani","paperCount":42,"citationCount":120000,"hIndex":40}.
Optional.
Allowed values: an object.

Settings

API Key (Optional)
Optional Semantic Scholar API key. Purpose: HTTP header x-api-key on every Graph call from this instance; omitted entirely when blank so unauthenticated public limits apply. Bind a StudioQuack secret. do not paste a production key into the committed definition. Blank/missing becomes no x-api-key header (shared unauthenticated pool). Non-blank becomes header sent (introductory 1 request/second per official docs). Never logged, never copied onto output.error. Example: (leave empty) or a secret reference resolving to a key such as 'abc123…'.
Optional.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout (connect+read) for Semantic Scholar calls. Purpose: bound sandbox wait time so a hung Graph API cannot block the listener thread. Omit, blank, 0, or negative becomes 25. Example: 25. Example for a slow batch of 500 ids: 60. Keep at or below the daemon sandbox request budget.
Optional.
Default: 25.
Allowed values: positive integers.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
