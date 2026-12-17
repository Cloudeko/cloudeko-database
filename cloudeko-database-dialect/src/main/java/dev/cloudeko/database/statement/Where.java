package dev.cloudeko.database.statement;

import dev.cloudeko.database.filter.Filter;

/**
 * {@code WHERE}.
 *
 * @param filter the condition
 */
public record Where(Filter filter) implements Clause {

  @Override
  public void render(StatementWriter sql) {
    sql.append("WHERE ").render(filter);
  }
}
