package dev.cloudeko.database.sqlserver;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.StatementWriter;

record SqlServerObject(Include.One include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("JSON_QUERY((").render(include.rows().with(new SqlServerArray.ForJson(
        "FOR JSON PATH, INCLUDE_NULL_VALUES, WITHOUT_ARRAY_WRAPPER"))).append("))");
  }
}
