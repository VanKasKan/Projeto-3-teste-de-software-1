package br.com.academico.test;

import br.com.academico.ConsolidacaoParcial;
import br.com.academico.SituacaoAcademica;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ConsolidacaoParcialTest {

    // ---------- casos válidos ----------
    @Nested
    @DisplayName("Casos válidos")
    class ValidCases {

        @Test
        @DisplayName("Frequência < 75% e média < 3 → REMF")
        void testRemf() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(2.4f, 2.6f, 2.9f, 70);
            assertEquals(SituacaoAcademica.REMF, result);
        }

        @Test
        @DisplayName("Frequência < 75% e média >= 3 → REPF")
        void testRepf() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(3.0f, 4.0f, 5.0f, 60);
            assertEquals(SituacaoAcademica.REPF, result);
        }

        @Test
        @DisplayName("Frequência >= 75% e média < 3 → REP")
        void testRep() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(1.0f, 2.0f, 2.5f, 80);
            assertEquals(SituacaoAcademica.REP, result);
        }

        @Test
        @DisplayName("Frequência >= 75% e média >= 7 → APR")
        void testApr() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(7.2f, 8.5f, 9.0f, 90);
            assertEquals(SituacaoAcademica.APR, result);
        }

        @Test
        @DisplayName("Frequência >= 75%, média entre 5 e <7, todas notas >=3 → APRN")
        void testAprn() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(5.0f, 6.0f, 6.5f, 85);
            assertEquals(SituacaoAcademica.APRN, result);
        }

        @Test
        @DisplayName("Frequência >= 75% e demais casos (média >=3) → REC")
        void testRec() {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(4.0f, 4.5f, 5.0f, 80);
            assertEquals(SituacaoAcademica.REC, result);
        }

        @ParameterizedTest(name = "Frequência {3}, notas [{0},{1},{2}] → {4}")
        @CsvSource({
                // APR
                "7.0,8.0,9.0,75,APR",
                // APRN
                "5.0,5.5,6.0,75,APRN",
                // REC
                "4.0,4.5,5.0,75,REC",
                // REPF
                "3.0,4.0,5.0,74,REPF",
                // REMF
                "2.0,2.5,2.9,74,REMF",
                // REP
                "2.0,2.5,2.9,75,REP",
                // APR (boundary 7)
                "7.0,7.0,7.0,80,APR"
        })
        void testDecisionMatrix(float n1, float n2, float n3, int freq, SituacaoAcademica expected) {
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq);
            assertEquals(expected, result);
        }
    }

    // ---------- casos de exceção ----------
    @Nested
    @DisplayName("Validação de argumentos")
    class InvalidArguments {

        @Test
        @DisplayName("Nota nula lança NullPointerException")
        void nullNota() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, 5.0f, 5.0f, 80));
        }

        @Test
        @DisplayName("Frequência nula lança NullPointerException")
        void nullFrequencia() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5.0f, 5.0f, 5.0f, null));
        }

        @ParameterizedTest(name = "Nota inválida {0}")
        @CsvSource({
                "-0.1", "-5", "10.1", "20"
        })
        void notaForaDoDomínio(float invalidNote) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(invalidNote, 5.0f, 5.0f, 80));
        }

        @Test
        @DisplayName("Nota não finita (NaN) lança IllegalArgumentException")
        void notaNaN() {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(Float.NaN, 5.0f, 5.0f, 80));
        }

        @Test
        @DisplayName("Nota infinita lança IllegalArgumentException")
        void notaInfinita() {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(Float.POSITIVE_INFINITY, 5.0f, 5.0f, 80));
        }

        @ParameterizedTest(name = "Frequência inválida {0}")
        @CsvSource({
                "-1", "-10", "101", "150"
        })
        void frequenciaForaDoDomínio(int invalidFreq) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5.0f, 5.0f, 5.0f, invalidFreq));
        }
    }
}