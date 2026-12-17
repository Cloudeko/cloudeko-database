package dev.cloudeko.database.mariadb;

import dev.cloudeko.database.statement.Clause;
import dev.cloudeko.database.statement.StatementWriter;

record MariaDbEmptyRow() implements Clause {

  @Override
  public void render(StatementWriter sql) {
    sql.append("() VALUES ()");
  }
}
