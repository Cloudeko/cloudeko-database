package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.StatementWriter;

/** The {@code NULL} literal. */
public record Null() implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append("NULL");
  }
}
