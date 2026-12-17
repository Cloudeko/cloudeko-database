package dev.cloudeko.database.filter;

import dev.cloudeko.database.expression.Literal;
import dev.cloudeko.database.statement.Select;
import dev.cloudeko.database.statement.Statement;
import dev.cloudeko.database.statement.StatementWriter;
import java.util.List;

/**
 * {@code EXISTS} of a statement.
 *
 * @param rows the statement
 */
public record Exists(Statement rows) implements Filter {

  public Exists {
    rows.requireNestable();
  }

  @Override
  public void render(StatementWriter sql) {
    Statement one = rows.find(Select.class).map(select -> rows.replace(select, new Select(false, List.of(
        new Literal(1))))).orElse(rows);
    sql.append("EXISTS (").render(one).append(")");
  }
}
