package dev.cloudeko.database.mariadb;

import static dev.cloudeko.database.filter.Filter.eq;
import static org.assertj.core.api.Assertions.assertThat;

import dev.cloudeko.database.CollectionReference;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MariaDbDialectTest {

  private final CollectionReference orders = new MariaDbDialect().collection("orders");

  @Test
  @DisplayName("Writes the placeholders that its database clients expect by default")
  void placeholders() {
    assertThat(orders.query().where(eq("id", 1)).where(eq("state", "OPEN")).build().text()).contains("?")
        .contains("?");
  }
}
