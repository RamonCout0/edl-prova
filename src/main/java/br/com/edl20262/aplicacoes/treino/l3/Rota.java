package br.com.edl20262.aplicacoes.treino.l3;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Rota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ListaEncadeada<String> r = new ListaEncadeada<>();
        for (String s : sc.nextLine().trim().split(";")) r.adicionar(s);
        String[] e = sc.nextLine().trim().split(";"); // existente;nova
        boolean ok = false;
        for (int i = 0; i < r.tamanho() && !ok; i++) {
            if (r.obter(i).equals(e[0])) {
                r.adicionar(i + 1, e[1]);
                ok = true;
            }
        }
        System.out.println("INSERIDA " + ok);
        StringBuilder sb = new StringBuilder("ROTA ");
        for (int i = 0; i < r.tamanho(); i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(r.obter(i));
        }
        System.out.println(sb);
        System.out.println("INICIO " + r.obter(0));
        System.out.println("FIM " + r.obter(r.tamanho() - 1));
    }
}
