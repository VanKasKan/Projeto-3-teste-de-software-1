package br.com.aluguelcarros;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculadoraCustoLocacaoTest {

    private final CalculadoraCustoLocacao calc = new CalculadoraCustoLocacao();

    @Test
    @DisplayName("VAL-01 - categoria nula lança NullPointerException")
    void deveLancarNPEQuandoCategoriaNula() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-01 - nivelCliente nulo lança NullPointerException")
    void deveLancarNPEQuandoNivelClienteNulo() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-01 - seguro nulo lança NullPointerException")
    void deveLancarNPEQuandoSeguroNulo() {
        assertThrows(NullPointerException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
    }

    @Test
    @DisplayName("VAL-02 - número de diárias <= 0 lança IllegalArgumentException")
    void deveLancarIAEQuandoDiariasInvalidas() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0,
                        TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-03 - quilometragem negativa lança IllegalArgumentException")
    void deveLancarIAEQuandoQuilometragemNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -1, 0,
                        TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("VAL-04 - horas de atraso negativas lançam IllegalArgumentException")
    void deveLancarIAEQuandoHorasAtrasoNegativas() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -1,
                        TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("DUR-01 - desconto por duração 0% (1 a 2 diárias)")
    void deveCalcularSemDescontoDuracao() {
        BigDecimal esperado = new BigDecimal("240.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("DUR-02 - desconto por duração 5% (3 a 6 diárias)")
    void deveCalcularDescontoDuracao5Porcento() {
        BigDecimal esperado = new BigDecimal("684.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 4, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("DUR-03 + FID-02 - desconto duração 10% + fidelidade prata 5%")
    void deveCalcularDescontoDuracao10EfidPrata() {
        BigDecimal esperado = new BigDecimal("1675.80");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.PRATA, 7, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("DUR-04 + FID-05 - desconto duração 15% + fidelidade ouro 10%")
    void deveCalcularDescontoDuracao15EfidOuro() {
        BigDecimal esperado = new BigDecimal("1377.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.OURO, 15, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("KM-02 - excedente 1 a 100 km (tarifa 0,80)")
    void deveCalcularCustoKmPrimeiraFaixa() {
        // 1 diária ECONOMICO, franquia 100 km, km rodados 150 => excedente 50
        BigDecimal esperado = new BigDecimal("160.00"); // 120 + 50*0.80 = 160
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 150, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("KM-03 - excedente 101 a 300 km (tarifa 1,00)")
    void deveCalcularCustoKmSegundaFaixa() {
        // 2 diárias INTERMEDIARIO, franquia 200 km, km rodados 350 => excedente 150
        BigDecimal esperado = new BigDecimal("510.00"); // 360 + 150*1.00 = 510
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 2, 350, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("KM-04 - excedente >300 km (tarifa 1,50)")
    void deveCalcularCustoKmTerceiraFaixa() {
        // 1 diária SUV, franquia 100 km, km rodados 450 => excedente 350
        BigDecimal esperado = new BigDecimal("805.00"); // 280 + 350*1.5 = 805
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 450, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("SEG-02 - seguro básico")
    void deveCalcularCustoSeguroBasico() {
        // 3 diárias ECONOMICO, desconto 5% (3 diárias)
        // Diárias: 120*3 = 360, desconto 5% = 18 => 342
        // Seguro: 25*3 = 75
        // Total = 417
        BigDecimal esperado = new BigDecimal("417.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 3, 0, 0,
                TipoSeguro.BASICO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("SEG-03 - seguro completo")
    void deveCalcularCustoSeguroCompleto() {
        // 1 diária INTERMEDIARIO, sem desconto, seguro 45
        BigDecimal esperado = new BigDecimal("225.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 1, 0, 0,
                TipoSeguro.COMPLETO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("ATR-01 - atraso isento (0 a 1 hora)")
    void deveCalcularAtrasoIsento() {
        BigDecimal esperado = new BigDecimal("120.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 1,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("ATR-02 - atraso proporcional (2 a 3 horas)")
    void deveCalcularAtrasoProporcional() {
        // 2 diárias ECONOMICO, sem desconto, diárias = 240
        // atraso 3h => 120 * 0.20 * 3 = 72
        // total = 312
        BigDecimal esperado = new BigDecimal("312.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 0, 3,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("ATR-03 - atraso integral (>=4 horas)")
    void deveCalcularAtrasoIntegral() {
        // 1 diária SUV, atraso 5h => custo atraso = 280
        // total = 560
        BigDecimal esperado = new BigDecimal("560.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 0, 5,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("FID-04 - cliente prata com atraso anterior não recebe fidelidade")
    void clientePrataComAtrasoAnteriorSemFidelidade() {
        // 7 diárias SUV, desconto 10% = 1964? wait compute:
        // bruto 280*7=1960, desconto 10% =196 => 1764, sem fidelidade
        BigDecimal esperado = new BigDecimal("1764.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.PRATA, 7, 0, 0,
                TipoSeguro.SEM_SEGURO, true);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("FID-06 - cliente ouro com menos de 5 diárias não recebe fidelidade")
    void clienteOuroMenosDeCincoDiariasSemFidelidade() {
        // 4 diárias ECONOMICO, desconto 5% (4 diárias)
        // bruto 480, desconto 24 => 456
        BigDecimal esperado = new BigDecimal("456.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.OURO, 4, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Grande número de diárias para validar cálculo sem overflow")
    void deveCalcularComNumeroDeDiariasMuitoGrande() {
        int diarias = 300_000;
        // ECONOMICO, bruto = 120 * 300000 = 36_000_000
        // desconto 15% = 5_400_000
        // valor final = 30_600_000
        BigDecimal esperado = new BigDecimal("30600000.00");
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, diarias, 0,
                0, TipoSeguro.SEM_SEGURO, false);
        assertEquals(esperado, resultado);
    }

    @Test
    @DisplayName("Escala de retorno sempre 2 casas decimais")
    void retornoComEscalaCorreta() {
        BigDecimal resultado = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0,
                TipoSeguro.SEM_SEGURO, false);
        assertEquals(2, resultado.scale());
        assertEquals(RoundingMode.HALF_UP, resultado.roundingMode());
    }
}