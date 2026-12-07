package br.com.poquer;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemAnalise {

    // Helper to create a hand
    private Mao criarMao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    @Test
@DisplayName("Classificações válidas: Sequência real do mesmo naipe (10 J Q K A)")
void sequenciaRealMesmoNaipe() {
    Mao mao = criarMao(
            List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS),
            List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Sequência do mesmo naipe (5 6 7 8 9)")
void sequenciaMesmoNaipe() {
    Mao mao = criarMao(
            List.of(ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO, ValorCarta.NOVE),
            List.of(Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Quadra")
void quadra() {
    Mao mao = criarMao(
            List.of(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Trinca e par (Full House)")
void trincaEPar() {
    Mao mao = criarMao(
            List.of(ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.TRES, ValorCarta.TRES),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS)
    );
    assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Cinco do mesmo naipe sem sequência")
void cincoMesmoNaipe() {
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE),
            List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS)
    );
    assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Sequência misturando naipes")
void sequenciaDiversosNaipe() {
    Mao mao = criarMao(
            List.of(ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Trinca")
void trinca() {
    Mao mao = criarMao(
            List.of(ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.NOVE),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.TRINCA, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Dois pares")
void doisPares() {
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.REI, ValorCarta.REI, ValorCarta.CINCO),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.DOIS_PARES, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Um par")
void umPar() {
    Mao mao = criarMao(
            List.of(ValorCarta.SEIS, ValorCarta.SEIS, ValorCarta.TRES, ValorCarta.SETE, ValorCarta.NOVE),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Carta alta")
void cartaAlta() {
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
}

@Test
@DisplayName("Classificações válidas: Sequência baixa A‑2‑3‑4‑5")
void sequenciaBaixaA2345() {
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
}

@Test
@DisplayName("Validação de argumentos: Lista nula lança NullPointerException")
void listaNula() {
    assertAll(
            () -> assertThrows(NullPointerException.class, () -> new Mao(null, List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS))),
            () -> assertThrows(NullPointerException.class, () -> new Mao(List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO), null))
    );
}

@Test
@DisplayName("Validação de argumentos: Elemento nulo nas listas lança NullPointerException")
void elementoNulo() {
    List<ValorCarta> valoresComNulo = List.of(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
    List<Naipe> naipesComNulo = List.of(Naipe.COPAS, Naipe.OUROS, null, Naipe.PAUS, Naipe.ESPADAS);
    assertAll(
            () -> assertThrows(NullPointerException.class, () -> new Mao(valoresComNulo, List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS))),
            () -> assertThrows(NullPointerException.class, () -> new Mao(List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO), naipesComNulo))
    );
}

@Test
@DisplayName("Validação de argumentos: Tamanho diferente de 5 lança IllegalArgumentException")
void tamanhoInvalido() {
    List<ValorCarta> quatro = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO);
    List<Naipe> seis = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS, Naipe.OUROS);
    assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> new Mao(quatro, List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS))),
            () -> assertThrows(IllegalArgumentException.class, () -> new Mao(List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO), seis))
    );
}

@Test
@DisplayName("Validação de argumentos: Cartas duplicadas lançam IllegalArgumentException")
void cartasDuplicadas() {
    List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO);
    List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS);
    assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
}

@Test
@DisplayName("Validação de argumentos: Mesmo valor com naipes diferentes é permitido")
void mesmoValorDiferentesNaipe() {
    // Não deve lançar exceção, apenas classificar como par ou outro.
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO),
            List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
}

@Test
@DisplayName("Prioridade de classificação: Quadra tem prioridade sobre sequência do mesmo naipe")
void quadraPrioridadeSobreSequenciaMesmoNaipe() {
    // mão que poderia ser sequência do mesmo naipe se não fosse a quadra
    Mao mao = criarMao(
            List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.AS, ValorCarta.AS, ValorCarta.DEZ),
            List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
}

@Test
@DisplayName("Prioridade de classificação: Sequência real tem prioridade sobre sequência do mesmo naipe")
void sequenciaRealPrioridade() {
    Mao mao = criarMao(
            List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS),
            List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
}

@Test
@DisplayName("Prioridade de classificação: Sequência do mesmo naipe tem prioridade sobre cinco do mesmo naipe")
void sequenciaMesmoNaipePrioridadeSobreFlush() {
    Mao mao = criarMao(
            List.of(ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE),
            List.of(Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS)
    );
    assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
}
}