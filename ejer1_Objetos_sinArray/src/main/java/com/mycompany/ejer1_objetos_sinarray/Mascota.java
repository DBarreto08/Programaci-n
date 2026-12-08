/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejer1_objetos_sinarray;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author usuario
 */
public class Mascota {
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private float nivelFelicidad;
    private float nivelHambre;
 public Mascota(String nombre, String especie, LocalDate fechaNacimiento, float nivelFelicidad, float nivelHambire) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nivelFelicidad = nivelFelicidad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public float getNivelFelicidad() {
        return nivelFelicidad;
    }
    public void setNivelFelicidad(float nivelFelicidad) {
        this.nivelFelicidad = nivelFelicidad;
    }
    public float getNivelHambre() {
        return nivelHambre;
    }
    public void setNivelHambre(float nivelHambre) {
        this.nivelHambre = nivelHambre;
    }

    @Override
    public String toString() {
        return "Mascota{" + "nombre=" + nombre + ", especie=" + especie + ", fechaNacimiento=" + fechaNacimiento + ", nivelFelicidad=" + nivelFelicidad + ", nivelHambre=" + nivelHambre + '}';
    }

    

   
   
    public static int calcularEdad(LocalDate fechaNacimiento){
        //Calcula la diferencia entre la fecha de hoy y la del nacimiento en días
        LocalDate hoy = LocalDate.now();
        Period edadDias = Period.between(fechaNacimiento, hoy);
        //La convierto en días
        int totalDias = (edadDias.getYears() * 365) + (edadDias.getMonths() * 30) + (edadDias.getDays());
    return totalDias;
    } 
    public static boolean estaContenta(float nivelFelicidad){
        boolean felicidad = true;
         if (nivelFelicidad > 70) {
           felicidad = true;
        }else{
             felicidad = false;
         }
         return felicidad;
    }
    public static boolean necesitaComer (float nivelHambre){
        boolean hambre = true;
         if (nivelHambre > 60) {
           hambre = true;
        }else{
             hambre = false;
         }
         return hambre;
    }
}
