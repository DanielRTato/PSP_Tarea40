package org.example;

import java.io.FileWriter;
import java.security.Key;

public class CifradorAESSimple {

    public static void main(String[] args) {

        String password = "claveSecreta1234";
        String mensajeOriginal = "dsf.";
        String nombreFichero = "fichero.txt";

        try {
            // 1. Generar la clave
            Key clave = AESSimpleManager.obtenerClave(password);
            System.out.println("Clave generada correctamente.");

            // 2. Cifrar el texto
            String textoCifrado = AESSimpleManager.cifrar(mensajeOriginal, clave);
            System.out.println("Texto: " + mensajeOriginal);
            System.out.println("Texto Cifrado: " + textoCifrado);

            // 3. Almacenar en fichero
            FileWriter writer = new FileWriter(nombreFichero);
            writer.write(textoCifrado);
            writer.close();

            System.out.println("Fichero '" + nombreFichero + "' creado.");

        } catch (Exception e) {
            System.out.println("Error durante el cifrado: " + e.getMessage());
        }
    }
}
