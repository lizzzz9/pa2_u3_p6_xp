package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TransferenciaService {
    @Inject
    private TransferenciaRepository transferenciaRepository;

    @Inject
    private CuentaBancariaRepository cuentaBancariaRepository; 

    @Transactional 
    public void realizarTransferencia(Integer idOrigen, Integer idDestino, BigDecimal monto) {

        CuentaBancaria origen = this.cuentaBancariaRepository.buscarPorId(idOrigen);
        CuentaBancaria destino = this.cuentaBancariaRepository.buscarPorId(idDestino);

        if (origen == null || destino == null) {
            throw new RuntimeException("Error: Una de las cuentas no existe(null).");
        }

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Error: Saldo insuficiente en la cuenta de origen.");
        }


        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        Transferencia comprobante = new Transferencia();
        comprobante.setCuentaOrigen(origen);
        comprobante.setCuentaDestino(destino);
        comprobante.setMonto(monto);
        comprobante.setFecha(LocalDateTime.now());

        origen.getTransferenciasEnviadas().add(comprobante);
        destino.getTransferenciasRecibidas().add(comprobante);

        // Guardar todo en la base de datos
        this.cuentaBancariaRepository.actualizar(origen);
        this.cuentaBancariaRepository.actualizar(destino);
        this.transferenciaRepository.registrar(comprobante);
    }
}
