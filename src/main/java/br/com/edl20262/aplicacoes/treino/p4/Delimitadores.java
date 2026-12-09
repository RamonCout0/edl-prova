package br.com.edl20262.aplicacoes.treino.p4;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Delimitadores {
    static boolean valido(String s) {
        PilhaEncadeada<Character> p = new PilhaEncadeada<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                p.empilhar(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (p.estaVazia()) return false;
                char a = p.desempilhar();
                if ((c == ')' && a != '(') || (c == ']' && a != '[')
                        || (c == '}' && a != '{')) return false;
            }
        }
        return p.estaVazia();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            if (linha.isEmpty()) break;
            System.out.println(valido(linha) ? "VALIDA" : "INVALIDA");
        }
    }
}
