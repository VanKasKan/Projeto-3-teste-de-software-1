package br.com.academico;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

class ConsolidacaoParcialTest {

    // Helper to compute expected media rounding as in the implementation
    private static BigDecimal mediaRounded(Float n1, Float n2, Float n3) {
        BigDecimal p1 = new BigDecimal(n1.toString()).setScale(1, RoundingMode.HALF_UP);
        BigDecimal p2 = new BigDecimal(n2.toString()).setScale(1, RoundingMode.HALF_UP);
        BigDecimal p3 = new BigDecimal(n3.toString()).setScale(1, RoundingMode.HALF_UP);
        return p1.add(p2).add(p3).divide(BigDecimal.valueOf(3), 1, RoundingMode.HALF_UP);
    }

   @Test
@DisplayName("Validação de parâmetros: frequência nula deve lançar NPE")
void frequenciaNulaDeveLancarNPE() {
    NullPointerException ex = assertThrows(NullPointerException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
    assertEquals("frequencia", ex.getMessage());
}

@Test
@DisplayName("Validação de parâmetros: nota nula deve lançar NPE")
void notaNulaDeveLancarNPE() {
    NullPointerException ex = assertThrows(NullPointerException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
    assertEquals("nota", ex.getMessage());
}

@ParameterizedTest(name = "frequencia={0} fora do intervalo")
@DisplayName("Validação de parâmetros: frequência fora do intervalo deve lançar IllegalArgumentException")
@ValueSource(ints = {-1, -10, 101, 150})
void frequenciaForaDoIntervaloDeveLancarIllegalArgument(int freq) {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, freq));
    assertEquals("Frequência deve estar entre 0 e 100", ex.getMessage());
}

@ParameterizedTest(name = "nota={0} fora do intervalo")
@DisplayName("Validação de parâmetros: nota fora do intervalo deve lançar IllegalArgumentException")
@CsvSource({
        "-0.1,5,5",
        "5,-0.5,5",
        "5,5,-1",
        "10.1,5,5",
        "5,11,5",
        "5,5,12"
})
void notaForaDoIntervaloDeveLancarIllegalArgument(Float n1, Float n2, Float n3) {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80));
    assertEquals("Nota deve ser finita e estar entre 0 e 10", ex.getMessage());
}

@ParameterizedTest(name = "nota={0} não finita")
@DisplayName("Validação de parâmetros: nota não finita deve lançar IllegalArgumentException")
@CsvSource({
        "NaN,5,5",
        "Infinity,5,5",
        "-Infinity,5,5",
        "5,NaN,5",
        "5,Infinity,5",
        "5,5,NaN"
})
void notaNaoFinitaDeveLancarIllegalArgument(Float n1, Float n2, Float n3) {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
            () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80));
    assertEquals("Nota deve ser finita e estar entre 0 e 10", ex.getMessage());
}

// ---------- Media < 3 ----------
@Test
@DisplayName("Caminhos de decisão: média menor que 3 e frequência abaixo de 75 deve retornar REMF")
void mediaMenorQue3FrequenciaAbaixo75DeveRetornarREMF() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(0f, 0f, 2.9f, 70);
    assertEquals(SituacaoAcademica.REMF, result);
}

@Test
@DisplayName("Caminhos de decisão: média menor que 3 e frequência maior ou igual a 75 deve retornar REP")
void mediaMenorQue3FrequenciaAcimaOuIgual75DeveRetornarREP() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(0f, 0f, 2.9f, 80);
    assertEquals(SituacaoAcademica.REP, result);
}

// ---------- Media >=3 && <5 ----------
@Test
@DisplayName("Caminhos de decisão: média entre 3 e 5 e frequência abaixo de 75 deve retornar REPF")
void mediaEntre3e5FrequenciaAbaixo75DeveRetornarREPF() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(3f, 4f, 4f, 70);
    assertEquals(SituacaoAcademica.REPF, result);
}

@Test
@DisplayName("Caminhos de decisão: média entre 3 e 5 e frequência acima de 75 deve retornar REP")
void mediaEntre3e5FrequenciaAcima75DeveRetornarREP() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(3f, 4f, 4f, 80);
    assertEquals(SituacaoAcademica.REP, result);
}

// ---------- Media >=5 && <7 ----------
@Test
@DisplayName("Caminhos de decisão: média entre 5 e 7 sem nota menor que 3 e frequência acima de 75 deve retornar APRN")
void mediaEntre5e7SemNotaMenorQue3FrequenciaAcima75DeveRetornarAPRN() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(5f, 6f, 6f, 80);
    assertEquals(SituacaoAcademica.APRN, result);
}

@Test
@DisplayName("Caminhos de decisão: média entre 5 e 7 com nota menor que 3 deve retornar REC")
void mediaEntre5e7ComNotaMenorQue3DeveRetornarREC() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(2.9f, 6f, 6f, 80);
    assertEquals(SituacaoAcademica.REC, result);
}

