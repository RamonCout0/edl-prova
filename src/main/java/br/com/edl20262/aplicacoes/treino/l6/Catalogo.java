package br.com.edl20262.aplicacoes.treino.l6;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Catalogo {
    static class Livro {
        int cod; String titulo;
        Livro(int cod, String titulo) { this.cod = cod; this.titulo = titulo; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada<Livro> l = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            int cod = Integer.parseInt(c[1]);
            String titulo = c[2];   // título com espaços: use split("\\s+", 3)
            int p = 0;
            while (p < l.tamanho() && l.obter(p).cod < cod) p++;  // decrescente: >
            if (p == l.tamanho() || l.obter(p).cod != cod)
                l.adicionar(p, new Livro(cod, titulo));
        }
        StringBuilder sb = new StringBuilder("CATALOGO ");
        for (int j = 0; j < l.tamanho(); j++) {
            if (j > 0) sb.append(" -> ");
            sb.append(l.obter(j).cod).append(' ').append(l.obter(j).titulo);
        }
        System.out.println(sb);
    }
}
