/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejer4_objetos_perfilgammer;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author usuario
 */
public class Perfil {
    private String nombre;
    private String apellidos;
    private String nick;
    private String pais;
    private LocalDate fechaRegistro;
    private int nivel;
    private int partidasJugadas;

    public Perfil(String nombre, String apellidos, String nick, String pais, LocalDate fechaRegistro, int nivel, int partidasJugadas) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nick = nick;
        this.pais = pais;
        this.fechaRegistro = fechaRegistro;
        this.nivel = nivel;
        this.partidasJugadas = partidasJugadas;
    }
    public static String obetenerInciales(String nombre, String apellido){
        String Nombre = nombre;
        char[] letrasNombre = nombre.toCharArray();
        String Apellido = apellido;
        char[] letrasApellido = apellido.toCharArray();
        return letrasNombre[0] + " " + letrasApellido[0] + "";
    }
    public static String generarIdentificador(String nick, LocalDate fechaRegistro, int nivel){
       String Identificador = nick.toUpperCase().substring(0, 3);
       //Convertir un LocalDate a un String con un formato determinado
       LocalDate FECHARegistro = fechaRegistro;
       DateTimeFormatter formato = DateTimeFormatter.ofPattern ("dd/MM/yyyy");
       String FechaRegistro = FECHARegistro.format(formato);
       // Convertir un int a un String
       int NIVEL = nivel;
       String Nivel = String.valueOf(NIVEL);
       return Identificador + " con fecha " + FechaRegistro + " Con un nivel de " + Nivel;
    } 
    public static boolean esVeterano (LocalDate fechaRegistro){
        LocalDate hoy = LocalDate.now();
        Period antiguedad = Period.between(fechaRegistro, hoy);
        int Años = antiguedad.getYears();
        boolean ANTIGUEDAD = true;
        if (Años >= 2){
            ANTIGUEDAD = true;
        }else{
            ANTIGUEDAD = false;
        }return ANTIGUEDAD;
    }
    
}