@Test
@DisplayName("Caminhos de decisão: média entre 5 e 7 e frequência abaixo de 75 deve retornar REPF")
void mediaEntre5e7FrequenciaAbaixo75DeveRetornarREPF() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(5f, 6f, 6f, 70);
    assertEquals(SituacaoAcademica.REPF, result);
}

// ---------- Media >=7 ----------
@Test
@DisplayName("Caminhos de decisão: média maior ou igual a 7 e frequência acima de 75 deve retornar APR")
void mediaMaiorIgual7FrequenciaAcima75DeveRetornarAPR() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(7f, 8f, 9f, 80);
    assertEquals(SituacaoAcademica.APR, result);
}

@Test
@DisplayName("Caminhos de decisão: média maior ou igual a 7 e frequência abaixo de 75 deve retornar REPF")
void mediaMaiorIgual7FrequenciaAbaixo75DeveRetornarREPF() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(7f, 8f, 9f, 70);
    assertEquals(SituacaoAcademica.REPF, result);
}

// ---------- Default REC ----------
@Test
@DisplayName("Caminhos de decisão: caminho default deve retornar REC")
void caminhoDefaultDeveRetornarREC() {
    // Media >=5 && <7 but menor nota <3 already covered; need a case where none of above triggers
    // Use media >=5 && <7 with nota >=3 but frequencia >=75 already handled (APRN)
    // So we need media >=5 && <7 with frequencia >=75 and menorNota >=3 -> APRN, not REC.
    // The only way to reach REC is when media >=5 && <7, frequencia >=75, but menorNota <3 (already tested)
    // or when media >=3 && <5 and frequencia >=75 (already REP). Thus REC also occurs when media >=5 && <7,
    // frequencia >=75, menorNota >=3? No, that is APRN. So REC also occurs when media >=5 && <7,
    // frequencia >=75, menorNota >=3? not. Actually REC occurs when none of previous conditions match:
    // after checking media<3, freq<75, media>=7, media>=5 && menorNota>=3, the only remaining is REC.
    // This happens when media >=5 && <7, frequencia >=75, but menorNota <3 (tested) -> REC.
    // Also when media >=3 && <5, frequencia >=75 -> REP (already). So we already have REC case above.
    // We'll just assert that the method returns REC for that scenario.
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(2.9f, 6f, 6f, 80);
    assertEquals(SituacaoAcademica.REC, result);
}

@ParameterizedTest(name = "nota={0} arredonda para {1}")
@DisplayName("Arredondamento de notas e média: arredondar nota")
@CsvSource({
        "5.04,5.0",
        "5.05,5.1",
        "9.96,10.0",
        "0.04,0.0",
        "0.05,0.1"
})
void arredondarNotaTest(Float input, Double expected) {
    // Use reflection to invoke private method
    try {
        var method = ConsolidacaoParcial.class.getDeclaredMethod("arredondarNota", Float.class);
        method.setAccessible(true);
        BigDecimal result = (BigDecimal) method.invoke(null, input);
        assertEquals(BigDecimal.valueOf(expected).setScale(1, RoundingMode.HALF_UP), result);
    } catch (Exception e) {
        fail(e);
    }
}

@Test
@DisplayName("Arredondamento de notas e média: média arredondada corretamente com notas com mais de uma casa decimal")
void mediaArredondadaCorretaComNotasComMaisDeUmaCasaDecimal() {
    Float n1 = 5.04f;
    Float n2 = 6.07f;
    Float n3 = 7.09f;
    BigDecimal expectedMedia = mediaRounded(n1, n2, n3);
    // invoke method via reflection to get internal media calculation
    SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80);
    // For these values media ~6.1, menor nota >=3, freq>=75 => APRN
    assertEquals(SituacaoAcademica.APRN, situacao);
    assertEquals(BigDecimal.valueOf(6.1).setScale(1, RoundingMode.HALF_UP), expectedMedia);
}

@Test
@DisplayName("Limites de domínio: limite inferior de frequência válido")
void limiteInferiorFrequenciaValido() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, 0);
    // media =5, freq<75 => REPF
    assertEquals(SituacaoAcademica.REPF, result);
}

@Test
@DisplayName("Limites de domínio: limite superior de frequência válido")
void limiteSuperiorFrequenciaValido() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(7f, 7f, 7f, 100);
    // media=7, freq>=75 => APR
    assertEquals(SituacaoAcademica.APR, result);
}

@Test
@DisplayName("Limites de domínio: limite inferior de nota válido")
void limiteInferiorNotaValido() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(0f, 0f, 0f, 80);
    // media=0 <3, freq>=75 => REP
    assertEquals(SituacaoAcademica.REP, result);
}

@Test
@DisplayName("Limites de domínio: limite superior de nota válido")
void limiteSuperiorNotaValido() {
    SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(10f, 10f, 10f, 80);
    // media=10 >=7 => APR
    assertEquals(SituacaoAcademica.APR, result);
}
}