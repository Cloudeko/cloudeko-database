package dev.cloudeko.database.mariadb;

import dev.cloudeko.database.contract.DialectContract;

class MariaDbContractTest extends DialectContract {

  MariaDbContractTest() {
    super(new MariaDbTestDatabase());
  }
}
