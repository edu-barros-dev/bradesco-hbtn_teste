import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TesteEmail {

    @Test
    public void testar_email_com_arroba() {

        String parametro = "email_teste@dominio.com.br";
        boolean resultado = Pessoa.emailValid(parametro);
        Assertions.assertTrue(resultado);
    }

    @Test
    public void testar_email_sem_arroba () {

        String parametro = "email_testedominio.com.br";
        boolean resultado = Pessoa.emailValid(parametro);
        Assertions.assertFalse(resultado);
    }

    @Test
    public void testar_email_mais_50_caracteres () {

        String parametro = "email_teste_muito_longo_nao_deve_ser_valido@dominio.com.br";
        boolean resultado = Pessoa.emailValid(parametro);
        Assertions.assertEquals(false, resultado);
    }

}
