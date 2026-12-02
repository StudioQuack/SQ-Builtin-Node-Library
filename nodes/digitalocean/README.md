DIGITALOCEAN

What this node is for
Docs: https://docs.digitalocean.com/reference/api/reference/. Operations: droplet_create,
droplet_get, droplet_power, snapshot_create, domain_create, ssh_key_add, k8s_get, volume_list,
listen. DigitalOcean API v2.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.digitalocean.com/v2. The node sends Token in the Authorization header, after Bearer.
A successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out.

Operations

droplet_create
The node sends POST /droplets. Required: name, region, size, image.

droplet_get
The node sends GET /droplets/droplet_id. Required: droplet_id.

droplet_power
The node sends POST /droplets/droplet_id/actions. Required: droplet_id, type.

snapshot_create
The node sends POST /droplets/droplet_id/actions. Required: droplet_id.

domain_create
The node sends POST /domains. Required: name.

ssh_key_add
The node sends POST /account/keys. Required: name, public_key.

k8s_get
The node sends GET /kubernetes/clusters/cluster_id. Required: cluster_id.

volume_list
The node sends GET /volumes. No extra field is required.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Which official API call to run. Accepted values: droplet_create, droplet_get, droplet_power,
snapshot_create, domain_create, ssh_key_add, k8s_get, volume_list, listen. Prefer the instance
config operation select. Example: 'droplet_create'.
Optional. Text.
Allowed values: droplet_create (Droplet Create), droplet_get (Droplet Get), droplet_power
(Droplet Power), snapshot_create (Snapshot Create), domain_create (Domain Create), ssh_key_add
(Ssh Key Add), k8s_get (K8s Get), volume_list (Volume List), listen (Listen (Incoming)).

droplet_id
Droplet id. Required for droplet_get, droplet_power, snapshot_create.
Optional. Text.

cluster_id
Kubernetes cluster id. Required for k8s_get.
Optional. Text.

type
droplet_power action type. Accepted values: power_on, power_off, shutdown, reboot, power_cycle,
password_reset. snapshot_create uses type=snapshot. Required for droplet_power.
Optional. Text.

name
droplet / domain / ssh key / snapshot name. Required for droplet_create, domain_create,
ssh_key_add.
Optional. Text.

region
Slug such as nyc3 for droplet_create and volume_list. Required for droplet_create.
Optional. Text.

size
droplet_create size slug. Example: s-1vcpu-1gb. Required for droplet_create.
Optional. Text.

image
droplet_create image slug or id (not a file). Example: ubuntu-24-04-x64. Required for
droplet_create.
Optional. Text.

ssh_keys
droplet_create ssh_keys: fingerprint or id list. Used by droplet_create.
Optional. A list.

ip_address
Sent with the call as ip address. Used by domain_create.
Optional. Text.

public_key
Sent with the call as public key. Required for ssh_key_add.
Optional. Text.

backups
droplet_create backups. Used by droplet_create.
Optional. Yes or no.

ipv6
droplet_create ipv6. Used by droplet_create.
Optional. Yes or no.

monitoring
droplet_create monitoring. Used by droplet_create.
Optional. Yes or no.

tags
droplet_create tags. Used by droplet_create.
Optional. A list.

user_data
droplet_create cloud-init user_data. Used by droplet_create.
Optional. Text.

volumes
droplet_create volume ids to attach. Used by droplet_create.
Optional. A list.

vpc_uuid
droplet_create VPC uuid. Used by droplet_create.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.

Settings

Operation
Official API operation. Accepted values: droplet_create, droplet_get, droplet_power,
snapshot_create, domain_create, ssh_key_add, k8s_get, volume_list, listen.
Required. A choice.
Allowed values: droplet_create (Droplet Create), droplet_get (Droplet Get), droplet_power
(Droplet Power), snapshot_create (Snapshot Create), domain_create (Domain Create), ssh_key_add
(Ssh Key Add), k8s_get (K8s Get), volume_list (Volume List), listen (Listen (Incoming)).
Default: droplet_create.

Token
DigitalOcean personal access token. Authorization: Bearer. Store this as a secret. Do not send
it on the input.
Required. A secret.

Timeout (seconds)
Connect + read timeout. Default 25. Keep at or below the engine stateful budget (~300s).
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
