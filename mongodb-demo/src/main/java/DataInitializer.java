import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PersonRepository repository;

    public DataInitializer(PersonRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        repository.save(new Person("Ivan", "Ivanov", 25, "111-22-33", "MOSCOW"));
        repository.save(new Person("Petr", "Petrov", 30, "444-55-66", "MOSCOW"));
        repository.save(new Person("Anna", "Sidorova", 28, "777-88-99", "SPB"));
        repository.save(new Person("Olga", "Smirnova", 20, "123-45-67", "MOSCOW"));

        System.out.println("Тестовые данные загружены в БД.");
    }
}