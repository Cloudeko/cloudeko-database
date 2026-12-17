package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.StatementWriter;

/** All columns of the current source, for example {@code "t0".*}. */
public record AllColumns() implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append(sql.qualifier() + ".*");
  }
}
