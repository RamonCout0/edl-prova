package br.com.edl20262.aplicacoes.treino.p1;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Caixas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PilhaEncadeada<Integer> p = new PilhaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("ENTRAR")) {
                p.empilhar(Integer.parseInt(c[1]));
            } else if (p.estaVazia()) {
                System.out.println("VAZIA");
            } else if (c[0].equals("SAIR")) {
                System.out.println(p.desempilhar());
            } else { // TOPO
                System.out.println(p.obterTopo());
            }
        }
    }
}
