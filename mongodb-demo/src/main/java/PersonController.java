import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;


    @Autowired
    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Обработчик GET запроса: /persons/by-city?city=Moscow
     */
    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {

        return personRepository.getPersonsByCity(city);
    }
}