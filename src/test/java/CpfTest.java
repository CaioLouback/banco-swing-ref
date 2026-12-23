import com.caiolouback.banco.modelo.Cpf;
import com.caiolouback.banco.modelo.excecao.CpfInvalidoException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;


public class CpfTest {
   
    @Test
    void aceitaCpfValido(){
        Cpf cpf = new Cpf("529.982.247-25");
        assertEquals("52998224725", cpf.numero());
    }
    
    @Test
    void recusaDigitoErrado(){
        try{
            new Cpf("529.982.247-26");
            fail("Deveria recusar");
        }catch(CpfInvalidoException e){
            //deu o erro esperado
        }
    }
    
    @Test
    void recusaCpfTamanhoErrado(){
        try {
            new Cpf("569.856.235");
            fail("Deveria recusar");
        }catch(CpfInvalidoException e){
            //deu o erro esperado
        }
    }
    

    
}
