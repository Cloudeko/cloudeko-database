package dev.cloudeko.database.sqlite;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.StatementWriter;

record SqliteArray(Include.Many include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    String alias = sql.alias();
    sql.append("(SELECT COALESCE(json_group_array(");
    include.object(sql, "json_object", alias, value -> "json(" + value + ")");
    if (include.hasOrder()) {
      sql.append(" ORDER BY " + alias + ".").name(Include.ROW_NUMBER);
    }
    sql.append("), '[]') FROM (").render(include.numberRows()).append(") AS " + alias + ")");
  }
}
