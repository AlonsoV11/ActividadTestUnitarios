package es.fplumara.dam1.coche;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class CocheServiceTest {


    @Mock
    private CocheRepository cocheRepository;


    private CocheService cocheService;

    @BeforeEach
    public void setUp() {
        cocheService = new CocheService(cocheRepository);
    }


    @ParameterizedTest
    @ValueSource(strings = {"1111ABC", "9090ABC"})

    public void validaMatrticulaValida(String matricula) {

        assertTrue(cocheService.validaMatricula(matricula));

    }

    @ParameterizedTest
    @CsvSource({

            "123ABC",
            "12345ABC",
            "1234AB",
            "1234A1C",
            "1234-ABC",
            "1234 ABC",
            "1234abc"
    })


    @ValueSource(strings = {"111 1ABC", "90-90ABC"})
    @DisplayName("Validando matricula")
    public void validaMatriculaInvalida(String matricula) {
        assertFalse(cocheService.validaMatricula(matricula));
    }

    // Bloque B
    // 1
    @Test
    public void guardaMatriculaSiEsValida() {
        Coche coche = new Coche();
        coche.setMatricula("1234ABC");

        assertDoesNotThrow(() -> cocheService.comprarCoche(coche));

        verify(cocheRepository, times(1)).save(coche);
    }

    @Test
    public void comprarCocheLanzaExcepcionSiLaMatriculaEsInvalida() {
        Coche coche = new Coche("1234-ABC");

        assertThrows(IllegalArgumentException.class,
                () -> cocheService.comprarCoche(coche));

        verifyNoInteractions(cocheRepository);
    }

    @Test
    public void comprobarMatriculaValida() {
        Coche cocheFake = new Coche("9999ABC");
        when(cocheRepository.findByMatricula("9999ABC")).thenReturn(cocheFake);

        Coche cocheResultado = cocheService.buscarCoche("9999ABC");

        assertEquals(cocheFake, cocheResultado);
        verify(cocheRepository, times(1)).findByMatricula("9999ABC");
    }

    @Test
    public void buscarCocheLanzaExcepcionSiLaMatriculaEsInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> cocheService.buscarCoche("12AA"));

        verifyNoInteractions(cocheRepository);
    }
}