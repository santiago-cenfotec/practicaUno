import java.util.ArrayList;

public class DispositivoLocalizador {

    private String codigoDispositivo;
    private boolean estadoDispositivo;
    private ArrayList<RegistroUbicacion> registros;

    public DispositivoLocalizador(String codigoLocalizador) {
        this.codigoDispositivo = codigoLocalizador;
        this.estadoDispositivo = true;
        this.registros = new ArrayList<>();
    }

    //Getters

    public String getCodigoDispositivo() {
        return codigoDispositivo;
    }

    public boolean getEstadoDispositivo() {
        return estadoDispositivo;
    }

    public ArrayList<RegistroUbicacion> getRegistros(){
        return registros;
    }

    //Setters

    public void setCodigoDispositivo(String codigoDispositivo) {
        this.codigoDispositivo = codigoDispositivo;
    }

    public void setEstadoDispositivo(boolean estadoDispositivo) {
        this.estadoDispositivo = estadoDispositivo;
    }

    public void agregarRegistro(RegistroUbicacion registro){
        registros.add(registro);
    }
}
