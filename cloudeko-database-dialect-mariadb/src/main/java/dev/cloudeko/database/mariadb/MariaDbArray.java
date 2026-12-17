package dev.cloudeko.database.mariadb;

import dev.cloudeko.database.expression.Expression;
import dev.cloudeko.database.statement.Clause;
import dev.cloudeko.database.statement.Include;
import dev.cloudeko.database.statement.Limit;
import dev.cloudeko.database.statement.Offset;
import dev.cloudeko.database.statement.OrderBy;
import dev.cloudeko.database.statement.Select;
import dev.cloudeko.database.statement.Sort;
import dev.cloudeko.database.statement.Statement;
import dev.cloudeko.database.statement.StatementWriter;
import java.util.List;
import java.util.stream.Stream;

record MariaDbArray(Include.Many include) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    Statement rows = new MariaDbLimits().apply(include.rows());
    List<Clause> paging = Stream.of(Limit.class, MariaDbLimits.AllRows.class, Offset.class)
        .flatMap(type -> rows.find(type).stream()).map(Clause.class::cast).toList();
    List<Clause> rest = rows.clauses().stream().filter(clause -> !paging.contains(clause)
        && !(clause instanceof OrderBy)).toList();
    Statement aggregate = new Statement(rows.source(), rest);
    Select select = aggregate.find(Select.class).orElseThrow();
    Expression array = new ArrayAgg(new MariaDbObject.Pairs(include), include.sorts(), paging);
    sql.append("COALESCE((").render(aggregate.replace(select, new Select(false, List.of(array))))
        .append("), JSON_ARRAY())");
  }

  record ArrayAgg(Expression value, List<Sort> sorts, List<Clause> paging) implements Expression {

    @Override
    public void render(StatementWriter sql) {
      sql.append("JSON_ARRAYAGG(").render(value);
      if (!sorts.isEmpty()) {
        sql.append(" ORDER BY ").render(sorts, ", ");
      }
      for (Clause clause : paging) {
        sql.append(" ").render(clause);
      }
      sql.append(")");
    }
  }
}
