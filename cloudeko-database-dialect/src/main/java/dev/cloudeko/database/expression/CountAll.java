package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.StatementWriter;

/** {@code COUNT(*)}, the number of rows. */
public record CountAll() implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("COUNT(*)");
  }
}
