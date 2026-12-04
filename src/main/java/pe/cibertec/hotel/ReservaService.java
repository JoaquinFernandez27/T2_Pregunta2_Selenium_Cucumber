
package pe.cibertec.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarReserva(String numeroHabitacion,
                                   String nombreCliente,
                                   LocalDate fechaReserva) {

        if (numeroHabitacion == null || numeroHabitacion.isBlank() ||
                nombreCliente == null || nombreCliente.isBlank() ||
                fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!numeroHabitacion.matches("^[123][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }

        if (!nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (fechaReserva == null || !fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }



        return "El registro ha sido exitoso";
    }
}

