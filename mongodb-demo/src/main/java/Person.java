
import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "PERSONS")
public class Person implements Serializable {

    @EmbeddedId
    private PersonId id;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;


    public Person() {}

    public Person(String name, String surname, int age, String phoneNumber, String cityOfLiving) {
        this.id = new PersonId(name, surname, age);
        this.phoneNumber = phoneNumber;
        this.cityOfLiving = cityOfLiving;
    }


    public PersonId getId() { return id; }
    public void setId(PersonId id) { this.id = id; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getCityOfLiving() { return cityOfLiving; }
    public void setCityOfLiving(String cityOfLiving) { this.cityOfLiving = cityOfLiving; }

    // Удобный метод для доступа к полям ключа
    public String getName() { return id != null ? id.getName() : null; }
    public String getSurname() { return id != null ? id.getSurname() : null; }
    public int getAge() { return id != null ? id.getAge() : 0; }
}