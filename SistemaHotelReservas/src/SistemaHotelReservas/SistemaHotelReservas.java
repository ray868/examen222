/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemaHotelReservas;

import javax.swing.JOptionPane;

/**
 *
 */
public class SistemaHotelReservas {
      public static final int PISOS = 4;
    public static final int HABITACIONES_POR_PISO = 4;

    public Habitacion[][] habitaciones = new Habitacion[PISOS][HABITACIONES_POR_PISO];

    private int totalHabitaciones;

    SistemaHotelReservas() {
        
        habitaciones[0][0] = new Habitacion(101, "SIMPLE", 50.0, "LIBRE");
        habitaciones[0][1] = new Habitacion(102, "DOBLE", 60.0, "LIBRE");
        habitaciones[0][2] = new Habitacion(103, "SIMPLE", 40.0, "LIBRE");
        habitaciones[0][3] = new Habitacion(104, "DOBLE", 40.0, "LIBRE");
        
        habitaciones[1][0] = new Habitacion(201, "SIMPLE", 40.0, "LIBRE");
        habitaciones[1][1] = new Habitacion(202, "DOBLE", 40.0, "LIBRE");
        habitaciones[1][2] = new Habitacion(203, "SIMPLE", 40.0, "LIBRE");
        habitaciones[1][3] = new Habitacion(204, "DOBLE", 40.0, "LIBRE");
        
        habitaciones[2][0] = new Habitacion(301, "DOBLE", 50.0, "SUCIA");
        habitaciones[2][1] = new Habitacion(302, "DOBLE", 60.0, "LIBRE");
        habitaciones[2][2] = new Habitacion(303, "SIMPLE", 40.0, "LIBRE");
        habitaciones[2][3] = new Habitacion(304, "DOBLE", 30.0, "LIBRE");
        
        habitaciones[3][0] = new Habitacion(401, "SIMPLE", 50.0, "LIBRE");
        habitaciones[3][1] = new Habitacion(402, "DOBLE", 60.0, "LIBRE");
        habitaciones[3][2] = new Habitacion(403, "SIMPLE", 40.0, "LIBRE");
        habitaciones[3][3] = new Habitacion(404, "DOBLE", 40.0, "LIBRE");


        totalHabitaciones = PISOS * HABITACIONES_POR_PISO;
    }

    public int getTotalHabitaciones() {
        return totalHabitaciones;
    }

    public void setTotalHabitaciones(int totalHabitaciones) {
        this.totalHabitaciones = totalHabitaciones;
    }
    
}
