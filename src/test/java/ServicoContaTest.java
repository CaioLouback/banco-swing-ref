import com.caiolouback.banco.DadosIniciais;
import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.excecao.ClienteNaoEncontradoException;
import com.caiolouback.banco.modelo.excecao.CredenciaisInvalidasException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoConta;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

public class ServicoContaTest {

    private final Cpf cpfDoCaio = new Cpf("123.456.789-09");
    private final Cpf cpfDaGerente = new Cpf("529.982.247-25");

    private ServicoConta criarServico() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        DadosIniciais.carregar(repositorio);
        return new ServicoConta(repositorio);
    }

    @Test
    void depositarESacarVoltaAoSaldoInicial() {
        ServicoConta servico = criarServico();

        servico.depositar(cpfDoCaio, new BigDecimal("100.50"));
        assertEquals(new BigDecimal("200.50"), servico.consultarSaldo(cpfDoCaio));

        servico.sacar(cpfDoCaio, "321".toCharArray(), new BigDecimal("100.50"));
        assertEquals(new BigDecimal("100.00"), servico.consultarSaldo(cpfDoCaio));
    }

    @Test
    void recusaSaqueComSenhaErrada() {
        ServicoConta servico = criarServico();

        try {
            servico.sacar(cpfDoCaio, "errada".toCharArray(), new BigDecimal("10.00"));
            fail("Deveria recusar a senha errada");
        } catch (CredenciaisInvalidasException e) {
            assertEquals(new BigDecimal("100.00"), servico.consultarSaldo(cpfDoCaio));
        }
    }

    @Test
    void recusaDepositoParaGerente() {
        ServicoConta servico = criarServico();

        try {
            servico.depositar(cpfDaGerente, new BigDecimal("10.00"));
            fail("Gerente não tem conta");
        } catch (ClienteNaoEncontradoException e) {
            // deu o erro esperado
        }
    }
}