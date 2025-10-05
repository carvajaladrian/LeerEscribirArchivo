/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompan.leerescribirarchivo;
import java.io.*;
/**
 *
 * @author DELL
 */
public class LeerEscribirArchivo {

    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "mis_notas.txt";

        // Escritura del archivo
        try (
            FileWriter archivo = new FileWriter(nombreArchivo);
            PrintWriter escritor = new PrintWriter(archivo);
        ) {
            escritor.println("La innovacion tecnologica ha reducido drasticamente el costo de la computacion,");
            escritor.println("haciendo posible que un gran numero de consumidores posean nuevas y potentes tecnologias.");
            escritor.println("Autor: Sundar Pichai.");
            
            System.out.println("Archivo creado y notas escritas correctamente.");

        } catch (IOException e) {
            System.out.println("Ocurrio un error al escribir en el archivo: " + e.getMessage());
        }

        // Leer el archivo
        try (
            FileReader lectorArchivo = new FileReader(nombreArchivo);
            BufferedReader lector = new BufferedReader(lectorArchivo);
        ) {
            String linea;

            System.out.println("\n Contenido del archivo:");
            while ((linea = lector.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

        } catch (IOException e) {
            System.out.println("Ocurrio un error al leer el archivo: " + e.getMessage());
        }
    }
}
