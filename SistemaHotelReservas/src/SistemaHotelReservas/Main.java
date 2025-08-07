/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemaHotelReservas;

import javax.swing.JOptionPane;

public class Main {

    static String[] opcionesMenu = {
            "Modificar habitaciones",
            "Resumen de habitaciones",
            "Previsualizar habitaciones",
            "Salir"
    };

    public static void main(String[] args) {
        SistemaHotelReservas hotel = new SistemaHotelReservas();

        int opcion = -1;

        do {
            String menuTexto = "Seleccione una opcion:\n";
            for (int i = 0; i < opcionesMenu.length; i++) {
                menuTexto += (i + 1) + ". " + opcionesMenu[i] + "\n";
            }
            String input = JOptionPane.showInputDialog(null, menuTexto, "Sistema de Reservas de Hotel", JOptionPane.QUESTION_MESSAGE);
            if (input == null) break;

            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un numero valido.");
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1:
                    modificarHabitacion(hotel);
                    break;
                case 2:
                    mostrarResumenHotel(hotel);
                    break;
                case 3:
                    mostrarTodasLasHabitaciones(hotel);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Sistema cerrado");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no existe, intente de nuevo");
                    break;
            }
        } while (opcion != 4);
    }

    public static void modificarHabitacion(SistemaHotelReservas hotel) {
        String numeroStr = JOptionPane.showInputDialog("Ingrese el numero de la habitacion a modificar:");
        if (numeroStr == null) return;
        int numero;
        try {
            numero = Integer.parseInt(numeroStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Numero invalido.");
            return;
        }

        Habitacion habitacion = null;
        for (int i = 0; i < SistemaHotelReservas.PISOS; i++) {
            for (int j = 0; j < SistemaHotelReservas.HABITACIONES_POR_PISO; j++) {
                Habitacion h = hotel.habitaciones[i][j];
                if (h != null && h.getNumero() == numero) {
                    habitacion = h;
                    break;
                }
            }
            if (habitacion != null) break;
        }

        if (habitacion == null) {
            JOptionPane.showMessageDialog(null, "Habitacion no encontrada.");
            return;
        }

        JOptionPane.showMessageDialog(null, "Datos actuales:\n" + habitacion.getInformacion());

        String estados[] = {"LIBRE", "OCUPADA", "SUCIA"};
        String estadoTexto = "Seleccione el nuevo estado:\n";
        for (int i = 0; i < estados.length; i++) {
            estadoTexto += (i + 1) + ". " + estados[i] + "\n";
        }
        String estadoInput = JOptionPane.showInputDialog(estadoTexto);
        if (estadoInput != null) {
            try {
                int estadoSeleccionado = Integer.parseInt(estadoInput);
                if (estadoSeleccionado >= 1 && estadoSeleccionado <= estados.length) {
                    habitacion.setEstado(estados[estadoSeleccionado - 1]);
                } else {
                    JOptionPane.showMessageDialog(null, "Opcion de estado invalida. No se cambio el estado.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada invalida para estado.");
            }
        }

        String tipos[] = {"SIMPLE", "DOBLE"};
        String tipoTexto = "Seleccione el nuevo tipo:\n";
        for (int i = 0; i < tipos.length; i++) {
            tipoTexto += (i + 1) + ". " + tipos[i] + "\n";
        }
        String tipoInput = JOptionPane.showInputDialog(tipoTexto);
        if (tipoInput != null) {
            try {
                int tipoSeleccionado = Integer.parseInt(tipoInput);
                if (tipoSeleccionado >= 1 && tipoSeleccionado <= tipos.length) {
                    habitacion.setTipo(tipos[tipoSeleccionado - 1]);
                } else {
                    JOptionPane.showMessageDialog(null, "Opcion de tipo invalida. No se cambio el tipo.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada invalida para tipo.");
            }
        }

        String precioStr = JOptionPane.showInputDialog("Ingrese el nuevo precio por noche:", habitacion.getPrecioPorNoche());
        if (precioStr != null) {
            try {
                double nuevoPrecio = Double.parseDouble(precioStr);
                habitacion.setPrecioPorNoche(nuevoPrecio);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Precio invalido. No se realizaron cambios en el precio.");
            }
        }

        JOptionPane.showMessageDialog(null, "Habitacion actualizada:\n" + habitacion.getInformacion());
    }

    public static void mostrarTodasLasHabitaciones(SistemaHotelReservas sistemaHotelReservas) {
        String resumenDeHabitraciones = "               ";
        for (int col = 0; col < SistemaHotelReservas.HABITACIONES_POR_PISO; col++) {
            resumenDeHabitraciones += "| Habitacion " + (col + 1) + "                         ";
        }
        resumenDeHabitraciones += "\n";

        int totalLength = 15 + (SistemaHotelReservas.HABITACIONES_POR_PISO * 35);
        for (int i = 0; i < totalLength; i++) {
            resumenDeHabitraciones += "-";
        }
        resumenDeHabitraciones += "\n";

        for (int piso = SistemaHotelReservas.PISOS - 1; piso >= 0; piso--) {
            resumenDeHabitraciones += "Piso " + (piso + 1);
            if ((piso + 1) < 10) {
                resumenDeHabitraciones += "      ";
            } else {
                resumenDeHabitraciones += "     ";
            }

            for (int col = 0; col < SistemaHotelReservas.HABITACIONES_POR_PISO; col++) {
                Habitacion h = sistemaHotelReservas.habitaciones[piso][col];
                if (h != null) {
                    String celda = "#" + h.getNumero() + " " + h.getEstado() + " " + h.getTipo() + " " + h.getPrecioPorNoche() + "$";
                    while (celda.length() < 30) {
                        celda += " ";
                    }
                    resumenDeHabitraciones += "| " + celda;
                } else {
                    resumenDeHabitraciones += "| N/A                          ";
                }
            }
            resumenDeHabitraciones += "\n";
        }

        JOptionPane.showMessageDialog(null, resumenDeHabitraciones, "Matriz de Habitaciones", JOptionPane.INFORMATION_MESSAGE);
    }


    public static void mostrarResumenHotel(SistemaHotelReservas hotel) {
        double contadorLibres = 0;
        double contadorOcupadas = 0;
        double contadorSucias = 0;
        double totalGanancias = 0.0;

        for (int i = 0; i < SistemaHotelReservas.PISOS; i++) {
            for (int j = 0; j < SistemaHotelReservas.HABITACIONES_POR_PISO; j++) {
                Habitacion habitacionActual = hotel.habitaciones[i][j];
                if (habitacionActual != null) {

                    if (habitacionActual.getEstado().equals("LIBRE")) {

                        contadorLibres++;
                    } else if (habitacionActual.getEstado().equals("OCUPADA")) {

                        contadorOcupadas++;
                        totalGanancias += habitacionActual.getPrecioPorNoche();
                    } else {
                        contadorSucias++;
                    }
                }
            }
        }

        String resumen = "Resumen del Hotel:\n";
        resumen +=   "Habitaciones Libres: " + contadorLibres + " de " + hotel.getTotalHabitaciones() + " (" + (contadorLibres * 100) / hotel.getTotalHabitaciones() + "%)\n";
        resumen +=  "Habitaciones Ocupadas: " + contadorOcupadas + " de " + hotel.getTotalHabitaciones() + " (" + (contadorOcupadas * 100) / hotel.getTotalHabitaciones() + "%)\n";
        resumen +=   "Habitaciones Sucias: " + contadorSucias + " de " + hotel.getTotalHabitaciones() + " (" + (contadorSucias * 100) / hotel.getTotalHabitaciones() + "%)\n";
        resumen +=   "Ganancia Actual: $" + totalGanancias;

        JOptionPane.showMessageDialog(null, resumen);
    }
}