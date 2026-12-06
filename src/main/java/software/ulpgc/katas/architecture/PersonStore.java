package software.ulpgc.katas.architecture;

import java.util.List;

public interface PersonStore {
    List<Person> loadAll();
    Person load(int id);
    void store (Person person);
    void store (List<Person> people);
}
