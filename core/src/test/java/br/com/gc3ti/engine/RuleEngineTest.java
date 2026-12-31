package br.com.gc3ti.engine;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RuleEngineTest {

    @Test
    void deveExecutarPrimeiraRegraQueBate() {
        String resultado = RuleEngine.<Void, String>start()
                .when(v -> false, v -> "Regra 1")
                .when(v -> true, v -> "Regra 2")
                .when(v -> true, v -> "Regra 3")
                .or(v -> "Default")
                .execute(null);
        assertEquals("Regra 2", resultado);
    }

    @Test
    void deveExecutarDefaultQuandoNenhumaRegraBate() {
        String resultado = RuleEngine.<Integer, String>start()
                .when(v -> v == 1, v -> "Regra " + v)
                .when(v -> v == 2, v -> "Regra " + v)
                .or(v -> "Default: " + v)
                .execute(3);
        assertEquals("Default: 3", resultado);
    }

    @Test
    void deveLancarExcecaoQuandoNenhumaRegraBate() {
        br.com.gc3ti.engine.RuleEngine.IOr<String, String> engine = RuleEngine.<String, String>start()
                .when(Objects::isNull, v -> "Regra 1")
                .when(StringUtils::isBlank, v -> "Regra 2")
                .orThrow(() -> new IllegalArgumentException("Nenhuma regra válida"));
        try {
            engine.execute("Teste");
        } catch (IllegalArgumentException e) {
            assertEquals("Nenhuma regra válida", e.getMessage());
        }
    }

    @Test
    void deveExecutarPrimeiraRegraMesmoComOutrasTrue() {
        String resultado = RuleEngine.<Void, String>start()
                .when(v -> true, v -> "Primeira")
                .when(v -> true, v -> "Segunda")
                .or(v -> "Default")
                .execute(null);
        assertEquals("Primeira", resultado);
    }

    @Test
    void orWhenEncadeados() {
        String resultado = RuleEngine.<Integer, String>start()
                .when(v -> v == 1)
                .orWhen(v -> v == 2)
                .orWhen(v -> v == 3)
                .then(v -> "escrever valor: " + v)
                .or(v -> "Default")
                .execute(2);
        assertEquals("escrever valor: 2", resultado);
    }
}
