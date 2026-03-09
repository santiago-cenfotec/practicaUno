import java.util.ArrayList;

public class RegistroUbicacion {
    private String identificador;
    private String fecha;
    private String hora;
    private String ubicacion;

    ArrayList<RegistroUbicacion> registros;

    //Constructor por Defecto

    public RegistroUbicacion() {
    }

    //Constructor Completo

    public RegistroUbicacion(String identificador, String fecha, String hora, String ubicacion) {
        this.identificador = identificador;
        this.fecha = fecha;
        this.hora = hora;
        this.ubicacion = ubicacion;
    }

    //Getters

    public String getIdentificador() {
        return identificador;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    //Setters

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
