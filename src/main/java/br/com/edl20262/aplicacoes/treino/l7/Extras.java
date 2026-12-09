package br.com.edl20262.aplicacoes.treino.l7;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Extras {
    static void mostrar(ListaEncadeada<Integer> l) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < l.tamanho(); i++) sb.append(l.obter(i)).append(' ');
        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ListaEncadeada<Integer> l = new ListaEncadeada<>();
        for (String s : sc.nextLine().trim().split("\\s+")) l.adicionar(Integer.parseInt(s));
        int x = Integer.parseInt(sc.nextLine().trim());

        // REMOVER TODAS as ocorrências de x (percorrer de trás pra frente)
        for (int i = l.tamanho() - 1; i >= 0; i--)
            if (l.obter(i) == x) l.remover(i);
        mostrar(l);

        // MOVER o último para o início
        if (l.tamanho() > 1) l.adicionar(0, l.remover(l.tamanho() - 1));
        mostrar(l);

        // INVERTER
        for (int i = 1; i < l.tamanho(); i++) l.adicionar(0, l.remover(i));
        mostrar(l);

        // MAIOR e SOMA
        int maior = Integer.MIN_VALUE, soma = 0;
        for (int i = 0; i < l.tamanho(); i++) {
            maior = Math.max(maior, l.obter(i));
            soma += l.obter(i);
        }
        System.out.println(maior + " " + soma);
    }
}
