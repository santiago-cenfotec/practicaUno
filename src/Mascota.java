public class Mascota {

    private String identificadorUnico;
    private String nombre;
    private String especie;
    private boolean estado;
    private DispositivoLocalizador dispositivoLocalizador;

    //Constructor Completo

    public Mascota(int contadorMascotas, String nombre, String especie) {

        this.identificadorUnico = "M" + contadorMascotas;
        this.nombre = nombre;
        this.especie = especie;
        this.estado = true;
        this.dispositivoLocalizador = null;

    }

    //Getters

    public String getIdentificadorUnico() {
        return identificadorUnico;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public boolean getEstado() {
        return estado;
    }

    public DispositivoLocalizador getDispositivoLocalizador() {
        return dispositivoLocalizador;
    }

    //Setters

    public void setIdentificadorUnico(String identificadorUnico) {
        this.identificadorUnico = identificadorUnico;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    //Crea en Mascota el Localizador y lo Asigna de una vez a la misma
    public void localizadorCrearAsignar(String codigoLocalizador){
        this.dispositivoLocalizador = new DispositivoLocalizador(codigoLocalizador);
    }
}
