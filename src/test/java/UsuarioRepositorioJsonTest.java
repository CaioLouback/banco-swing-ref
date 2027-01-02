import com.caiolouback.banco.DadosIniciais;
import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Gerente;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioJson;
import com.caiolouback.banco.servico.ServicoConta;
import com.caiolouback.banco.servico.ServicoLogin;
import java.math.BigDecimal;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class UsuarioRepositorioJsonTest {

    @TempDir
    Path pasta;

    private final Cpf cpfDoCaio = new Cpf("123.456.789-09");
    private final Cpf cpfDaGerente = new Cpf("529.982.247-25");

    @Test
    void arquivoInexistenteComecaVazio() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioJson(pasta.resolve("usuarios.json"));

        assertEquals(0, repositorio.listar().size());
    }

    @Test
    void saldoEExtratoContinuamDepoisDeReabrir() {
        Path arquivo = pasta.resolve("usuarios.json");
        UsuarioRepositorio antes = new UsuarioRepositorioJson(arquivo);
        DadosIniciais.carregar(antes);
        new ServicoConta(antes).depositar(cpfDoCaio, new BigDecimal("50.50"));

        UsuarioRepositorio depois = new UsuarioRepositorioJson(arquivo);
        ServicoConta servico = new ServicoConta(depois);

        assertEquals(new BigDecimal("150.50"), servico.consultarSaldo(cpfDoCaio));
        assertEquals(2, servico.consultarExtrato(cpfDoCaio).size());
    }

    @Test
    void cadaUsuarioVoltaComOSeuTipo() {
        Path arquivo = pasta.resolve("usuarios.json");
        DadosIniciais.carregar(new UsuarioRepositorioJson(arquivo));

        ServicoLogin login = new ServicoLogin(new UsuarioRepositorioJson(arquivo));
        Usuario caio = login.autenticar(cpfDoCaio, "321".toCharArray());
        Usuario eduarda = login.autenticar(cpfDaGerente, "123".toCharArray());

        assertTrue(caio instanceof Cliente);
        assertTrue(eduarda instanceof Gerente);
    }
}