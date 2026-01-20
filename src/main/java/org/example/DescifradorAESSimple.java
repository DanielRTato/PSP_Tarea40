package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.Key;
import javax.crypto.SecretKey;

public class DescifradorAESSimple {
    public static void main(String[] args) {
        String password = "claveSecreta1234";
        String nombreFichero = "fichero.txt";

        try {

            String contenidoCifrado = new String(Files.readAllBytes(Paths.get(nombreFichero)));
            System.out.println("Leído: " + contenidoCifrado);

            Key clave = AESSimpleManager.obtenerClave(password);

            String mensajeDescifrado = AESSimpleManager.descifrar(contenidoCifrado, clave);

            System.out.println("Mensaje descifrado: " + mensajeDescifrado);

        } catch (Exception e) {
            System.out.println("No se pudo descifrar: " + e.getMessage());
        }
    }
}