import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Pruebas del Problema 3 basadas en el documento teorico del grupo.
 * Se conserva la salida " " (un espacio) de la implementacion original.
 */
public class Problema3Test {

    private final Problema3 recomendador = new Problema3();

    @ParameterizedTest(name = "Each-Use caso {0}")
    @CsvFileSource(resources = "/each_use.csv", numLinesToSkip = 1)
    void pruebaEachUse(int caso, double humedad, double temperatura,
                       boolean lluvia, int hora, String esperado) {
        comprobar(humedad, temperatura, lluvia, hora, esperado);
    }

    @ParameterizedTest(name = "Pairwise caso {0}")
    @CsvFileSource(resources = "/pairwise.csv", numLinesToSkip = 1)
    void pruebaPairwise(int caso, double humedad, double temperatura,
                       boolean lluvia, int hora, String esperado) {
        comprobar(humedad, temperatura, lluvia, hora, esperado);
    }

    // Casos de decisiones, MC/DC y valores limite del documento.
    // Nota: la comprobacion humedad >= 20 en Riego Ligero no puede
    // aislarse completamente debido al if de Riego Intenso anterior.
    @ParameterizedTest(name = "Decision y limite {index}: {4}")
    @CsvSource({
        "5,   30, false, 12, Riego Critico",
        "5,   30, false, 16, Riego Critico",
        "5,   30, false, 17, Riego Intenso",
        "10,  30, false, 14, Posponer Riego",
        "15,  30, false,  8, Riego Intenso",
        "15,  25, false,  8, ESPACIO",
        "15,  30, true,   8, No Regar",
        "20,  30, false,  8, Riego Ligero",
        "40,  30, false,  8, Riego Ligero",
        "40.1,30, false,  8, ESPACIO",
        "30,  15, true,   8, No Regar",
        "30,  15, false,  8, ESPACIO",
        "30,  30, true,   8, No Regar",
        "50,  15, false,  8, ESPACIO",
        "80,   2, false,  8, Drenaje de Emergencia",
        "80,   5, false,  8, ESPACIO",
        "60,   2, false,  8, ESPACIO",
        "60.1, 2, false,  8, Drenaje de Emergencia",
        "50,  15, false, 14, Posponer Riego",
        "50,  15, false, 20, ESPACIO",
        "5,   15, false,  8, ESPACIO",
        "5,   15, true,   8, No Regar",
        "30,  30, false,  8, Riego Ligero",
        "15,  15, false,  8, ESPACIO",
        "50,  30, false,  8, ESPACIO",
        "50,  15, true,   8, ESPACIO",
        "50,   2, false,  8, ESPACIO",
        "80,  15, false,  8, ESPACIO"
    })
    void pruebaDecisionesYLimites(double humedad, double temperatura,
                                 boolean lluvia, int hora, String esperado) {
        comprobar(humedad, temperatura, lluvia, hora, esperado);
    }

    @Test
    @DisplayName("Si ninguna regla se cumple, devuelve un espacio, no vacio")
    void pruebaSalidaPorDefecto() {
        assertEquals(" ", recomendador.recomendarRiego(50, 15, false, 8));
    }

    private void comprobar(double humedad, double temperatura,
                          boolean lluvia, int hora, String esperado) {
        String resultadoEsperado = esperado.equals("ESPACIO") ? " " : esperado;
        assertEquals(resultadoEsperado,
                recomendador.recomendarRiego(humedad, temperatura, lluvia, hora));
    }
}
