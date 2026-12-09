package br.com.edl20262.aplicacoes.treino.p9;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Converter {
    static int prio(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        return 0; // '('
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PilhaEncadeada<Character> op = new PilhaEncadeada<>();
        StringBuilder out = new StringBuilder();
        for (char c : sc.nextLine().replace(" ", "").toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                op.empilhar(c);
            } else if (c == ')') {
                while (op.obterTopo() != '(') out.append(op.desempilhar());
                op.desempilhar();
            } else {
                while (!op.estaVazia() && prio(op.obterTopo()) >= prio(c))
                    out.append(op.desempilhar());
                op.empilhar(c);
            }
        }
        while (!op.estaVazia()) out.append(op.desempilhar());
        System.out.println(out);
    }
}
