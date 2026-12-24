import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.CampoVazioException;
import com.caiolouback.banco.modelo.excecao.CpfJaCadastradoException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoLogin;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

public class ServicoCadastroTest {

    @Test
    void clienteCadastradoConsegueEntrar() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        ServicoLogin login = new ServicoLogin(repositorio);
        Cpf cpf = new Cpf("529.982.247-25");

        cadastro.cadastrarCliente("João D'Ávila", cpf, "abc123".toCharArray());
        Usuario usuario = login.autenticar(cpf, "abc123".toCharArray());

        assertEquals("João D'Ávila", usuario.getNome());
    }

    @Test
    void recusaCpfRepetido() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        Cpf cpf = new Cpf("529.982.247-25");
        cadastro.cadastrarCliente("Ana", cpf, "abc123".toCharArray());

        try {
            cadastro.cadastrarCliente("Outra Ana", cpf, "outra".toCharArray());
            fail("Deveria recusar o CPF repetido");
        } catch (CpfJaCadastradoException e) {
            assertEquals(1, repositorio.listar().size());
        }
    }

    @Test
    void recusaNomeVazio() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);

        try {
            cadastro.cadastrarCliente("   ", new Cpf("529.982.247-25"), "abc123".toCharArray());
            fail("Deveria recusar o nome vazio");
        } catch (CampoVazioException e) {
            assertEquals(0, repositorio.listar().size());
        }
    }
}
