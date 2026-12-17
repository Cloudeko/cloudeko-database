package dev.cloudeko.database.sqlserver;

import dev.cloudeko.database.contract.DialectContract;

class SqlServerContractTest extends DialectContract {

  SqlServerContractTest() {
    super(new SqlServerTestDatabase());
  }
}
