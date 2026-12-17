package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.Sort;
import dev.cloudeko.database.statement.StatementWriter;
import java.util.List;

/**
 * {@code ROW_NUMBER() OVER (ORDER BY ...)}.
 *
 * @param sorts the sort keys of the window
 */
public record RowNumber(List<Sort> sorts) implements Expression {

  public RowNumber {
    sorts = List.copyOf(sorts);
  }

  @Override
  public void render(StatementWriter sql) {
    sql.append("ROW_NUMBER() OVER (ORDER BY ").render(sorts, ", ").append(")");
  }
}
