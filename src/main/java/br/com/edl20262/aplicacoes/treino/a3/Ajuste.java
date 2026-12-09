package br.com.edl20262.aplicacoes.treino.a3;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Ajuste {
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
        while (sc.hasNextLine()) {
            String linha = sc.nextLine().trim();
            if (linha.equals("FIM")) break;
            String[] c = linha.split("\\s+");
            int x = Integer.parseInt(c[1]);
            if (c[0].equals("MODELO")) {
                a.inserir(x);
            } else if (c[0].equals("DESCONTINUAR")) {
                a.remover(x);
            } else { // AJUSTAR
                Integer r = null;
                for (int v : ordenados(a)) {
                    // '<' estrito: no empate fica o menor
                    if (r == null || Math.abs(v - x) < Math.abs(r - x)) r = v;
                }
                System.out.println(r == null ? "SEM_MODELO" : r);
            }
        }
    }
}
