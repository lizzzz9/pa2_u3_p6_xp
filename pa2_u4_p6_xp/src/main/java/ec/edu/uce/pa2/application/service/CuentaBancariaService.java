package ec.edu.uce.pa2.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto) {
        System.out.println("ID:" + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo;
    }

    public BigDecimal restarMonto(String numeroCuenta, BigDecimal monto) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    public Uni<BigDecimal> agregarMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto));
    }

    public Uni<BigDecimal> restarMontoPromesa(String numeroCuenta, BigDecimal monto) {
        return Uni.createFrom().item(() -> {
            // todo lo que me demora en ejecutar
            return this.restarMonto(numeroCuenta, monto);
        });
    }

}
