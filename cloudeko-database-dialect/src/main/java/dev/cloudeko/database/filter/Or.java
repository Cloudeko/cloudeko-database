package dev.cloudeko.database.filter;

import dev.cloudeko.database.statement.StatementWriter;
import java.util.List;

/**
 * {@code OR} of filters. An empty list renders {@code (1 = 0)}.
 *
 * @param operands the filters
 */
public record Or(List<Filter> operands) implements Filter {

  public Or {
    operands = List.copyOf(operands);
  }

  @Override
  public void render(StatementWriter sql) {
    new Junction(operands, " OR ", "(1 = 0)").render(sql);
  }
}
