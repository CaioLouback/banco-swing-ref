import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.Transacao;
import com.caiolouback.banco.repositorio.UsuarioRepositorio;
import com.caiolouback.banco.repositorio.UsuarioRepositorioMemoria;
import com.caiolouback.banco.servico.ServicoCadastro;
import com.caiolouback.banco.servico.ServicoConta;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ExtratoTest {

    @Test
    void somarOExtratoDaOSaldo() {
        UsuarioRepositorio repositorio = new UsuarioRepositorioMemoria();
        ServicoCadastro cadastro = new ServicoCadastro(repositorio);
        ServicoConta servico = new ServicoConta(repositorio);
        Cpf ana = new Cpf("123.456.789-09");
        Cpf bia = new Cpf("987.654.321-00");
        cadastro.cadastrarCliente("Ana", ana, "321".toCharArray());
        cadastro.cadastrarCliente("Bia", bia, "321".toCharArray());

        servico.depositar(ana, new BigDecimal("50.00"));
        servico.sacar(ana, "321".toCharArray(), new BigDecimal("20.00"));
        servico.transferir(ana, "321".toCharArray(), bia, new BigDecimal("30.00"));

        List<Transacao> extrato = servico.consultarExtrato(ana);
        BigDecimal soma = BigDecimal.ZERO;

        for (Transacao transacao : extrato) {
            if (transacao.tipo().isEntrada()) {
                soma = soma.add(transacao.valor());
            } else {
                soma = soma.subtract(transacao.valor());
            }
        }

        assertEquals(4, extrato.size());
        assertEquals(servico.consultarSaldo(ana), soma);
    }
}