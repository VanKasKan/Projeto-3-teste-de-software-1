package br.com.poquer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SuiteSemEspecificacao {

    private Mao criarMao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    @Test
    @DisplayName("Validação de entrada lista de valor nula")

    void deveLancarNullPointerExceptionQuandoListaDeValoresEhNula() {
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(NullPointerException.class, () -> new Mao(null, naipes));
    }

    @Test
    @DisplayName("Validação de entrada lista de naipe nula")
    void deveLancarNullPointerExceptionQuandoListaDeNaipesEhNula() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        assertThrows(NullPointerException.class, () -> new Mao(valores, null));
    }

    @Test
    @DisplayName("Validação de entrada algum valor é nulo")
    void deveLancarNullPointerExceptionQuandoAlgumValorEhNulo() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("Validação de entrada algum naipe é nulo")
    void deveLancarNullPointerExceptionQuandoAlgumNaipeEhNulo() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = List.of(Naipe.COPAS, null, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("Validação de entrada tamanho da lista de valores é diferente de 5")
    void deveLancarIllegalArgumentExceptionQuandoTamanhoDaListaDeValoresDiferenteDeCinco() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS);
        assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("Validação de entrada tamanho da lista de naipes é diferente de cinco")
    void deveLancarIllegalArgumentExceptionQuandoTamanhoDaListaDeNaipesDiferenteDeCinco() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS);
        assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("Validação de entrada Quando Cartas Duplicadas")
    void deveLancarIllegalArgumentExceptionQuandoCartasDuplicadas() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
    }


    @Test
    @DisplayName("Classificações de mão Sequencia Real Do Mesmo Naipe")
    void deveClassificarSequenciaRealDoMesmoNaipe() {
        List<ValorCarta> valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
        List<Naipe> naipes = List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Sequencia Do Mesmo Naipe")
    void deveClassificarSequenciaDoMesmoNaipe() {
        List<ValorCarta> valores = List.of(ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Quadra")
    void deveClassificarQuadra() {
        List<ValorCarta> valores = List.of(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Trinca E Par")
    void deveClassificarTrincaEPar() {
        List<ValorCarta> valores = List.of(ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.DAMA, ValorCarta.DAMA);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Cinco Do Mesmo Naipe")
    void deveClassificarCincoDoMesmoNaipe() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE, ValorCarta.REI);
        List<Naipe> naipes = List.of(Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Sequencia Com Naipes Misturados")
    void deveClassificarSequenciaComNaipesMisturados() {
        List<ValorCarta> valores = List.of(ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.COPAS, Naipe.OUROS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Trinca")
    void deveClassificarTrinca() {
        List<ValorCarta> valores = List.of(ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.CINCO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.TRINCA, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão DoisPares")
    void deveClassificarDoisPares() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.REI, ValorCarta.REI, ValorCarta.TRES);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.DOIS_PARES, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Um Par")
    void deveClassificarUmPar() {
        List<ValorCarta> valores = List.of(ValorCarta.SEIS, ValorCarta.SEIS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
    }

    @Test
    @DisplayName("Classificações de mão Carta Alta")
    void deveClassificarCartaAlta() {
        List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.SEIS);
        List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        Mao mao = criarMao(valores, naipes);
        assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
    }
}