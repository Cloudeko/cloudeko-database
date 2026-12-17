module dev.cloudeko.database {
  requires transitive dev.cloudeko.aip.api;
  requires dev.cloudeko.aip.ebnf;

  exports dev.cloudeko.database;
  exports dev.cloudeko.database.expression;
  exports dev.cloudeko.database.filter;
  exports dev.cloudeko.database.statement;
}
