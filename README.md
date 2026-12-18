# Cloudeko Database

Cloudeko Database is a Java library that builds SQL statements for PostgreSQL, MariaDB, SQL Server and SQLite. You describe a
query, insert, update or delete with a fluent API. Cloudeko Database returns the SQL text and the values for its
placeholders. You run the statement with any database client, such as JDBC, R2DBC or the Vert.x SQL client.
Cloudeko Database does not connect to databases and does not need a schema.

## Get started

To add Cloudeko Database to a project and build your first query, see [Get started](docs/get-started.md). The
[docs](docs/README.md) cover queries, filters, writes and dialects.

## Modules

| Module                        | Package                            | Contents                                                     |
| ----------------------------- | ---------------------------------- | ------------------------------------------------------------ |
| `cloudeko-database-dialect`           | `dev.cloudeko.database`            | `Dialect`, `CollectionReference`, the builders, the exceptions |
|                               | `dev.cloudeko.database.expression` | `Expression` and its values                                  |
|                               | `dev.cloudeko.database.filter`     | `Filter`, its filters and filter text                        |
|                               | `dev.cloudeko.database.statement`  | The statement tree, `StatementWriter` and `Decorator`        |
| `cloudeko-database-dialect-postgres`  | `dev.cloudeko.database.postgres`   | `PostgresDialect`                                            |
| `cloudeko-database-dialect-mariadb`   | `dev.cloudeko.database.mariadb`    | `MariaDbDialect`                                             |
| `cloudeko-database-dialect-sqlserver` | `dev.cloudeko.database.sqlserver`  | `SqlServerDialect`                                           |
| `cloudeko-database-dialect-sqlite`    | `dev.cloudeko.database.sqlite`     | `SqliteDialect`                                              |

Each dialect module depends on `cloudeko-database-dialect`. Add only the dialect modules that you use.

## Run the tests

The tests of `cloudeko-database-dialect` that need no database check the statement tree, the decorators, every refusal
of the builders, and the errors of filter text. The contract tests run on the four databases: each dialect module
runs the suites that `DialectContract` lists, from the test JAR of `cloudeko-database-dialect`, against its database.

| Part of the contract tests              | Where it is                                          |
| --------------------------------------- | ---------------------------------------------------- |
| The tables and rows that each suite reads | `cloudeko-database-dialect/src/test/resources/fixture.sql`  |
| Cases of filter text and their rows     | `cloudeko-database-dialect/src/test/resources/filters/`      |
| The suites, one for each kind of statement or input | `cloudeko-database-dialect/src/test/java/.../contract/` |

Each suite loads the fixture once, and each test runs in a transaction that is rolled back, so tests do not see the
writes of other tests. The tests of `cloudeko-database-dialect-postgres` also check the docs: each link must lead to a page
and heading that exist, each Java example must compile, and an example followed by SQL must render that SQL.

Testcontainers starts PostgreSQL, MariaDB and SQL Server in Docker, and SQLite runs in process. Start Docker, then
run:

```sh
mvn verify
```

To test another server version, set its image with a system property:

| Property                         | Default                                      |
| -------------------------------- | -------------------------------------------- |
| `cloudeko.database.test.postgres.image`  | `postgres:17-alpine`                         |
| `cloudeko.database.test.mariadb.image`   | `mariadb:13.0`                               |
| `cloudeko.database.test.sqlserver.image` | `mcr.microsoft.com/mssql/server:2022-latest` |

For example: `mvn verify -Dcloudeko.database.test.mariadb.image=mariadb:11.4`.

To test the oldest version of each server that Cloudeko Database supports, run:

```sh
mvn verify -Poldest-databases
```

## Planned

- **Options of one dialect.** A way to ask for SQL that only one database has, such as PostgreSQL's `@>` for the
  value of a JSON key, which a GIN index answers. Today `Expression.key` renders `->>` on PostgreSQL, and no index
  answers that on any database. The GIN index itself would come from [Cloudeko Schema](https://github.com/cloudeko/cloudeko-schema),
  which cannot declare an index method yet.

## License

Apache License 2.0. See [LICENSE](LICENSE).
