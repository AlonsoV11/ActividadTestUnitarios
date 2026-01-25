package es.fplumara.dam1.facturacion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.classfile.attribute.SourceFileAttribute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FacturaServiceTest {

    private  FacturaService facturaService;


    @Mock
    private Calculadora calculadora;

    @BeforeEach
    public void setUp(){
      facturaService = new FacturaService(calculadora);
    }


    @Test
    public void testTotalconIVA(){
       when(calculadora.sumar(anyInt(), anyInt())).thenReturn(121);

       int resultadoEsperado = facturaService.totalConIva(80);

       assertEquals(121,resultadoEsperado);

    }
}
