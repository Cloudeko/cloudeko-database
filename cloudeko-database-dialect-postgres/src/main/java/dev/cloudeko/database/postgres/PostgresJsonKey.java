package dev.cloudeko.database.postgres;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.expression.JsonKey;
import dev.cloudeko.database.statement.StatementWriter;

record PostgresJsonKey(JsonKey key) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("(").column(key.column()).append(" ->> CAST(").param(key.key()).append(" AS text))");
  }
}
