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

    @Test
@DisplayName("Validação de argumentos: deve lançar NPE se frequência nula")
void deveLancarNPE_seFrequenciaNula() {
    NullPointerException ex = assertThrows(NullPointerException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
    assertEquals("frequencia", ex.getMessage());
}

@Test
@DisplayName("Validação de argumentos: deve lançar NPE se nota nula")
void deveLancarNPE_seNotaNula() {
    NullPointerException ex = assertThrows(NullPointerException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
    assertEquals("nota", ex.getMessage());
}

@ParameterizedTest(name = "frequencia={0} → IllegalArgumentException")
@DisplayName("Validação de argumentos: deve lançar IAE se frequência fora do intervalo")
@CsvSource({"-1", "101"})
void deveLancarIAE_frequenciaForaDoIntervalo(int freq) {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, freq));
    assertEquals("Frequência deve estar entre 0 e 100", ex.getMessage());
}

@ParameterizedTest(name = "nota={0} → IllegalArgumentException")
@DisplayName("Validação de argumentos: deve lançar IAE se nota fora do intervalo ou não finita")
@CsvSource({
        "-0.1", "10.1", "NaN", "Infinity", "-Infinity"
})
void deveLancarIAE_notaForaDoIntervaloOuNaoFinita(Float nota) {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(nota, 5f, 5f, 80));
    assertEquals("Nota deve ser finita e estar entre 0 e 10", ex.getMessage());
}

@Test
@DisplayName("Cálculo da média e arredondamento: média deve ser arredondada com HALF_UP")
void mediaDeveSerArredondadaComHalfUp() {
    // notas 6.24, 6.24, 6.24 → cada nota arredonda para 6.2, média 6.2
    SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(6.24f, 6.24f, 6.24f, 80);
    // média 6.2 está entre 5 e 7, menor nota 6.2 >=3, portanto APRN
    assertEquals(SituacaoAcademica.APRN, situacao);
}

@Test
@DisplayName("Cálculo da média e arredondamento: média com HALF_UP quando soma exata")
void mediaComHalfUpQuandoSomaExata() {
    // 7.05, 7.05, 7.05 → cada nota 7.1, média 7.1 → APR
    SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(7.05f, 7.05f, 7.05f, 80);
    assertEquals(SituacaoAcademica.APR, situacao);
}

@Test
@DisplayName("Regras de negócio: REMF quando frequência baixa e média menor que três")
void remf_quandoFrequenciaBaixaEMediaMenorQueTres() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(2.4f, 2.4f, 2.4f, 70);
    assertEquals(SituacaoAcademica.REMF, s);
}

@Test
@DisplayName("Regras de negócio: REPF quando frequência baixa e média entre três e sete")
void repf_quandoFrequenciaBaixaEMediaEntreTresESete() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(4f, 4f, 4f, 70);
    assertEquals(SituacaoAcademica.REPF, s);
}

@Test
@DisplayName("Regras de negócio: REP quando frequência alta e média menor que três")
void rep_quandoFrequenciaAltaEMediaMenorQueTres() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(2.9f, 2.9f, 2.9f, 80);
    assertEquals(SituacaoAcademica.REP, s);
}

@Test
@DisplayName("Regras de negócio: APR quando média sete ou mais e frequência alta")
void apr_quandoMediaSeteOuMaisEFrequentAlta() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(8f, 7f, 7f, 80);
    assertEquals(SituacaoAcademica.APR, s);
}

@Test
@DisplayName("Regras de negócio: APRN quando média entre 5 e 7 e menor nota mínima 3")
void aprn_quandoMediaEntre5E7EMenorNotaMinima3() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, 80);
    assertEquals(SituacaoAcademica.APRN, s);
}

@Test
@DisplayName("Regras de negócio: REC quando média entre 5 e 7 mas alguma nota menor que 3")
void rec_quandoMediaEntre5E7MasAlgumaNotaMenorQue3() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 2.9f, 80);
    assertEquals(SituacaoAcademica.REC, s);
}

@Test
@DisplayName("Regras de negócio: REC quando média entre 3 e 5 com frequência alta")
void rec_quandoMediaEntre3E5ComFrequenciaAlta() {
    SituacaoAcademica s = ConsolidacaoParcial.consolidarParcialmente(4f, 4f, 3f, 80);
    assertEquals(SituacaoAcademica.REC, s);
}
}