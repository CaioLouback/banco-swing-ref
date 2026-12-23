import com.caiolouback.banco.modelo.Senha;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SenhaTest {

    @Test
    void confereSenhaCerta() {
        Senha senha = Senha.criar("abc123".toCharArray());
        assertTrue(senha.confere("abc123".toCharArray()));
    }

    @Test
    void recusaSenhaErrada() {
        Senha senha = Senha.criar("abc123".toCharArray());
        assertFalse(senha.confere("abc124".toCharArray()));
    }
}
