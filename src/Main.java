import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Mascota> mascotas = new ArrayList<>();

        int opcion;
        int contadorMascotas = 0;
        int contadorDispositivos = 0;
        int contadorRegistros = 0;

        //MENU CLI DE OPCIONES
        do {
            System.out.println("\n--- Localizadores para Mascotas ---\n");

            System.out.println("1. Registrar Mascota\n");
            System.out.println("2. Activar y Asignar Dispositivo de Rastreo\n");
            System.out.println("3. Registrar Ubicacion a Mascota\n");
            System.out.println("4. Consultar Mascota y Registro de Informacion\n");

            System.out.println("0. Salir\n");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                //Nueva Mascota
                case 1:
                    contadorMascotas++;

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Especie: ");
                    String especie = sc.nextLine();

                    Mascota mascota = new Mascota(contadorMascotas, nombre, especie);

                    mascotas.add(mascota);

                    System.out.println("Mascota registrada con ID: " + mascota.getIdentificadorUnico());
                    break;
                //Crea y Asocia un Nuevo Dispositivo
                case 2:

                    if(mascotas.isEmpty()){
                        System.out.println("No existen mascotas registradas.");
                        break;
                    }

                    System.out.print("Ingrese el ID de la mascota: ");
                    String id = sc.nextLine();

                    Mascota mascotaEncontrada = null;

                    for(Mascota m : mascotas){
                        if(m.getIdentificadorUnico().equals(id)){
                            mascotaEncontrada = m;
                            break;
                        }
                    }

                    if(mascotaEncontrada == null){
                        System.out.println("Mascota no encontrada.");
                    }else{
                        contadorDispositivos++;

                        System.out.print("Iniciales para el localizador: ");
                        String iniciales = sc.nextLine();

                        mascotaEncontrada.localizadorCrearAsignar(contadorDispositivos + iniciales);

                        System.out.println("Dispositivo asignado.");
                    }

                    break;
                case 3:

                    System.out.print("Ingrese el ID de la mascota: ");
                    String idRegistros = sc.nextLine();

                    Mascota mascotaEncontradaRegistros = null;

                    for(Mascota m : mascotas){
                        if(m.getIdentificadorUnico().equals(idRegistros)){
                            mascotaEncontradaRegistros = m;
                            break;
                        }
                    }

                    if(mascotaEncontradaRegistros == null){
                        System.out.println("Mascota no encontrada.");
                        break;
                    }

                    if(mascotaEncontradaRegistros.getDispositivoLocalizador() == null){
                        System.out.println("La mascota no tiene dispositivo asignado.");
                        break;
                    }

                    contadorRegistros++;

                    System.out.print("Ingrese la fecha (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();

                    System.out.print("Ingrese la hora (HH:MM): ");
                    String hora = sc.nextLine();

                    System.out.print("Ingrese la ubicación: ");
                    String ubicacion = sc.nextLine();

                    RegistroUbicacion registro = new RegistroUbicacion(
                            "R" + contadorRegistros,
                            fecha,
                            hora,
                            ubicacion
                    );

                    mascotaEncontradaRegistros
                            .getDispositivoLocalizador()
                            .agregarRegistro(registro);

                    System.out.println("Ubicación registrada correctamente.");

                    break;
                case 4:

                    System.out.print("ID de la mascota: ");
                    String idConsulta = sc.nextLine();

                    for(Mascota m : mascotas){

                        if(m.getIdentificadorUnico().equals(idConsulta)){

                            System.out.println("\n--- Información de Mascota ---");
                            System.out.println("Nombre: " + m.getNombre());
                            System.out.println("Especie: " + m.getEspecie());

                            if(m.getDispositivoLocalizador() == null){
                                System.out.println("No tiene dispositivo asignado.");
                            }else{

                                System.out.println("Dispositivo: " +
                                        m.getDispositivoLocalizador().getCodigoDispositivo());

                                System.out.println("\n--- Ubicaciones registradas ---");

                                if(m.getDispositivoLocalizador().getRegistros().isEmpty()){
                                    System.out.println("No hay ubicaciones registradas.");
                                }else{

                                    for(RegistroUbicacion r :
                                            m.getDispositivoLocalizador().getRegistros()){

                                        System.out.println("ID: " + r.getIdentificador());
                                        System.out.println("Fecha: " + r.getFecha());
                                        System.out.println("Hora: " + r.getHora());
                                        System.out.println("Ubicación: " + r.getUbicacion());
                                        System.out.println("--------------------");
                                    }

                                }

                            }

                        }
                    }

                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
            }

        } while (opcion != 0);
    }
}