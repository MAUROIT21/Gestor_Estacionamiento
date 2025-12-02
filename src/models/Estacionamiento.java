
package models;

import exceptions.VehiculoDuplicadoException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import utils.ServicioCSV;


public class Estacionamiento {
       private List<Vehiculo> vehiculos = new ArrayList<>();

    public void agregarVehiculo(Vehiculo v) throws VehiculoDuplicadoException {
        if (vehiculos.contains(v)) {
            throw new VehiculoDuplicadoException("El vehículo ya está registrado");
        }
        vehiculos.add(v);
    }

    public void eliminarVehiculo(Vehiculo v) {
        vehiculos.remove(v);
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }


}
