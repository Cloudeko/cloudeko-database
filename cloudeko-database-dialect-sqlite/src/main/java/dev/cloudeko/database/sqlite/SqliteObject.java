package dev.cloudeko.database.sqlite;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.StatementWriter;

record SqliteObject(Include.One include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    String alias = sql.alias();
    sql.append("(SELECT ");
    include.object(sql, "json_object", alias, value -> "json(" + value + ")");
    sql.append(" FROM (").render(include.rows()).append(") AS " + alias + ")");
  }
}
