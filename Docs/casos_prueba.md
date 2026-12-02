# Casos de prueba

Las pruebas son automatizadas con **JUnit 5** y se encuentran en [`src/test/java/servicio/HotelTest.java`](../src/test/java/servicio/HotelTest.java). Verifican la lógica de negocio de la clase `Hotel`.

## Escenario base

Antes de cada prueba, el método `setUp()` (`@BeforeEach`) crea un hotel nuevo, de modo que ninguna prueba depende del resultado de otra:

| Dato | Valor |
|---|---|
| Hotel | `Hotel Test`, Xalapa |
| Huésped | `H1`, Ana Pérez, tipo `REGULAR` |
| Habitación | `101`, `HabitacionSencilla`, piso 1, capacidad 2, tarifa base 800.0 |

## Casos

| ID | Método de prueba | Qué verifica | Resultado esperado | Requisito / regla |
|---|---|---|---|---|
| CP-01 | `registrarHuesped_valido_quedaEnLaLista` | Registrar un huésped nuevo (`H2`, Luis Gómez, VIP) | El huésped aparece en `listarHuespedes()` | RF-01 |
| CP-02 | `registrarHuesped_idDuplicado_lanzaExcepcion` | Registrar un huésped con un id que ya existe (`H1`) | Se lanza `RegistroDuplicadoException` | RF-01, RN-51 |
| CP-03 | `crearReservacion_fechasTraslapadas_lanzaExcepcion` | Reservar la habitación 101 del 3 al 7 de diciembre, cuando ya está reservada del 1 al 5 | Se lanza `ReservacionInvalidaException` y solo queda 1 reservación | RF-05, RN-02 |
| CP-04 | `crearReservacion_salidaIgualAEntradaSiguiente_esValido` | Reservar la habitación 101 del 5 al 8 de diciembre, cuando la anterior termina el día 5 | La segunda reservación se crea en estado `ACTIVA` y hay 2 reservaciones | RF-05, RN-02 |
| CP-05 | `darDeBajaHuesped_cancelaReservacionesActivas` | Dar de baja a un huésped que tiene una reservación `ACTIVA` | La reservación pasa a `CANCELADA` y el huésped ya no aparece en `listarHuespedes()` | RF-08, RF-10 |

## Ejecución

En IntelliJ IDEA, abre `HotelTest.java` y presiona el botón **Run** junto a la clase. También se pueden ejecutar con Maven desde la raíz del proyecto:

```
mvn test
```
