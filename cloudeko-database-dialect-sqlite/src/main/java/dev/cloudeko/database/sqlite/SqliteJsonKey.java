package dev.cloudeko.database.sqlite;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.expression.JsonKey;
import dev.cloudeko.database.statement.StatementWriter;

record SqliteJsonKey(JsonKey key) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("CAST(json_extract(").column(key.column()).append(", ").param(key.path()).append(") AS TEXT)");
  }
}
