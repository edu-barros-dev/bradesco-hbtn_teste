import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    private Person person;

    @BeforeEach
    public void setup() {
        // Criando uma data de nascimento em 2000
        Calendar calendar = Calendar.getInstance();
        calendar.set(2000, Calendar.JANUARY, 1);
        Date birthDate = calendar.getTime();

        // Inicializando a pessoa com os atributos solicitados
        person = new Person(
                "Paul",
                "McCartney",
                birthDate,
                true,
                true,
                true
        );
    }

    @Test
    public void show_full_name() {
        assertEquals("Paul McCartney", person.fullName());
    }

    @Test
    public void test_calculateYearlySalary() {
        person.setSalary(1200f);
        assertEquals(14400f, person.calculateYearlySalary());
    }

    @Test
    public void person_is_MEI() {
        // Alterando os dados para que a pessoa seja válida como MEI

        // Criando nova pessoa com restrições falsas
        Calendar calendar = Calendar.getInstance();
        calendar.set(1995, Calendar.JANUARY, 1);
        Date birthDate = calendar.getTime();

        person = new Person(
                "Paul",
                "McCartney",
                birthDate,
                false,  // anotherCompanyOwner
                false,  // pensioner
                false
        );
        person.setSalary(1000f); // 12.000 anual

        assertTrue(person.isMEI());
    }

    @Test
    public void person_is_not_MEI() {
        // Mantendo restrições que impedem ser MEI
        assertFalse(person.isMEI());
    }
}

