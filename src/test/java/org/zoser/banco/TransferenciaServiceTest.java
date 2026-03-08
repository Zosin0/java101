package org.zoser.banco;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class TransferenciaServiceTest {

    @Inject
    TransferenciaService service;

    @BeforeEach
    @Transactional
    void setup() {
        Conta.deleteAll();
        Conta c = new Conta();
        c.numero = "123-4";
        c.cliente = "Zoser Teste";
        c.saldo = 1000.0;
        c.persist();
    }

    @Test
    @DisplayName("Deve realizar PIX com sucesso quando houver saldo")
    void testRealizarPixSucesso() {
        boolean resultado = service.realizarPix("123-4", 500.0);
        
        Assertions.assertTrue(resultado);
        
        Conta c = Conta.buscaPorNumero("123-4");
        Assertions.assertEquals(500.0, c.saldo);
    }

    @Test
    @DisplayName("Não deve realizar PIX quando saldo for insuficiente")
    void testRealizarPixSaldoInsuficiente() {
        boolean resultado = service.realizarPix("123-4", 2000.0);
        
        Assertions.assertFalse(resultado);
        
        Conta c = Conta.buscaPorNumero("123-4");
        Assertions.assertEquals(1000.0, c.saldo);
    }

    @Test
    @DisplayName("Não deve permitir PIX com valor negativo")
    void testRealizarPixValorNegativo() {
        boolean resultado = service.realizarPix("123-4", -10.0);
        
        Assertions.assertFalse(resultado);
    }
}