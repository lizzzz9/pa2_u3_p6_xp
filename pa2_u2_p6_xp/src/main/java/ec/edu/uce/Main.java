package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {


        @Inject
        private TransferenciaService transferenciaService;

        @Inject
        private CuentaBancariaRepository cuentaBancariaRepository;


        @Transactional
        @Override
        public int run(String... args) throws Exception {
        System.out.println("Inicio programa Bancario");

            CuentaBancaria c1 = new CuentaBancaria();
            c1.setNumeroCuenta("11111");
            c1.setTitular("Lizbeth");
            c1.setSaldo(new BigDecimal("500.00"));

            CuentaBancaria c2 = new CuentaBancaria();
            c2.setNumeroCuenta("22222");
            c2.setTitular("Carlos");
            c2.setSaldo(new BigDecimal("100.00"));

            cuentaBancariaRepository.crear(c1);
            cuentaBancariaRepository.crear(c2);

            System.out.println("Cuentas creadas exitosamente.");
            System.out.println("Saldo de " + c1.getTitular() + ": $" + c1.getSaldo());
            System.out.println("Saldo de " + c2.getTitular() + ": $" + c2.getSaldo());

            //Ejecutar una Transferencia
            System.out.println("\n--- Realizando transferencia de $150.00 de Lizbeth a Carlos ---");
            
            // Asumiendo que los IDs generados son 1 y 2
            transferenciaService.realizarTransferencia(c1.getId(), c2.getId(), new BigDecimal("150.00"));

            //Verificar saldos actualizados desde la Base de Datos
            CuentaBancaria c1Actualizada = cuentaBancariaRepository.buscarPorId(c1.getId());
            CuentaBancaria c2Actualizada = cuentaBancariaRepository.buscarPorId(c2.getId());

            System.out.println("SALDOS ACTUALIZADOS");
            System.out.println("Nuevo saldo de " + c1Actualizada.getTitular() + ": $" + c1Actualizada.getSaldo());
            System.out.println("Nuevo saldo de " + c2Actualizada.getTitular() + ": $" + c2Actualizada.getSaldo());


        
            return 0;
        }
    }

}
