import com.caiolouback.banco.modelo.Cliente;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Senha;
import com.caiolouback.banco.modelo.Usuario;
import com.caiolouback.banco.modelo.excecao.CredenciaisInvalidasException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoLogin;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;
import com.caiolouback.banco.modelo.Conta;

public class ServicoLoginTest {

    private ServicoLogin criarServicoComAna() {
        Cpf cpf = new Cpf("529.982.247-25");
        Senha senha = Senha.criar("abc123".toCharArray());
        Cliente ana = new Cliente("Ana", cpf, senha, new Conta("1"));

        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        repositorio.salvar(ana);

        return new ServicoLogin(repositorio);
    }

    @Test
    void entraComDadosCertos() {
        ServicoLogin servico = criarServicoComAna();

        Usuario usuario = servico.autenticar(new Cpf("529.982.247-25"), "abc123".toCharArray());

        assertEquals("Ana", usuario.getNome());
    }

    @Test
    void recusaSenhaErrada() {
        ServicoLogin servico = criarServicoComAna();

        try {
            servico.autenticar(new Cpf("529.982.247-25"), "errada".toCharArray());
            fail("Deveria recusar a senha errada");
        } catch (CredenciaisInvalidasException e) {
            // deu o erro esperado
        }
    }

    @Test
    void recusaCpfInexistente() {
        ServicoLogin servico = criarServicoComAna();

        try {
            servico.autenticar(new Cpf("111.444.777-35"), "abc123".toCharArray());
            fail("Deveria recusar o CPF inexistente");
        } catch (CredenciaisInvalidasException e) {
            // deu o erro esperado
        }
    }
}
