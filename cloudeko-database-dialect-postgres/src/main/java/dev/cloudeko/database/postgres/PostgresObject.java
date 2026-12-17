package dev.cloudeko.database.postgres;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.StatementWriter;

record PostgresObject(Include.One include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    String alias = sql.alias();
    sql.append("(SELECT to_jsonb(" + alias + ") FROM (").render(include.rows()).append(") AS " + alias + ")");
  }
}
