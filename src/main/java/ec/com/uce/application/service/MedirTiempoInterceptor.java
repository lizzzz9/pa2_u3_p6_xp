package ec.com.uce.application.service;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo // vincula la clase con la declaracion
@Interceptor
public class MedirTiempoInterceptor {
    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();

        long inicio = System.currentTimeMillis();
        System.out.println("Iniciando metodo :" + nombreMetodo);

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido " + tiempoTranscurrido + " s");
        return resultado;
    }

}
