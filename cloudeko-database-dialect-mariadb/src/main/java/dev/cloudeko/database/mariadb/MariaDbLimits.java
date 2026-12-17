package dev.cloudeko.database.mariadb;

import dev.cloudeko.database.statement.Clause;
import dev.cloudeko.database.statement.Limit;
import dev.cloudeko.database.statement.Offset;
import dev.cloudeko.database.statement.Statement;
import dev.cloudeko.database.statement.StatementWriter;
import java.util.function.UnaryOperator;

final class MariaDbLimits implements UnaryOperator<Statement> {

  @Override
  public Statement apply(Statement statement) {
    if (statement.has(Offset.class) && !statement.has(Limit.class)) {
      return statement.before(Offset.class, new AllRows());
    }
    return statement;
  }

  record AllRows() implements Clause {

    @Override
    public void render(StatementWriter sql) {
      sql.append("LIMIT " + Long.toUnsignedString(-1L));
    }
  }
}
