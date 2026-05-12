package Main;

import java.util.Scanner;
import java.util.ArrayList;

public class HashMap {
    public static void main(String[] args) {
        java.util.HashMap<String, String> diccionario = new java.util.HashMap<>();

        diccionario.put("gato", "cat");
        diccionario.put("perro", "dog");
        diccionario.put("libro", "book");
        diccionario.put("casa", "house");
        diccionario.put("fantasma", "ghost");
        diccionario.put("manzana", "apple");
        diccionario.put("puerta", "door");
        diccionario.put("bruja", "witch");
        diccionario.put("encantamiento", "enhancement");
        diccionario.put("agua", "water");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("cielo", "sky");
        diccionario.put("tierra", "earth");
        diccionario.put("arbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("espada", "sword");
        diccionario.put("diccionario", "dictionary");
        diccionario.put("madre", "mother");

        ArrayList<String> palabrasEspanol = new ArrayList<>(diccionario.keySet());

        Scanner scanner = new Scanner(System.in);
        int respuestasCorrectas = 0;
        int respuestasIncorrectas = 0;

        System.out.println(" teclee la traducción al inglés de cada una de las siguientes palabras:\n");

        for (int i = 0; i < 20; i++) {
            String palabraActual = palabrasEspanol.get(i);
            System.out.print((i + 1) + ". Traducción de \"" + palabraActual + "\": ");


            String respuestaUsuario = scanner.nextLine().trim().toLowerCase();
            String traduccionCorrecta = diccionario.get(palabraActual);


            if (respuestaUsuario.equals(traduccionCorrecta)) {
                respuestasCorrectas++;
            } else {
                respuestasIncorrectas++;
            }
        }

        System.out.println("Respuestas correctas: " + respuestasCorrectas);
        System.out.println("Respuestas incorrectas: " + respuestasIncorrectas);

        scanner.close();
    }
}