import org.example.Loja;
import org.example.LojaBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

public class LojaBuilderTest {

    @Test
    void deveRetornarExcecaoParaLojaSemCnpj() {
        try {
            LojaBuilder lojaBuilder = new LojaBuilder();
            Loja loja = lojaBuilder
                    .setNome("LojaTeste")
                    .builder();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("CNPJ inavlido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaLojaSemNome() {
        try {
            LojaBuilder lojaBuilder = new LojaBuilder();
            Loja loja = lojaBuilder
                    .setCnpj("xx.xxx.xxx/xxxx-xx")
                    .builder();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome invalido", e.getMessage());
        }
    }

    @Test
    void deveRetornarLojaValida() {
        LojaBuilder lojaBuilder = new LojaBuilder();
        Loja loja = lojaBuilder
                .setCnpj("xx.xxx.xxx/xxxx-xx")
                .setNome("LojaTeste")
                .setEmail("contato@loja.com")
                .builder();

        assertNotNull(loja);
        assertEquals("xx.xxx.xxx/xxxx-xx", loja.getCnpj());
        assertEquals("LojaTeste", loja.getNome());
    }

}
