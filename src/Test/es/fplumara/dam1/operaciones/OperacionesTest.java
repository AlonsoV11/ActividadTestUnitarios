package es.fplumara.dam1.operaciones;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class OperacionesTest {


    public static Stream<Arguments> datosMedia() {
    }

    @ParameterizedTest
        @CsvSource({
                "0.0,INSUFICIENTE",
                "4.99,INSUFICIENTE",
                "5.0, APROBADO",
                "6.99, APROBADO",
                "7.0, NOTABLE",
                "8.99, NOTABLE",
                "9.0, SOBRESALIENTE",
                "10.0, SOBRESALIENTE"
        })
        @DisplayName("Comprueba las notas")
        public void clasificacionNotasValidas ( double nota, String resultadoEsperado){
            String resultado = Operaciones.calificacion(nota);
            assertEquals(resultadoEsperado, resultado);
        }

        @Test

        @DisplayName("Comprueba si las notas son inválidas")
        public void notasInvalidas () {
            assertThrows(IllegalArgumentException.class, () -> Operaciones.calificacion(-0.01));
            assertThrows(IllegalArgumentException.class, () -> Operaciones.calificacion(10.01));
        }

        @ParameterizedTest
        @MethodSource("datosMedia")
        @DisplayName("Media")
        void TestMedia ( double notas, double esperado){
            double resultado = Operaciones.media(notas);
            assertEquals(esperado, resultado, 0.0001);

        }
        @Test
        @DisplayName("Comprobar assertAll")
        void testMediaMultiple () {
            assertAll(
                    () -> assertEquals(6.0, Operaciones.media(5, 7), 0.0001),
                    () -> assertEquals(10.0, Operaciones.media(10), 0.0001),
                    () -> assertEquals(0.0, Operaciones.media(0, 0, 0), 0.0001)
            );
        }

        @Test
        @DisplayName("Sin nota")
        void testMediaSinNota () {
            assertThrows(IllegalArgumentException.class, () -> Operaciones.media());
        }
        @Test
        @DisplayName("Se pasa null ")
        void testSePasaNull () {
            assertThrows(IllegalArgumentException.class, () -> Operaciones.media((double[]) null));
        }
    }
