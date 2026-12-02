package br.com.aluguelcarros;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CalculadoraCustoLocacaoTest {

    private CalculadoraCustoLocacao calc;

    @BeforeEach
    void setUp() {
        calc = new CalculadoraCustoLocacao();
    }

    // ---------- validações de argumentos ----------
    @Test
    @DisplayName("VAL-01: categoria nula lança NullPointerException")
    void shouldThrowNPEWhenCategoriaIsNull() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-01: nivelCliente nulo lança NullPointerException")
    void shouldThrowNPEWhenNivelClienteIsNull() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-01: tipoSeguro nulo lança NullPointerException")
    void shouldThrowNPEWhenTipoSeguroIsNull() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
    }

    @Test
    @DisplayName("VAL-02: número de diárias <= 0 lança IllegalArgumentException")
    void shouldThrowIAEWhenDiariasZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0,
                        TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-03: quilometragem negativa lança IllegalArgumentException")
    void shouldThrowIAEWhenQuilometragemNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -1, 0,
                        TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-04: horas de atraso negativas lançam IllegalArgumentException")
    void shouldThrowIAEWhenHorasAtrasoNegativas() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -1,
                        TipoSeguro.SEM_SEGURO, false));
    }

    // ---------- descontos por duração ----------
    @Nested
    @DisplayName("Desconto por duração")
    class DescontoDuracao {

        @Test
        @DisplayName("DUR-01: 1 diária sem desconto")
        void dur01() {
            BigDecimal esperado = new BigDecimal("120.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("DUR-02: 4 diárias 5% de desconto")
        void dur02() {
            // valor bruto = 120 * 4 = 480
            // desconto 5% = 24 => 456
            BigDecimal esperado = new BigDecimal("456.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 4,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("DUR-03: 10 diárias 10% de desconto")
        void dur03() {
            // bruto 120*10=1200, desconto 120 => 1080
            BigDecimal esperado = new BigDecimal("1080.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 10,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("DUR-04: 20 diárias 15% de desconto")
        void dur04() {
            // bruto 120*20=2400, desconto 360 => 2040
            BigDecimal esperado = new BigDecimal("2040.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 20,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }
    }

    // ---------- fidelidade ----------
    @Nested
    @DisplayName("Desconto de fidelidade")
    class Fidelidade {

        @Test
        @DisplayName("FID-02: cliente PRATA 7 diárias sem atraso anterior 5%")
        void prataComFidelidade() {
            // 7 diárias ECONOMICO: bruto 840, desconto duração 10% => 756
            // fidelidade 5% de 756 = 37.80 => 718.20
            BigDecimal esperado = new BigDecimal("718.20");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("FID-04: cliente PRATA 7 diárias com atraso anterior sem fidelidade")
        void prataComAtrasoAnterior() {
            // mesmo cálculo sem fidelidade
            // bruto 840, desconto 10% => 756
            BigDecimal esperado = new BigDecimal("756.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7,
                    0, 0, TipoSeguro.SEM_SEGURO, true));
        }

        @Test
        @DisplayName("FID-05: cliente OURO 5 diárias sem atraso anterior 10%")
        void ouroComFidelidade() {
            // 5 diárias ECONOMICO: bruto 600, desconto 5% => 570
            // fidelidade 10% de 570 = 57 => 513
            BigDecimal esperado = new BigDecimal("513.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.OURO, 5,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("FID-06: cliente OURO 4 diárias sem fidelidade")
        void ouroSemFidelidadePorDiarias() {
            // 4 diárias ECONOMICO: bruto 480, desconto 5% => 456
            BigDecimal esperado = new BigDecimal("456.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.OURO, 4,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }
    }

    // ---------- quilometragem ----------
    @Nested
    @DisplayName("Custo de quilometragem")
    class Quilometragem {

        @Test
        @DisplayName("KM-01: dentro da franquia")
        void dentroFranquia() {
            // 2 diárias => franquia 200 km
            BigDecimal esperado = new BigDecimal("240.00"); // 120*2
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2,
                    200, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("KM-02: excedente 50 km (tarifa 0,80)")
        void excedentePrimeiraFaixa() {
            // 1 diária, franquia 100, km rodados 150 => excedente 50
            // custo km = 50 * 0.80 = 40
            BigDecimal esperado = new BigDecimal("160.00"); // 120 + 40
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    150, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("KM-03: excedente 150 km (tarifa 1,00)")
        void excedenteSegundaFaixa() {
            // 1 diária, franquia 100, km 250 => excedente 150
            // custo km = 150 * 1.00 = 150
            BigDecimal esperado = new BigDecimal("270.00"); // 120 + 150
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    250, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("KM-04: excedente 350 km (tarifa 1,50)")
        void excedenteTerceiraFaixa() {
            // 1 diária, franquia 100, km 450 => excedente 350
            // custo km = 350 * 1.5 = 525
            BigDecimal esperado = new BigDecimal("645.00"); // 120 + 525
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    450, 0, TipoSeguro.SEM_SEGURO, false));
        }
    }

    // ---------- seguro ----------
    @Nested
    @DisplayName("Custo de seguro")
    class Seguro {

        @Test
        @DisplayName("SEG-01: sem seguro")
        void semSeguro() {
            BigDecimal esperado = new BigDecimal("120.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("SEG-02: seguro básico")
        void seguroBasico() {
            // 1 diária 120 + 25 = 145
            BigDecimal esperado = new BigDecimal("145.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 0, TipoSeguro.BASICO, false));
        }

        @Test
        @DisplayName("SEG-03: seguro completo")
        void seguroCompleto() {
            // 1 diária 120 + 45 = 165
            BigDecimal esperado = new BigDecimal("165.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 0, TipoSeguro.COMPLETO, false));
        }
    }

    // ---------- atraso ----------
    @Nested
    @DisplayName("Custo de atraso")
    class Atraso {

        @Test
        @DisplayName("ATR-01: 0 hora isento")
        void isentoZero() {
            BigDecimal esperado = new BigDecimal("120.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("ATR-02: 2 horas proporcional (20% * 2)")
        void proporcionalDuasHoras() {
            // 2h * 0.20 * 120 = 48
            BigDecimal esperado = new BigDecimal("168.00"); // 120 + 48
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 2, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("ATR-03: 3 horas proporcional (20% * 3)")
        void proporcionalTresHoras() {
            // 3 * 0.20 * 120 = 72
            BigDecimal esperado = new BigDecimal("192.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 3, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @DisplayName("ATR-04: 4 horas ou mais diária integral")
        void integralQuatroHoras() {
            // custo atraso = 120
            BigDecimal esperado = new BigDecimal("240.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1,
                    0, 4, TipoSeguro.SEM_SEGURO, false));
        }
    }

    // ---------- combinação de descontos ----------
    @Test
    @DisplayName("Combinação de desconto por duração (5%) e fidelidade (10%)")
    void combinacaoDuracaoEFidelidade() {
        // Categoria SUV, 6 diárias, OURO, sem atraso anterior
        // Valor diária = 280
        // Bruto = 1680
        // Desconto duração 5% => 1596
        // Fidelidade 10% => 159.60
        // Total = 1436.40
        BigDecimal esperado = new BigDecimal("1436.40");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO, 6,
                0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    // ---------- grande número de diárias para testar long ----------
    @Test
    @DisplayName("Grande número de diárias não gera cobrança de quilometragem inesperada")
    void grandeNumeroDeDiarias() {
        int diarias = 30_000_000; // 30 milhões, 100*diarias > int max
        // quilometragem dentro da franquia
        long km = 100L * diarias;
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                diarias, (int) km, 0, TipoSeguro.SEM_SEGURO, false);
        // cálculo: valor bruto = 180 * diarias, sem descontos nem extras
        BigDecimal esperado = new BigDecimal(180L).multiply(BigDecimal.valueOf(diarias))
                .setScale(2, RoundingMode.HALF_UP);
        assertEquals(esperado, resultado);
    }

    // ---------- verificação de escala ----------
    @Test
    @DisplayName("TOT-01: retorno tem escala 2")
    void retornoEscalaDuasCasas() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 3,
                350, 2, TipoSeguro.BASICO, false);
        assertEquals(2, total.scale());
    }
}