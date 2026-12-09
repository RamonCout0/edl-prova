package br.com.edl20262.aplicacoes.treino.p7;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Desfazer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilhaEncadeada<String> feito = new PilhaEncadeada<>();
        PilhaEncadeada<String> desfeito = new PilhaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("FAZER")) {
                feito.empilhar(c[1]);
                desfeito = new PilhaEncadeada<>(); // ação nova zera o refazer
            } else if (c[0].equals("DESFAZER")) {
                if (feito.estaVazia()) System.out.println("NADA");
                else desfeito.empilhar(feito.desempilhar());
            } else if (c[0].equals("REFAZER")) {
                if (desfeito.estaVazia()) System.out.println("NADA");
                else feito.empilhar(desfeito.desempilhar());
            } else { // ATUAL
                System.out.println(feito.estaVazia() ? "VAZIO" : feito.obterTopo());
            }
        }
    }
}
