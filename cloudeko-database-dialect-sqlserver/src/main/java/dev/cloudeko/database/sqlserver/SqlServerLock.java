package dev.cloudeko.database.sqlserver;

import dev.cloudeko.database.LockMode;
import dev.cloudeko.database.statement.Clause;
import dev.cloudeko.database.statement.From;
import dev.cloudeko.database.statement.Lock;
import dev.cloudeko.database.statement.Statement;
import dev.cloudeko.database.statement.StatementWriter;
import java.util.Map;
import java.util.function.UnaryOperator;

final class SqlServerLock implements UnaryOperator<Statement> {

  private static final Map<LockMode, String> HINTS = Map.of(LockMode.SHARE, "HOLDLOCK, ROWLOCK", LockMode.UPDATE,
      "UPDLOCK, ROWLOCK", LockMode.UPDATE_SKIP_LOCKED, "UPDLOCK, ROWLOCK, READPAST", LockMode.UPDATE_NOWAIT,
      "UPDLOCK, ROWLOCK, NOWAIT");

  @Override
  public Statement apply(Statement statement) {
    return statement.find(Lock.class).flatMap(lock -> statement.find(From.class).map(from -> statement
        .remove(lock).replace(from, new HintedFrom(HINTS.get(lock.mode()))))).orElse(statement);
  }

  record HintedFrom(String hints) implements Clause {

    @Override
    public void render(StatementWriter sql) {
      sql.append("FROM ").render(sql.source()).append(" AS " + sql.qualifier() + " WITH (" + hints + ")");
    }
  }
}
