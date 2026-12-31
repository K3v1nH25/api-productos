package ec.edu.uce;

import java.net.InetAddress;

public class ApiResponse<T> {
    public String instancia;
    public T datos;

    public ApiResponse(T datos) {
        this.datos = datos;
        try {
            InetAddress local = InetAddress.getLocalHost();
            this.instancia = local.getHostName() + " (" + local.getHostAddress() + ")";
        } catch (Exception e) {
            this.instancia = "desconocida";
        }
    }
}