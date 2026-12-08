/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejer4_objetos_perfilgammer;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Ejer4_Objetos_PerfilGammer {
static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Dime ut nombre ");
        String nombre = teclado.nextLine();
        System.out.println("Dime tu apellido para el perfil2 ");
        String apellido = teclado.nextLine();
        System.out.println("Dime tu Nick");
        String nick = teclado.nextLine();
        System.out.println("Dime su fecha de registro: ");
        String fecha = teclado.nextLine();
        LocalDate fechaRegistro = LocalDate.parse(fecha);
        System.out.println("Dime el nivel de tu perfil ");
        int nivel = teclado.nextInt();
//        Perfil perfil1 = new Perfil (nombre, apellido, nick)

        System.out.println("La inicial del perfil 1 son: " + Perfil.obetenerInciales(nombre, apellido));
      
        System.out.println("El indetificador es " + Perfil.generarIdentificador(nick,fechaRegistro, nivel));
        if (Perfil.esVeterano(fechaRegistro)== true) {
            System.out.println("El perfil es veterano");
        }else{
            System.out.println("Le falta tiempo para ser veterano");
        }
    }
}
