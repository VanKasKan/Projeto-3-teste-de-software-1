package br.com.academico;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ConsolidacaoParcialTest {

    // Helper to compute expected rounded average like the implementation
    private static BigDecimal rounded(Float v) {
        return new BigDecimal(v.toString()).setScale(1, RoundingMode.HALF_UP);
    }

    @Nested
    @DisplayName("Validação de argumentos")
    class ArgumentValidation {

        @Test
        void deveLancarNPE_seFrequenciaNula() {
            NullPointerException ex = assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
            assertEquals("frequencia", ex.getMessage());
        }

        @Test
        void deveLancarNPE_seNotaNula() {
            NullPointerException ex = assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
            assertEquals("nota", ex.getMessage());
        }

        @ParameterizedTest(name = "frequencia={0} → IllegalArgumentException")
        @CsvSource({"-1", "101"})
        void deveLancarIAE_frequenciaForaDoIntervalo(int freq) {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, freq));
            assertEquals("Frequência deve estar entre 0 e 100", ex.getMessage());
        }

        @ParameterizedTest(name = "nota={0} → IllegalArgumentException")
        @CsvSource({
                "-0.1", "10.1", "NaN", "Infinity", "-Infinity"
        })
        void deveLancarIAE_notaForaDoIntervaloOuNaoFinita(Float nota) {
            IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(nota, 5f, 5f, 80));
            assertEquals("Nota deve ser finita e estar entre 0 e 10", ex.getMessage());
        }
    }

    @Nested
    @DisplayName("Cálculo da média e arredondamento")
    class MediaArredondamento {

        @Test
        void mediaDeveSerArredondadaComHalfUp() {
            // notas 6.24, 6.24, 6.24 → cada nota arredonda para 6.2, média 6.2
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(6.24f, 6.24f, 6.24f, 80);
            // média 6.2 está entre 5 e 7, menor nota 6.2 >=3, portanto APRN
            assertEquals(SituacaoAcademica.APRN, situacao);
        }

        @Test
        void mediaComHalfUpQuandoSomaExata() {
            // 7.05, 7.05, 7.05 → cada nota 7.1, média 7.1 → APR
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(7.05f, 7.05f, 7.05f, 80);
            assertEquals(SituacaoAcademica.APR, situacao);
        }
    }

    @Nested
    @DisplayName("Regras de negócio")
    class RegrasDeNegocio {

        @Test
        void remf_quandoFrequenciaBaixaEMediaMenorQueTres() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(2.4f, 2.4f, 2.4f, 70);
            assertEquals(SituacaoAcademica.REMF, s);
        }

        @Test
        void repf_quandoFrequenciaBaixaEMediaEntreTresESete() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(4f, 4f, 4f, 70);
            assertEquals(SituacaoAcademica.REPF, s);
        }

        @Test
        void rep_quandoFrequenciaAltaEMediaMenorQueTres() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(2.9f, 2.9f, 2.9f, 80);
            assertEquals(SituacaoAcademica.REP, s);
        }

        @Test
        void apr_quandoMediaSeteOuMaisEFrequentAlta() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(8f, 7f, 7f, 80);
            assertEquals(SituacaoAcademica.APR, s);
        }

        @Test
        void aprn_quandoMediaEntre5E7EMenorNotaMinima3() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, 80);
            assertEquals(SituacaoAcademica.APRN, s);
        }

        @Test
        void rec_quandoMediaEntre5E7MasAlgumaNotaMenorQue3() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 2.9f, 80);
            assertEquals(SituacaoAcademica.REC, s);
        }

        @Test
        void rec_quandoMediaEntre3E5ComFrequenciaAlta() {
            SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(4f, 4f, 3f, 80);
            assertEquals(SituacaoAcademica.REC, s);
        }
    }
}