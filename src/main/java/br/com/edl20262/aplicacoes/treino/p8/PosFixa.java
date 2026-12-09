package br.com.edl20262.aplicacoes.treino.p8;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class PosFixa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PilhaEncadeada<Integer> p = new PilhaEncadeada<>();
        for (String t : sc.nextLine().trim().split("\\s+")) {
            if (t.length() == 1 && "+-*/".contains(t)) {
                int b = p.desempilhar(), a = p.desempilhar(); // ordem importa
                switch (t) {
                    case "+": p.empilhar(a + b); break;
                    case "-": p.empilhar(a - b); break;
                    case "*": p.empilhar(a * b); break;
                    default:  p.empilhar(a / b);
                }
            } else {
                p.empilhar(Integer.parseInt(t));
            }
        }
        System.out.println(p.desempilhar());
    }
}
