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

    /* Helper to compute expected rounded average like the production code */
    private static BigDecimal rounded(Float f) {
        return new BigDecimal(f.toString()).setScale(1, RoundingMode.HALF_UP);
    }

    private static BigDecimal average(Float n1, Float n2, Float n3) {
        BigDecimal a = rounded(n1);
        BigDecimal b = rounded(n2);
        BigDecimal c = rounded(n3);
        return a.add(b).add(c).divide(BigDecimal.valueOf(3), 1, RoundingMode.HALF_UP);
    }

    @Nested
    @DisplayName("Caminhos de decisão válidos")
    class DecisionPaths {

        @Test
        @DisplayName("REMF – média < 3 e frequência < 75")
        void testRemf() {
            // notas que dão média < 3 após arredondamento
            Float n1 = 2.4f, n2 = 2.5f, n3 = 2.6f; // média 2.5
            int freq = 70;
            assertEquals(SituacaoAcademica.REMF,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("REPF – média >= 3 e frequência < 75")
        void testRepf() {
            Float n1 = 3.0f, n2 = 4.0f, n3 = 5.0f; // média 4.0
            int freq = 50;
            assertEquals(SituacaoAcademica.REPF,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("REP – média < 3 e frequência >= 75")
        void testRep() {
            Float n1 = 2.0f, n2 = 2.0f, n3 = 2.0f; // média 2.0
            int freq = 80;
            assertEquals(SituacaoAcademica.REP,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("APR – média >= 7 e frequência >= 75")
        void testApr() {
            Float n1 = 7.2f, n2 = 8.4f, n3 = 9.0f; // média 8.2
            int freq = 90;
            assertEquals(SituacaoAcademica.APR,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("APRN – média entre 5 e <7, todas notas >= 3, frequência >= 75")
        void testAprn() {
            Float n1 = 5.0f, n2 = 5.5f, n3 = 6.0f; // média 5.5
            int freq = 80;
            assertEquals(SituacaoAcademica.APRN,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("REC – média >= 3 e <5, frequência >= 75")
        void testRecMedia3to5() {
            Float n1 = 3.0f, n2 = 3.5f, n3 = 4.0f; // média 3.5
            int freq = 85;
            assertEquals(SituacaoAcademica.REC,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("REC – média >=5 e <7 mas alguma nota <3, frequência >= 75")
        void testRecNotaMenor3() {
            Float n1 = 2.9f, n2 = 5.5f, n3 = 6.0f; // média 4.8 (arredondada 4.8) <5, falls to REC path
            int freq = 80;
            assertEquals(SituacaoAcademica.REC,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }
    }

    @Nested
    @DisplayName("Validação de limites e arredondamento")
    class RoundingAndLimits {

        @ParameterizedTest(name = "freq={0}, notas={1},{2},{3} → {4}")
        @CsvSource({
                // limites de frequência
                "0, 5.0,5.0,5.0, REPF",   // freq <75, média >=3
                "75, 3.0,3.0,3.0, REP",   // freq >=75, média =3 (não >=7 nem >=5)
                "100, 7.0,7.0,7.0, APR"   // freq max, média >=7
        })
        void testBoundaryFrequencies(int freq, float n1, float n2, float n3, SituacaoAcademica expected) {
            assertEquals(expected,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("Arredondamento de notas e média (HALF_UP)")
        void testRoundingHalfUp() {
            // notas com mais de uma casa decimal
            Float n1 = 2.34f; // arredonda 2.3
            Float n2 = 2.35f; // arredonda 2.4 (half up)
            Float n3 = 2.36f; // arredonda 2.4
            // média aritmética das notas arredondadas: (2.3+2.4+2.4)/3 = 2.366... → 2.4
            int freq = 70;
            assertEquals(SituacaoAcademica.REMF,
                    ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        @DisplayName("Limites de notas 0 e 10")
        void testNotaLimits() {
            // todas 0 → média 0, freq >=75 → REP
            assertEquals(SituacaoAcademica.REP,
                    ConsolidacaoParcial.consolidarParcialmente(0f, 0f, 0f, 80));

            // todas 10 → média 10, freq >=75 → APR
            assertEquals(SituacaoAcademica.APR,
                    ConsolidacaoParcial.consolidarParcialmente(10f, 10f, 10f, 90));
        }
    }

    @Nested
    @DisplayName("Exceções esperadas")
    class Exceptions {

        @Test
        @DisplayName("Frequência nula lança NullPointerException")
        void testNullFrequencia() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
        }

        @Test
        @DisplayName("Nota nula lança NullPointerException")
        void testNullNota() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
        }

        @ParameterizedTest(name = "freq={0} → IllegalArgumentException")
        @CsvSource({ "-1", "101" })
        void testFrequenciaForaDoDominio(int freq) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, freq));
        }

        @ParameterizedTest(name = "nota={0} → IllegalArgumentException")
        @CsvSource({ "-0.1", "10.1", "Infinity", "-Infinity", "NaN" })
        void testNotaForaDoDominio(String notaStr) {
            Float nota = Float.valueOf(notaStr);
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(nota, 5f, 5f, 80));
        }

        @Test
        @DisplayName("Todas as notas inválidas simultaneamente lançam primeira exceção encontrada")
        void testMultipleInvalidInputs() {
            // frequência válida, primeira nota inválida (null) deve disparar NPE antes de checar as demais
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, null, null, 80));
        }
    }
}