package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.application.interceptor.MedirTiempo;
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

        System.out.println("Id: " + Thread.currentThread().threadId());

        BigDecimal saldoOrigen = this.cuentaBancariaService.restaMonto(cuentaOrigen, monto);

        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaDestino, monto);

        String mensaje = "Se realizó con éxito la transferencia. " + "Su saldo destino es: " + saldoDestino
                + ". Su saldo origen es: " + saldoOrigen;

        this.mailService.enviarMail("emily@gmail.com", "Transferencia realizada", mensaje);

        this.auditoriaService.guardar("Auditoría de transferencia");

        return mensaje;
    }

    @MedirTiempo
    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        System.out.println("Id: " + Thread.currentThread().threadId());

        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restaMontoPromesa(cuentaOrigen, monto);

        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(resul -> {
            String mensaje = "Se realizó con éxito la transferencia. " + "Su saldo destino es: " + resul.getItem1()
                    + ". Su saldo origen es: " + resul.getItem2();
            System.out.println(mensaje);
            return mensaje;
        }).toString();
        System.out.println("Tiempo de demora: " + Thread.currentThread().getId());
        return "Finalizado";
    }
}