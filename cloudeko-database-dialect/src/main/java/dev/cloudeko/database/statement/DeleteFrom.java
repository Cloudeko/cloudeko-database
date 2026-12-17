package dev.cloudeko.database.statement;

/** {@code DELETE FROM} with the statement's table. */
public record DeleteFrom() implements Clause {

  @Override
  public void render(StatementWriter sql) {
    sql.append("DELETE FROM " + sql.qualifier());
  }
}
