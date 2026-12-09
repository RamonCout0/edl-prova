package br.com.edl20262.aplicacoes.treino.f1;

import br.com.edl20262.estruturas.FilaEncadeada;
import java.util.Scanner;

public class Clinica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaEncadeada<String> f = new FilaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("CHEGOU")) {
                f.enfileirar(c[1]);
            } else if (f.estaVazia()) {
                System.out.println("VAZIA");
            } else if (c[0].equals("ATENDER")) {
                System.out.println(f.desenfileirar());
            } else { // PROXIMO
                System.out.println(f.obterPrimeiro());
            }
        }
    }
}
