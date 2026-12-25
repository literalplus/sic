# sic

__sic__ is a web application built to manage quotes attributed to people. It is based on 
[Tingo](https://github.com/literalplus/tingo), which uses technologies like
AngularJS, lesscss and the Spring Framework.

## What is it

Specifically, _sic_ allows anyone knowing a secret code to register, view and manage quotes and people.
It also provides a convenient print view which allows people to print quotes for displaying them on a
wall or something. (This is totally not what we did with teacher quotes) They can also select multiple quotes for printing into a single file or print
all quotes with a specific rating.

## Installation

To install _sic_, you first need Java 17 or later and Node.js 22 with npm available on `PATH`, then build it
(assuming you're on GNU/Linux, other platforms work similarly). The Gradle build uses system Node.js so it also works
on NixOS, where downloaded generic Linux Node.js binaries cannot run:

````bash
git clone https://github.com/literalplus/sic.git
cd sic
./gradlew build
cp application.yml-default application.yml
````

Then, you need to edit the `application.yml` config file with your favourite editor and insert database credentials.
sic uses PostgreSQL 17.6. You do not need to perform any database setup except for creating the database you named in
your config file. (`sic` by default)

You can then run the application either using Gradle directly:

````bash
./gradlew bootRun
````

or by running the `.jar` file created in the `build/libs/` directory.

It will start on port 8080 by default.

### Authentication settings

Authentication attempts to `/auth/login`, `/auth/register`, and `/auth/guest` share
a per-client limit of 20 requests per minute. Configure it with
`sic.auth.rate-limit.requests`, `sic.auth.rate-limit.window` (for example `1m`),
and `sic.auth.rate-limit.max-clients` (default 10000). When the client table is
full, new clients are rejected until a slot expires. The limit is per application
instance; multiple replicas need a shared rate limiter to enforce a global limit.
The Micrometer counter `sic.auth.rate_limit.rejected` records rejected requests;
expose it through your existing metrics setup if monitoring is desired.

By default, forwarded addresses are trusted from RFC 1918, loopback and link-local
IPv4 addresses, and IPv6 ULA addresses. These broad defaults let any directly
connected client in those ranges spoof `X-Forwarded-For`. Restrict
`sic.auth.rate-limit.trusted-proxies` to the exact addresses or CIDR ranges of
the proxies whose connections reach the application, particularly when other
private-network clients can connect directly. The Helm value
`authRateLimit.trustedProxies` sets this property. Only trust proxies that sanitize
or append the actual client address to `X-Forwarded-For`; include all trusted hops
in the chain. Otherwise clients behind an untrusted proxy share a limit. Do not
enable container-level forwarded-header processing, which would replace the peer
address before it can be checked.

The authentication cookie is `Secure` by default. For local HTTP development only,
set `sic.secure-auth-cookie: false` in your local configuration. Production should
use HTTPS and keep this setting enabled.

## Deployment

```bash
docker build -t images.lit.plus/sic:latest .
docker push images.lit.plus/sic:latest
helm install sic charts/sic --namespace=tingo-sic
```

## License

This project is licensed under the Apache License, Version 2.0. You can find a copy in the `LICENSE` file.

## Support

Please, just open an issue at [GitHub](https://github.com/literalplus/sic/issues). Pull Requests are obviously welcome. 
