package br.com.edl20262.aplicacoes.treino.a2;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Versao {
    // Transforma a árvore em vetor ORDENADO usando só percurso("EM")
    static int[] ordenados(ArvoreBinaria a) {
        String s = a.percurso("EM");
        if (s.equals("VAZIA")) return new int[0];
        String[] t = s.split(" ");
        int[] v = new int[t.length];
        for (int i = 0; i < t.length; i++) v[i] = Integer.parseInt(t[i]);
        return v;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreBinaria a = new ArvoreBinaria();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            int x = Integer.parseInt(c[1]);
            if (c[0].equals("PUBLICAR")) {
                a.inserir(x);
            } else if (c[0].equals("RETIRAR")) {
                a.remover(x);
            } else { // INSTALAR
                Integer r = null;
                for (int v : ordenados(a)) {
                    if (v <= x) r = v;        // PRÓXIMO MAIOR (teto): o 1º com v >= x
                }
                System.out.println(r == null ? "INCOMPATIVEL" : r);
            }
        }
    }
}
