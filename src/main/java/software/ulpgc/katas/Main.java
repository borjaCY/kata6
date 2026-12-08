package software.ulpgc.katas;

import software.ulpgc.katas.architecture.Person;
import software.ulpgc.katas.architecture.PersonStore;
import software.ulpgc.katas.infrastructure.SqlPersonStore;
import software.ulpgc.katas.infrastructure.dialects.SqliteDialect;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws SQLException, IOException {
      try (PersonStore store = new SqlPersonStore("jdbc:sqlite:db/sqlite/miapp.db", new SqliteDialect())) {
        store.store(List.of(
              new Person(1, "Ana", Instant.parse("2000-05-15T00:00:00Z")),
            new Person(2, "Carlos", Instant.parse("1999-10-20T00:00:00Z"))
        ));
        store.loadAll().forEach(System.out::println);
     }
    }
}
