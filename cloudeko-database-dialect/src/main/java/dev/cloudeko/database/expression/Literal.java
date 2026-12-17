package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.StatementWriter;

/**
 * An integer literal, rendered in the SQL text.
 *
 * @param value the integer
 */
public record Literal(long value) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.append(Long.toString(value));
  }
}
