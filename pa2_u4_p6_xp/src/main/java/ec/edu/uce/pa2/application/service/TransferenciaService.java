package ec.edu.uce.pa2.application.service;

import java.math.BigDecimal;

import ec.edu.uce.pa2.domain.repository.MedirTiempo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {
    @Inject
    private CuentaBancariaService cuentaBancariaService;
    @Inject
    private MailService mailService;
    @Inject
    private AuditoriaService auditoriaService;

    @MedirTiempo
    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        System.out.println("ID:" + Thread.currentThread().threadId());
        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restarMonto(cuentaDestino, monto);
        this.mailService.enviarMail("xlpulupa@uce", "asunto", "mensaje");
        this.auditoriaService.guardar("Auditoria");
        String mensaje = " Se realizo con exito, su transferencia, su saldo destino es" + saldoDestino
                + "su saldo origen es:" + saldoOrigen;
        return mensaje;

    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        System.out.println("ID:" + Thread.currentThread().threadId());
        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregarMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restarMontoPromesa(cuentaDestino, monto);
        this.mailService.enviarMail("xlpulupa@uce", "asunto", "mensaje");
        this.auditoriaService.guardar("Auditoria");
        // aqui ya llamamos a esa promesa
        
        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(result -> {

            String mensaje = " Se realizo con exito, su transferencia, su saldo destino es" + result.getItem1()
                    + "su saldo origen es:" + result.getItem2();
                    return mensaje;
        }).toString();

        System.out.println("Tiempo demora");
        return "Finalizado";

    }
}