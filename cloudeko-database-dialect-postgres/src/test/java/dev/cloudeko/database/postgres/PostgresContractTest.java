package dev.cloudeko.database.postgres;

import dev.cloudeko.database.contract.DialectContract;

class PostgresContractTest extends DialectContract {

  PostgresContractTest() {
    super(new PostgresTestDatabase());
  }
}
