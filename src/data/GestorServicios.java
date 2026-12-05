package data;
import model.*;
import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    private List<ServicioTuristico> listaServicios;

    public GestorServicios() {
        this.listaServicios = new ArrayList<>();
        cargarServiciosIniciales();
    }

    private void cargarServiciosIniciales(){

        // 1. Ruta Gastronomica
        listaServicios.add( new RutaGastronomica
                ("Los Placeres del Sur",2.0,4));

        // 2. PaseoLacustre
        listaServicios.add(new PaseoLacustre
                ("Lago Sal si puedes", 3.0, "Velero"));

        // 3. ExcursionCultural
        listaServicios.add(new ExcursionCultural
                ("Peor es Nada", 5.0, "Plaza Historica de Chimbarongo"));

        // 4. RutaGastronomica
        listaServicios.add(new RutaGastronomica
                ("Los Manjares de Puntapeuco", 3.0, 5));

        // 5. PaseoLacustre
        listaServicios.add(new PaseoLacustre
                ("Rio Cariño Botado ", 1.5, "Bote 3/4"));

        // 6. Excursion Cultural
        listaServicios.add(new ExcursionCultural
                ("La Calor",4.0,"Cementerio Emblemattico de San Clemente"));

    }

    public List<ServicioTuristico> getListaServicios() {
        return listaServicios;
    }

    public void mostrarTodosLosServicios() {
        System.out.println("\n--LLANQUIHUE TOUR - LISTA DE SERVCIOS--\n");
        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }
    }
}