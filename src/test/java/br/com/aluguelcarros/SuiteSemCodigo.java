package br.com.aluguelcarros;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CalculadoraCustoLocacaoTest {

    private final CalculadoraCustoLocacao calc = new CalculadoraCustoLocacao();

    private static BigDecimal bd(double v) {
        return BigDecimal.valueOf(v).setScale(2, RoundingMode.HALF_UP);
    }

    @Test
@DisplayName("Validações de argumentos: categoria nula lança NullPointerException")
void categoriaNulaLancaNullPointerException() {
    assertThrows(NullPointerException.class,
            () -> calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
}

@Test
@DisplayName("Validações de argumentos: nível nulo lança NullPointerException")
void nivelNuloLancaNullPointerException() {
    assertThrows(NullPointerException.class,
            () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
}

@Test
@DisplayName("Validações de argumentos: seguro nulo lança NullPointerException")
void seguroNuloLancaNullPointerException() {
    assertThrows(NullPointerException.class,
            () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
}

@Test
@DisplayName("Validações de argumentos: número de diárias zero lança IllegalArgumentException")
void numeroDiariasZeroLancaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class,
            () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0,
                    TipoSeguro.SEM_SEGURO, false));
}

@Test
@DisplayName("Validações de argumentos: quilometragem negativa lança IllegalArgumentException")
void quilometragemNegativaLancaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class,
            () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -1, 0,
                    TipoSeguro.SEM_SEGURO, false));
}

@Test
@DisplayName("Validações de argumentos: atraso negativo lança IllegalArgumentException")
void atrasoNegativoLancaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class,
            () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -1,
                    TipoSeguro.SEM_SEGURO, false));
}

@Test
@DisplayName("Descontos por duração: desconto zero por duração")
void descontoZeroPorDuracao() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    assertEquals(bd(240.00), total);
}

@Test
@DisplayName("Descontos por duração: desconto de cinco por cento")
void descontoCincoPorCento() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 3, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    assertEquals(bd(513.00), total);
}

@Test
@DisplayName("Descontos por duração: desconto de dez por cento com fidelidade PRATA")
void descontoDezPorCentoComFidelidadePrata() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    // 120*7 = 840 ; -10% = 756 ; -5% fidelidade = 718.20
    assertEquals(bd(718.20), total);
}

@Test
@DisplayName("Descontos por duração: desconto de quinze por cento com fidelidade OURO")
void descontoQuinzePorCentoComFidelidadeOuro() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO, 15, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    // 280*15 = 4200 ; -15% = 3570 ; -10% = 3213
    assertEquals(bd(3213.00), total);
}

@Test
@DisplayName("Cobrança de quilometragem: dentro da franquia sem custo")
void dentroDaFranquiaSemCusto() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 200, 0,
            TipoSeguro.SEM_SEGURO, false);
    assertEquals(bd(240.00), total);
}

@Test
@DisplayName("Cobrança de quilometragem: excedente na primeira faixa")
void excedentePrimeiraFaixa() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 250, 0,
            TipoSeguro.SEM_SEGURO, false);
    // excess 50 *0.80 = 40
    assertEquals(bd(280.00), total);
}

@Test
@DisplayName("Cobrança de quilometragem: excedente na segunda faixa")
void excedenteSegundaFaixa() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 351, 0,
            TipoSeguro.SEM_SEGURO, false);
    // franchise 200, excess 151 -> rate 1.00 => 151
    assertEquals(bd(391.00), total);
}

@Test
@DisplayName("Cobrança de quilometragem: excedente na terceira faixa")
void excedenteTerceiraFaixa() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 601, 0,
            TipoSeguro.SEM_SEGURO, false);
    // excess 401 *1.50 = 601.5
    assertEquals(bd(841.50), total);
}

@Test
@DisplayName("Seguros: sem seguro")
void semSeguro() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    assertEquals(bd(280.00), total);
}

@Test
@DisplayName("Seguros: seguro básico")
void seguroBasico() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 0, 0,
            TipoSeguro.BASICO, false);
    // 280 + 25
    assertEquals(bd(305.00), total);
}

@Test
@DisplayName("Seguros: seguro completo")
void seguroCompleto() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0,
            TipoSeguro.COMPLETO, false);
    // 120 + 45
    assertEquals(bd(165.00), total);
}

@Test
@DisplayName("Atrasos: atraso isento")
void atrasoIsento() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 1, 0, 1,
            TipoSeguro.SEM_SEGURO, false);
    assertEquals(bd(180.00), total);
}

@Test
@DisplayName("Atrasos: atraso proporcional de duas horas")
void atrasoProporcionalDuasHoras() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 1, 0, 2,
            TipoSeguro.SEM_SEGURO, false);
    // 180 + 2*0.2*180 = 180 + 72 = 252
    assertEquals(bd(252.00), total);
}

@Test
@DisplayName("Atrasos: atraso proporcional de três horas")
void atrasoProporcionalTresHoras() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 1, 0, 3,
            TipoSeguro.SEM_SEGURO, false);
    // 180 + 3*0.2*180 = 180 + 108 = 288
    assertEquals(bd(288.00), total);
}

@Test
@DisplayName("Atrasos: atraso integral de quatro horas")
void atrasoIntegralQuatroHoras() {
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 4,
            TipoSeguro.SEM_SEGURO, false);
    // 120 + 120 = 240
    assertEquals(bd(240.00), total);
}

@Test
@DisplayName("Combinações complexas: caso complexo")
void casoComplexo() {
    // 5 dias SUV, OURO, km 620 (franquia 500, excess 120 -> rate 1.00)
    // seguro COMPLETO 45*5 = 225
    // atraso 3h proporcional -> 3*0.2*280 = 168
    // daily bruta 280*5 = 1400
    // desconto 5% -> 1330
    // fidelidade 10% -> 1197
    // total = 1197 + 120 + 225 + 168 = 1710
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO, 5, 620, 3,
            TipoSeguro.COMPLETO, false);
    assertEquals(bd(1710.00), total);
}

@Test
@DisplayName("Combinações complexas: fidelidade anulada por atraso anterior")
void fidelidadeAnuladaPorAtrasoAnterior() {
    // PRATA, 7 dias, mas possui atraso anterior -> sem fidelidade
    // 120*7 = 840 ; desconto 10% = 756 ; sem fidelidade
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7, 0, 0,
            TipoSeguro.SEM_SEGURO, true);
    assertEquals(bd(756.00), total);
}

@Test
@DisplayName("Combinações complexas: grande número de diárias sem overflow")
void grandeNumeroDeDiariasSemOverflow() {
    int diarias = 30_000_000;
    BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, diarias, 0, 0,
            TipoSeguro.SEM_SEGURO, false);
    // 280 * diarias = 8_400_000_000
    // desconto 15% => 7_140_000_000
    assertEquals(bd(7_140_000_000.00), total);
}
}