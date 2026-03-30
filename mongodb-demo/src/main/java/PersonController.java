import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    @Autowired
    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }


    @GetMapping("/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam int age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }


    @GetMapping("/by-name-surname")
    public List<Person> getPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }


    @DeleteMapping
    public void deletePerson(@RequestBody PersonId id) {
        personRepository.deleteById(id);
    }
}