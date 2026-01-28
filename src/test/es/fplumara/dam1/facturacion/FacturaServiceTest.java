package es.fplumara.dam1.facturacion;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
@ExtendWith(MockitoExtension.class)
public class FacturaServiceTest{

    @Mock
    private Calculadora calculadora;


    private FacturaService facturaService;

    @BeforeEach
    public  void setUp(){
        facturaService = new FacturaService(calculadora);
    }

    @Test
    public void testTotalConIVA(){
        Mockito.when(calculadora.sumar(100,21)).thenReturn(121);
        int resultadoEsperado = facturaService.totalConIva(100);
        assertEquals(121,resultadoEsperado);
    }
    @Test
    public void totalConIva() {

    }
}