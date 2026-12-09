package br.com.edl20262.aplicacoes.treino.a4;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Consultas {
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

            if (c[0].equals("INSERIR")) { a.inserir(Integer.parseInt(c[1])); continue; }
            int[] v = ordenados(a);
            if (v.length == 0) { System.out.println("VAZIA"); continue; }
            if (c[0].equals("MIN")) System.out.println(v[0]);
            else if (c[0].equals("MAX")) System.out.println(v[v.length - 1]);
            else if (c[0].equals("KESIMO")) {            // k-ésimo MENOR (1..n)
                int k = Integer.parseInt(c[1]);          // maior: v[v.length - k]
                System.out.println(k >= 1 && k <= v.length ? v[k - 1] : "INVALIDO");
            } else if (c[0].equals("INTERVALO")) {       // [lo, hi]
                int lo = Integer.parseInt(c[1]), hi = Integer.parseInt(c[2]);
                StringBuilder sb = new StringBuilder();
                int qtd = 0;
                long soma = 0;
                for (int x : v) if (x >= lo && x <= hi) {
                    sb.append(x).append(' '); qtd++; soma += x;
                }
                System.out.println(qtd == 0 ? "NENHUM" : sb.toString().trim());
                System.out.println("QTD " + qtd + " SOMA " + soma);
            }
        }
    }
}
