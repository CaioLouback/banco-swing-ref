import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.excecao.CredenciaisInvalidasException;
import com.caiolouback.banco.modelo.excecao.OperacaoInvalidaException;
import com.caiolouback.banco.modelo.excecao.SaldoInsuficienteException;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoConta;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

public class TransferenciaTest {

    private final Cpf ana = new Cpf("123.456.789-09");
    private final Cpf bia = new Cpf("987.654.321-00");

    private ServicoConta criarServicoComAnaEBia() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        cadastro.cadastrarCliente("Ana", ana, "321".toCharArray());
        cadastro.cadastrarCliente("Bia", bia, "321".toCharArray());
        return new ServicoConta(repositorio);
    }

    private void conferirSaldos(ServicoConta servico, String saldoDaAna, String saldoDaBia) {
        assertEquals(new BigDecimal(saldoDaAna), servico.consultarSaldo(ana));
        assertEquals(new BigDecimal(saldoDaBia), servico.consultarSaldo(bia));
    }

    @Test
    void transfereDaAnaParaABia() {
        ServicoConta servico = criarServicoComAnaEBia();

        servico.transferir(ana, "321".toCharArray(), bia, new BigDecimal("30.00"));

        conferirSaldos(servico, "70.00", "130.00");
    }

    @Test
    void recusaSenhaErrada() {
        ServicoConta servico = criarServicoComAnaEBia();

        try {
            servico.transferir(ana, "errada".toCharArray(), bia, new BigDecimal("30.00"));
            fail("Deveria recusar a senha errada");
        } catch (CredenciaisInvalidasException e) {
            conferirSaldos(servico, "100.00", "100.00");
        }
    }

    @Test
    void recusaValorMaiorQueOSaldo() {
        ServicoConta servico = criarServicoComAnaEBia();

        try {
            servico.transferir(ana, "321".toCharArray(), bia, new BigDecimal("100.01"));
            fail("Deveria recusar por falta de saldo");
        } catch (SaldoInsuficienteException e) {
            conferirSaldos(servico, "100.00", "100.00");
        }
    }

    @Test
    void recusaTransferirParaSiMesma() {
        ServicoConta servico = criarServicoComAnaEBia();

        try {
            servico.transferir(ana, "321".toCharArray(), ana, new BigDecimal("30.00"));
            fail("Deveria recusar a própria conta");
        } catch (OperacaoInvalidaException e) {
            conferirSaldos(servico, "100.00", "100.00");
        }
    }
}
