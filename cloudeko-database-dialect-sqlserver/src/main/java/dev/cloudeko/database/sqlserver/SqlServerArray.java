package dev.cloudeko.database.sqlserver;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Clause;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.StatementWriter;

record SqlServerArray(Include.Many include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("JSON_QUERY(COALESCE((").render(include.rows().with(new ForJson("FOR JSON PATH, INCLUDE_NULL_VALUES")))
        .append("), '[]'))");
  }

  record ForJson(String sql) implements Clause {

    @Override
    public void render(StatementWriter writer) {
      writer.append(sql);
    }
  }
}
