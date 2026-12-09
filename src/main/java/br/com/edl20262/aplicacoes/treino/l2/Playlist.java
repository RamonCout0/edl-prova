package br.com.edl20262.aplicacoes.treino.l2;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Playlist {
    static int indice(ListaEncadeada<Integer> l, int x) {
        for (int j = 0; j < l.tamanho(); j++)
            if (l.obter(j) == x) return j;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada<Integer> l = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("ADICIONAR")) {
                l.adicionar(Integer.parseInt(c[1]));
            } else if (c[0].equals("INSERIR_DEPOIS")) {
                int p = indice(l, Integer.parseInt(c[1]));
                if (p >= 0) l.adicionar(p + 1, Integer.parseInt(c[2])); // ANTES: p
                System.out.println(p >= 0 ? "INSERIDO" : "NAO_ENCONTRADO");
            } else if (c[0].equals("REMOVER")) {
                int p = indice(l, Integer.parseInt(c[1]));
                if (p >= 0) l.remover(p);
                System.out.println(p >= 0 ? "REMOVIDO" : "NAO_ENCONTRADO");
            } else { // LISTAR
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < l.tamanho(); j++) {
                    if (j > 0) sb.append(' ');
                    sb.append(l.obter(j));
                }
                System.out.println(sb);
            }
        }
    }
}
