package br.com.aluguelcarros;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCustoLocacaoTest {

    private final CalculadoraCustoLocacao calculadora = new CalculadoraCustoLocacao();

    @Test
@DisplayName("Cálculos válidos: Sem descontos, sem km, sem seguro, sem atraso")
void casoBasico() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("120.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Desconto por duração de 5% (3‑6 diárias)")
void descontoDuracaoCincoPorcento() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.INTERMEDIARIO,
            NivelCliente.COMUM,
            4,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("684.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Desconto de fidelidade PRATA 5% a partir de 7 diárias")
void fidelidadePrata() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.SUV,
            NivelCliente.PRATA,
            7,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("1675.80"), total);
}

@Test
@DisplayName("Cálculos válidos: Desconto de fidelidade OURO 10% a partir de 5 diárias")
void fidelidadeOuro() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.OURO,
            5,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("513.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Cobrança de km excedente até 100 km (R$0,80/km)")
void kmExcedenteAteCem() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            2,
            250,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("280.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Cobrança de km excedente 101‑300 km (R$1,00/km)")
void kmExcedenteEntreCentoETrezentos() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            250,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("270.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Cobrança de km excedente acima de 300 km (R$1,50/km)")
void kmExcedenteAcimaTrezentos() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            500,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("720.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Seguro básico por diária")
void seguroBasico() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            0,
            TipoSeguro.BASICO,
            false);
    assertEquals(new BigDecimal("145.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Atraso de 2 horas (20% da diária por hora)")
void atrasoDuasHoras() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            2,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("168.00"), total);
}

@Test
@DisplayName("Cálculos válidos: Atraso de 4 horas (cobrança de uma diária inteira)")
void atrasoQuatroHoras() {
    BigDecimal total = calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            4,
            TipoSeguro.SEM_SEGURO,
            false);
    assertEquals(new BigDecimal("240.00"), total);
}

@Test
@DisplayName("Validação de argumentos: Categoria nula lança NullPointerException")
void categoriaNula() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            null,
            NivelCliente.COMUM,
            1,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertThrows(NullPointerException.class, exec);
}

@Test
@DisplayName("Validação de argumentos: NivelCliente nulo lança NullPointerException")
void nivelNulo() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            null,
            1,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertThrows(NullPointerException.class, exec);
}

@Test
@DisplayName("Validação de argumentos: TipoSeguro nulo lança NullPointerException")
void seguroNulo() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            0,
            null,
            false);
    assertThrows(NullPointerException.class, exec);
}

@Test
@DisplayName("Validação de argumentos: Número de diárias <= 0 lança IllegalArgumentException")
void diariasInvalidas() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            0,
            0,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertThrows(IllegalArgumentException.class, exec);
}

@Test
@DisplayName("Validação de argumentos: Quilometragem negativa lança IllegalArgumentException")
void quilometragemNegativa() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            -10,
            0,
            TipoSeguro.SEM_SEGURO,
            false);
    assertThrows(IllegalArgumentException.class, exec);
}

@Test
@DisplayName("Validação de argumentos: Horas de atraso negativas lançam IllegalArgumentException")
void atrasoNegativo() {
    Executable exec = () -> calculadora.calcularCustoLocacao(
            CategoriaVeiculo.ECONOMICO,
            NivelCliente.COMUM,
            1,
            0,
            -5,
            TipoSeguro.SEM_SEGURO,
            false);
    assertThrows(IllegalArgumentException.class, exec);
}
}