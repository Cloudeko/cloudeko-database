package dev.cloudeko.database.expression;

import dev.cloudeko.database.statement.StatementWriter;

/**
 * A column of a relation of the query, qualified with the alias of the relation.
 *
 * @param relation the name of the relation
 * @param name the column name
 */
public record Path(String relation, String name) implements Expression {

  @Override
  public void render(StatementWriter sql) {
    sql.path(relation, name);
  }
}
