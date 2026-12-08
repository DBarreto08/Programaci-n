/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejer1_objetos_sinarray;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Ejer1_Objetos_sinArray {
static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Dime el nombre de la mascota1 porfavor");
        String nombre = teclado.nextLine();
        System.out.println("Dime la especie de la mascota1 porfavor");
        String especie = teclado.nextLine();
        System.out.println("Dime la fecha de nacimiento (AAAA-MM-DD):");
        String fecha = teclado.nextLine();
        LocalDate fechaNacimiento = LocalDate.parse(fecha);
        System.out.println("Dime el nivel de felicidad de la mascota1");
        float nivelFelicidad = teclado.nextFloat();
        System.out.println("Dime el nivel de hambre de la mascota1: ");
        float nivelHambre = teclado.nextFloat();
        Mascota mascota1 = new Mascota (nombre, especie, fechaNacimiento, nivelFelicidad, nivelHambre );
        System.out.println(mascota1);
        System.out.println("Lleva " + Mascota.calcularEdad(fechaNacimiento) + " días de vida");
        if (Mascota.estaContenta(nivelFelicidad)== true) {
            System.out.println("La mascota está contenta");
        }else{System.out.println("La mascota no está contenta");}
        if (Mascota.estaContenta(nivelHambre)== true) {
            System.out.println("La mascota necestia comer");
        }else{System.out.println("La mascota está llena");}
        
        
    }
}
