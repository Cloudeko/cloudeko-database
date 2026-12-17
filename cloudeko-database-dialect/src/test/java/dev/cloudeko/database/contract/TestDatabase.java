package dev.cloudeko.database.contract;

import dev.cloudeko.database.Dialect;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

public interface TestDatabase {

  Dialect dialect();

  Connection connect() throws SQLException;

  Map<String, String> types();

  boolean returnsUpdatedRows() throws SQLException;

  boolean includesWholeRows();

  boolean keepsDecimals();

  boolean locksRows();

  boolean refusedLock(SQLException failure);
}
