package br.com.poquer;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemCodigo {

    private Mao criarMao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    /* ---------- EXCEÇÕES ---------- */

    @Test
    @DisplayName("EXC-01 – lista de valores nula")
    void deveLancarNPEQuandoValoresNulo() {
        List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(NullPointerException.class, () -> new Mao(null, naipes));
    }

    @Test
    @DisplayName("EXC-01 – lista de naipes nula")
    void deveLancarNPEQuandoNaipesNulo() {
        List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        assertThrows(NullPointerException.class, () -> new Mao(valores, null));
    }

    @Test
    @DisplayName("EXC-01 – elemento nulo nas listas")
    void deveLancarNPEQuandoElementoNulo() {
        List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
        assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("EXC-02 – tamanho da lista diferente de 5")
    void deveLancarIAEQuandoTamanhoInvalido() {
        List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
        List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS);
        assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
    }

    @Test
    @DisplayName("EXC-03 – pares repetidos")
    void deveLancarIAEQuandoParRepetido() {
        List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.AS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
        List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.PAUS, Naipe.ESPADAS, Naipe.OUROS);
        assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
    }

    /* ---------- REGRAS DE CLASSIFICAÇÃO ---------- */

    @Nested
    @DisplayName("Classificações de mão")
    class Classificacoes {

        @Test
        @DisplayName("REG-01 – SEQUENCIA_REAL_DO_MESMO_NAIPE (10‑J‑Q‑K‑A)")
        void deveClassificarSequenciaRealMesmoNaipe() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("REG-02 – SEQUENCIA_DO_MESMO_NAIPE (5‑6‑7‑8‑9)")
        void deveClassificarSequenciaMesmoNaipe() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO, ValorCarta.NOVE);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.OUROS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("REG-03 – QUADRA (quatro Reis)")
        void deveClassificarQuadra() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
        }

        @Test
        @DisplayName("REG-04 – TRINCA_E_PAR (três Damas e dois Oitos)")
        void deveClassificarTrincaEPar() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.OITO, ValorCarta.OITO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao.classificar());
        }

        @Test
        @DisplayName("REG-05 – CINCO_DO_MESMO_NAIPE (todos paus, sem sequência)")
        void deveClassificarCincoMesmoNaipe() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.PAUS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("REG-06 – SEQUENCIA (2 naipes diferentes)")
        void deveClassificarSequenciaComDiversosNaipe() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.COPAS, Naipe.OUROS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        @DisplayName("REG-07 – TRINCA (três Valetes)")
        void deveClassificarTrinca() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA, mao.classificar());
        }

        @Test
        @DisplayName("REG-08 – DOIS_PARES (dois As e dois Reis)")
        void deveClassificarDoisPares() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.AS, ValorCarta.AS, ValorCarta.REI, ValorCarta.REI, ValorCarta.TRES);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.DOIS_PARES, mao.classificar());
        }

        @Test
        @DisplayName("REG-09 – UM_PAR (um par de Damas)")
        void deveClassificarUmPar() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.NOVE);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
        }

        @Test
        @DisplayName("REG-10 – CARTA_ALTA (nenhum outro padrão)")
        void deveClassificarCartaAlta() {
            List<ValorCarta> valores = Arrays.asList(
                    ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.NOVE);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
        }
    }

    /* ---------- TESTES DE LIMITE DE SEQUÊNCIA ---------- */

    @Test
@DisplayName("Sequências envolvendo o Ás: Ás como menor da sequência (Ás‑2‑3‑4‑5)")
void deveClassificarSequenciaBaixaComAs() {
    List<ValorCarta> valores = Arrays.asList(
            ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
    List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
    Mao mao = criarMao(valores, naipes);
    assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
}

@Test
@DisplayName("Sequências envolvendo o Ás: Ás como maior da sequência (10‑J‑Q‑K‑Ás) já testado em REG-01")
void deveClassificarSequenciaAltaComAs() {
    // reutiliza o teste REG-01 para garantir que a lógica aceita o Ás no topo
    List<ValorCarta> valores = Arrays.asList(
            ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
    List<Naipe> naipes = Collections.nCopies(5, Naipe.OUROS);
    Mao mao = criarMao(valores, naipes);
    assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
}

@Test
@DisplayName("Sequências envolvendo o Ás: Ás no meio quebra sequência (Q‑K‑Ás‑2‑3)")
void deveNaoClassificarSequenciaComAsNoMeio() {
    List<ValorCarta> valores = Arrays.asList(
            ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
    List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
    Mao mao = criarMao(valores, naipes);
    // não é sequência, nem nenhum outro padrão especial
    assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
}
}