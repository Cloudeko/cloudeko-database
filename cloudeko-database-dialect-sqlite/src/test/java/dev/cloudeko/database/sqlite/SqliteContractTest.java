package dev.cloudeko.database.sqlite;

import dev.cloudeko.database.contract.DialectContract;

class SqliteContractTest extends DialectContract {

  SqliteContractTest() {
    super(new SqliteTestDatabase());
  }
}
