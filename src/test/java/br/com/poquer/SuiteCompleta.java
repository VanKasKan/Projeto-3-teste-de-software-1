package br.com.poquer;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuiteCompleta {

    // Helper to create a hand
    private Mao mao(ValorCarta[] valores, Naipe[] naipes) {
        return new Mao(List.of(valores), List.of(naipes));
    }

    @Test
@DisplayName("Validação de entrada: deve lançar NullPointerException quando lista valores é nula")
void deveLancarNullPointerExceptionQuandoListaValoresEhNula() {
    List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
    Executable criacao = () -> new Mao(null, naipes);
    assertThrows(NullPointerException.class, criacao);
}

@Test
@DisplayName("Validação de entrada: deve lançar NullPointerException quando lista naipes é nula")
void deveLancarNullPointerExceptionQuandoListaNaipesEhNula() {
    List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
    Executable criacao = () -> new Mao(valores, null);
    assertThrows(NullPointerException.class, criacao);
}

@Test
@DisplayName("Validação de entrada: deve lançar NullPointerException quando algum valor é nulo")
void deveLancarNullPointerExceptionQuandoAlgumValorEhNulo() {
    List<ValorCarta> valores = List.of(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
    List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
    Executable criacao = () -> new Mao(valores, naipes);
    assertThrows(NullPointerException.class, criacao);
}

@Test
@DisplayName("Validação de entrada: deve lançar NullPointerException quando algum naipe é nulo")
void deveLancarNullPointerExceptionQuandoAlgumNaipeEhNulo() {
    List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
    List<Naipe> naipes = List.of(Naipe.COPAS, null, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
    Executable criacao = () -> new Mao(valores, naipes);
    assertThrows(NullPointerException.class, criacao);
}

@Test
@DisplayName("Validação de entrada: deve lançar IllegalArgumentException quando tamanho é diferente de cinco")
void deveLancarIllegalArgumentExceptionQuandoTamanhoDiferenteDeCinco() {
    List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
    List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS);
    Executable criacao = () -> new Mao(valores, naipes);
    assertThrows(IllegalArgumentException.class, criacao);
}

@Test
@DisplayName("Validação de entrada: deve lançar IllegalArgumentException quando cartas duplicadas")
void deveLancarIllegalArgumentExceptionQuandoCartasDuplicadas() {
    ValorCarta[] valores = {ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.AS, ValorCarta.CINCO};
    Naipe[] naipes = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.ESPADAS};
    Executable criacao = () -> mao(valores, naipes);
    assertThrows(IllegalArgumentException.class, criacao);
}

@Test
@DisplayName("Classificações de mão: sequência real do mesmo naipe")
void sequenciaRealDoMesmoNaipe() {
    ValorCarta[] v = {ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS};
    Naipe[] n = {Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS};
    assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: sequência do mesmo naipe")
void sequenciaDoMesmoNaipe() {
    ValorCarta[] v = {ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE};
    Naipe[] n = {Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: quadra")
void quadra() {
    ValorCarta[] v = {ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.QUADRA, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: trinca e par")
void trincaEPar() {
    ValorCarta[] v = {ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.DAMA, ValorCarta.DAMA};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS};
    assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: cinco do mesmo naipe sem sequência")
void cincoDoMesmoNaipeSemSequencia() {
    ValorCarta[] v = {ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE};
    Naipe[] n = {Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS};
    assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: sequência com naipe misturado")
void sequenciaComNaipeMisturado() {
    ValorCarta[] v = {ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.COPAS, Naipe.OUROS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.SEQUENCIA, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: trinca")
void trinca() {
    ValorCarta[] v = {ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.TRES};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS};
    assertEquals(ClassificacaoMao.TRINCA, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: dois pares")
void doisPares() {
    ValorCarta[] v = {ValorCarta.CINCO, ValorCarta.CINCO, ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.AS};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.DOIS_PARES, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: um par")
void umPar() {
    ValorCarta[] v = {ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.UM_PAR, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: carta alta")
void cartaAlta() {
    ValorCarta[] v = {ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.CARTA_ALTA, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: sequência baixa com Ás no início")
void sequenciaBaixaComAsNoInicio() {
    ValorCarta[] v = {ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO};
    Naipe[] n = {Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS};
    assertEquals(ClassificacaoMao.SEQUENCIA, mao(v, n).classificar());
}

@Test
@DisplayName("Classificações de mão: sequência alta com Ás no fim mas naipe diferente")
void sequenciaAltaComAsNoFimMasNaipeDiferente() {
    ValorCarta[] v = {ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS};
    Naipe[] n = {Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.OUROS};
    assertEquals(ClassificacaoMao.SEQUENCIA, mao(v, n).classificar());
}
}