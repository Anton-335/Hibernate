import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {


    List<Person> findByCityOfLiving(String city);


    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    List<Person> findByNameAndSurname(String name, String surname);
}
