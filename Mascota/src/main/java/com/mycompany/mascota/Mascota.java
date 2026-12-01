/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mascota;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Mascota {
static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
       ObjetosMascota mascota1 = new ObjetosMascota();
       String[] nombre = new String[5];
        for (int posicion = 0; posicion < nombre.length; posicion++) {
            System.out.println("Dime como se llama la mascota ");
            nombre[posicion] = teclado.nextLine();
        }
        String[] especie = new String [5];
        for (int posicion = 0; posicion < especie.length; posicion++) {
            System.out.println("Dime de que especie es la mascota ");
            especie[posicion] = teclado.nextLine();
        }
        
        System.out.println("Hola como estas ");
        
        
    }
}
