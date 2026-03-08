package org.zoser.banco;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TransferenciaService{

    @Transactional
    public boolean realizarPix(String numConta, double valor) {
        Conta conta = Conta.buscaPorNumero(numConta);

        if (conta != null && conta.saldo >= valor && valor > 0) {
            conta.saldo -= valor;
            return true;
        }
        return false;
    }
}