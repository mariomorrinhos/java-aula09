/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.pilhainvertida;

import java.util.Stack;


/**
 *
 * @author Mario Henrique
 */
public class PilhaInvertida {
    
    // Função que inverte as letras de uma palavra usando pilha
    public static String inverterPalavra(String palavra) {
        Stack<Character> pilha = new Stack<>();
        StringBuilder invertida = new StringBuilder();

        // Coloca cada letra na pilha
        for (char c : palavra.toCharArray()) {
            pilha.push(c);
        }

        // Retira da pilha (ordem invertida)
        while (!pilha.isEmpty()) {
            invertida.append(pilha.pop());
        }

        return invertida.toString();
    }

    // Função principal que inverte todas as palavras da frase
    public static String inverterFrase(String frase) {
        String[] palavras = frase.split(" ");
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < palavras.length; i++) {
            resultado.append(inverterPalavra(palavras[i]));
            if (i < palavras.length - 1) {
                resultado.append(" ");
            }
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        String exemplo1 = "UM CIENTISTA DA COMPUTACAO E UM TECNOLOGO EM SISTEMAS PARA INTERNET DEVEM RESOLVER OS PROBLEMAS LOGICAMENTE";
        String exemplo2 = "ESARF :ATERCES ODALERAHCAB ME AICNEIC AD OACATUPMOC E O OGOLONCET ME SAMETSIS ARAP TENRETNI OD FI ONAIOG SUPMAC SOHNIRROM OAS SO SEROHLEM SOSRUC ED OACATUPMOC OD ODATSE ED .SAIOG";

        System.out.println("Exemplo 1:");
        System.out.println(exemplo1);
        System.out.println(inverterFrase(exemplo1));

        System.out.println("\nExemplo 2:");
        System.out.println(exemplo2);
        System.out.println(inverterFrase(exemplo2));
}
}