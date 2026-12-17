package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.Statement;
import dev.cloudeko.database.statement.StatementWriter;

/**
 * A statement in parentheses, used as a value or as a source.
 *
 * @param statement the statement
 */
public record Subquery(Statement statement) implements Expression {

  public Subquery {
    statement.requireNestable();
  }

  @Override
  public void render(StatementWriter sql) {
    sql.append("(").render(statement).append(")");
  }
}
