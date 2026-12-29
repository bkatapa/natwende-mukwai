# natwende

## Quarkus service

Build and run the service from the repository root:

```powershell
mvn -N install
mvn -f natwende-client\pom.xml install
mvn -f natwende-datamodel\pom.xml install
mvn -f natwende-service\pom.xml quarkus:dev
```

The `dev` and `test` profiles use an in-memory H2 database. Production runs must provide `quarkus.datasource.db-kind`, `quarkus.datasource.jdbc.url`, and datasource credentials for the selected database.

## Quarkus web application

The web module uses the Quarkiverse PrimeFaces extension for Quarkus 4 and packages Facelets resources from `src/main/webapp` into the Quarkus application jar:

```powershell
mvn -pl natwende-web -am -DskipTests install
mvn -f natwende-web\pom.xml quarkus:dev
```

The application is served under `/natwende` and uses the same development/test H2 profiles as the service. The former JBoss security domain is not part of Quarkus; production authentication uses OIDC, with application roles and protected paths declared in `application.properties`.

Production authentication uses Quarkus OIDC web-app code flow. Configure the OIDC issuer and confidential client in the deployment environment; never commit the client secret:

```text
OIDC_AUTH_SERVER_URL=https://identity.example.com/realms/natwende
OIDC_CLIENT_ID=natwende-web
OIDC_CLIENT_SECRET=<secret-from-your-secret-manager>
OIDC_ROLES_CLAIM_PATH=groups
OIDC_PRINCIPAL_CLAIM=preferred_username
```

Register the application's external callback URI with the identity provider (normally `https://<public-host>/natwende/`). Ensure users receive a `groups` claim containing the application role names declared in `natwende-web/src/main/resources/application.properties`, and ensure the configured principal claim matches each user's existing local username so their Natwende profile can be loaded. Set `OIDC_ROLES_CLAIM_PATH` and `OIDC_PRINCIPAL_CLAIM` if the provider uses different claim names. The login page initiates OIDC sign-in by opening the protected dashboard. Development and test profiles do not enable OIDC.