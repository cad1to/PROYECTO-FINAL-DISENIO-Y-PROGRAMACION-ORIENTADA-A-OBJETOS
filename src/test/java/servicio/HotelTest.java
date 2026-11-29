package servicio;

import excepciones.HotelException;
import excepciones.RegistroDuplicadoException;
import excepciones.ReservacionInvalidaException;
import modelo.alojamiento.Habitacion;
import modelo.alojamiento.HabitacionSencilla;
import modelo.personas.Huesped;
import modelo.personas.TipoHuesped;
import modelo.reservas.EstadoReservacion;
import modelo.reservas.Reservacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HotelTest {

    private Hotel hotel;
    private Huesped ana;
    private Habitacion hab101;

    //Antes de cada test, para que los objetos en cada prueba esten limpios
    @BeforeEach
    void setUp() throws HotelException {
        hotel = new Hotel("Hotel Test", "Xalapa");
        ana = new Huesped("H1", "Ana", "Pérez", "2281234567", "ana@mail.com", TipoHuesped.REGULAR);
        hab101 = new HabitacionSencilla(101, 1, 2, 800.0);
        hotel.registrarHuesped(ana);
        hotel.registrarHabitacion(hab101);
    }

    @Test
    void registrarHuesped_valido_quedaEnLaLista() throws HotelException {
        Huesped luis = new Huesped("H2", "Luis", "Gómez", "2287654321", "luis@mail.com", TipoHuesped.VIP);
        hotel.registrarHuesped(luis);
        assertTrue(hotel.listarHuespedes().contains(luis));
    }

    @Test
    void registrarHuesped_idDuplicado_lanzaExcepcion() {
        Huesped otro = new Huesped("H1", "Otro", "Apellido", "2280000000", "otro@mail.com", TipoHuesped.REGULAR);
        assertThrows(RegistroDuplicadoException.class, () -> hotel.registrarHuesped(otro));
    }

    @Test
    void crearReservacion_fechasTraslapadas_lanzaExcepcion() throws HotelException {
        hotel.crearReservacion("H1", List.of(101),
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), 2);

        assertThrows(ReservacionInvalidaException.class, () ->
                hotel.crearReservacion("H1", List.of(101),
                        LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 7), 2));
        assertEquals(1, hotel.listarReservaciones().size());
    }

    @Test
    void crearReservacion_salidaIgualAEntradaSiguiente_esValido() throws HotelException {
        hotel.crearReservacion("H1", List.of(101),
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), 2);

        Reservacion segunda = hotel.crearReservacion("H1", List.of(101),
                LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 8), 2);

        assertEquals(EstadoReservacion.ACTIVA, segunda.getEstado());
        assertEquals(2, hotel.listarReservaciones().size());
    }

    @Test
    void darDeBajaHuesped_cancelaReservacionesActivas() throws HotelException {
        Reservacion reservacion = hotel.crearReservacion("H1", List.of(101),
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), 2);

        hotel.darDeBajaHuesped("H1");
        assertEquals(EstadoReservacion.CANCELADA, reservacion.getEstado());
        assertFalse(hotel.listarHuespedes().contains(ana));
    }
}
