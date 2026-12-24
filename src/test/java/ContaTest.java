import com.caiolouback.banco.modelo.Conta;
import com.caiolouback.banco.modelo.excecao.OperacaoInvalidaException;
import com.caiolouback.banco.modelo.excecao.SaldoInsuficienteException;
import com.caiolouback.banco.modelo.excecao.ValorInvalidoException;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

public class ContaTest {

    @Test
    void contaNovaComecaComCemReais() {
        Conta conta = new Conta("1");

        assertEquals(new BigDecimal("100.00"), conta.getSaldo());
        assertEquals(1, conta.getTransacoes().size());
    }

    @Test
    void depositarSomaERegistra() {
        Conta conta = new Conta("1");

        conta.depositar(new BigDecimal("50.00"));

        assertEquals(new BigDecimal("150.00"), conta.getSaldo());
        assertEquals(2, conta.getTransacoes().size());
    }

    @Test
    void recusaDepositoDeZero() {
        Conta conta = new Conta("1");

        try {
            conta.depositar(new BigDecimal("0.00"));
            fail("Deveria recusar o valor zero");
        } catch (ValorInvalidoException e) {
            assertEquals(new BigDecimal("100.00"), conta.getSaldo());
        }
    }

    @Test
    void sacarOSaldoInteiroDeixaZero() {
        Conta conta = new Conta("1");

        conta.sacar(new BigDecimal("100.00"));

        assertEquals(new BigDecimal("0.00"), conta.getSaldo());
    }

    @Test
    void recusaSaqueMaiorQueOSaldo() {
        Conta conta = new Conta("1");

        try {
            conta.sacar(new BigDecimal("100.01"));
            fail("Deveria recusar o saque");
        } catch (SaldoInsuficienteException e) {
            assertEquals(new BigDecimal("100.00"), conta.getSaldo());
        }
    }

    @Test
    void transferirTiraDeUmaEPoeNaOutra() {
        Conta origem = new Conta("1");
        Conta destino = new Conta("2");

        origem.transferirPara(destino, new BigDecimal("30.00"));

        assertEquals(new BigDecimal("70.00"), origem.getSaldo());
        assertEquals(new BigDecimal("130.00"), destino.getSaldo());
    }

    @Test
    void recusaTransferirParaSiMesmo() {
        Conta conta = new Conta("1");

        try {
            conta.transferirPara(conta, new BigDecimal("30.00"));
            fail("Deveria recusar a transferência");
        } catch (OperacaoInvalidaException e) {
            assertEquals(new BigDecimal("100.00"), conta.getSaldo());
        }
    }
}
