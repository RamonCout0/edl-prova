package br.com.edl20262.aplicacoes.treino.l4;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Radio {
    static class Faixa {   // troque os campos conforme o enunciado
        int id; String titulo; int duracao;
        Faixa(int id, String titulo, int duracao) {
            this.id = id; this.titulo = titulo; this.duracao = duracao;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ListaEncadeada<Faixa> l = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split(";");
            l.adicionar(new Faixa(Integer.parseInt(c[0]), c[1], Integer.parseInt(c[2])));
        }
        int id = Integer.parseInt(sc.nextLine().trim());
        Faixa removida = null;
        for (int i = 0; i < l.tamanho(); i++) {
            if (l.obter(i).id == id) { removida = l.remover(i); break; }
        }
        System.out.println(removida == null ? "NÃO ENCONTRADA" : "REMOVIDA " + removida.titulo);
        StringBuilder sb = new StringBuilder("PLAYLIST ");
        int total = 0;
        for (int i = 0; i < l.tamanho(); i++) {
            Faixa f = l.obter(i);
            if (i > 0) sb.append(" -> ");
            sb.append(f.id).append(' ').append(f.titulo);
            total += f.duracao;
        }
        System.out.println(sb);
        System.out.println("DURACAO_TOTAL " + total);
    }
}
