import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PersonTest {

    private static Person person;

    @BeforeAll
    public static void setup() {
        person = new Person();
    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"PaulMcCartney2", "NeilArms2"})
    void check_user_valid(String username) {

        Assertions.assertTrue(person.checkUser(username));

    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"Paul#McCartney", "Neil@Arms"})
    void check_user_not_valid(String username) {

        Assertions.assertFalse(person.checkUser(username));

    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"123456789", "#$%1234"})
    void does_not_have_letters(String password) {

        Assertions.assertFalse(person.checkPassword(password));

    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"Abcabcdefgh@", "#hbtn@%tc"})
    void does_not_have_numbers(String password) {

        Assertions.assertFalse(person.checkPassword(password));

    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"Abc@123", "12$@hbt"})
    void does_not_have_eight_chars(String password) {

        Assertions.assertFalse(person.checkPassword(password));

    }

    @ParameterizedTest(name = "[{index}] {0}")
    @ValueSource(strings = {"abC123456$", "Hbtn@1234", "Betty@1#2", "Hbtn@123"})
    void check_password_valid(String password) {

        Assertions.assertTrue(person.checkPassword(password));

    }

}
