package com.generation.palindromo;

import java.text.Normalizer;
import java.util.Scanner;

public class Palindromo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma palavra ou frase: ");
        String texto = scanner.nextLine();

        // 🔹 Remover acentos (ex.: "ônibus" → "onibus")
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");

        // 🔹 Remover pontuação e símbolos (mantém somente letras e números)
        texto = texto.replaceAll("[^a-zA-Z0-9\\s]", "");

        // 1️⃣ Tratamento básico: remover espaços e transformar em minúsculo
        String textoLimpo = texto.replaceAll("\\s+", "").toLowerCase();

        // 2️⃣ Caso extremo: texto vazio após limpar
        if (textoLimpo.isEmpty()) {
            System.out.println("Entrada inválida: digite pelo menos uma letra.");
            scanner.close();
            return;
        }

        // 3️⃣ Caso extremo: apenas um caractere
        if (textoLimpo.length() == 1) {
            System.out.println("É palíndromo! (uma letra sempre é um palíndromo)");
            scanner.close();
            return;
        }

        // 4️⃣ Invertendo a string manualmente
        String invertida = "";
        for (int i = textoLimpo.length() - 1; i >= 0; i--) {
            invertida += textoLimpo.charAt(i);
        }

        // 5️⃣ Comparação final
        if (textoLimpo.equals(invertida)) {
            System.out.println("É palíndromo!");
        } else {
            System.out.println("Não é palíndromo.");
        }

        scanner.close();
    }
}