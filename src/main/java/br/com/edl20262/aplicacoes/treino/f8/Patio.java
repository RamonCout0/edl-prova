package br.com.edl20262.aplicacoes.treino.f8;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Patio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada<String> d = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("ENTRA_LESTE")) {
                d.adicionar(c[1]);
            } else if (c[0].equals("ENTRA_OESTE")) {
                d.adicionar(0, c[1]);
            } else if (d.tamanho() == 0) {
                System.out.println("VAZIO");
            } else if (c[0].equals("SAI_LESTE")) {
                System.out.println(d.remover(d.tamanho() - 1));
            } else { // SAI_OESTE
                System.out.println(d.remover(0));
            }
        }
        StringBuilder sb = new StringBuilder("PATIO");
        for (int i = 0; i < d.tamanho(); i++) sb.append(' ').append(d.obter(i));
        System.out.println(sb);
    }
}
