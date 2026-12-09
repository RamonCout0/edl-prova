package br.com.edl20262.aplicacoes.treino.f3;

import br.com.edl20262.estruturas.FilaEncadeada;
import java.util.Scanner;

public class Intercalar {
    static FilaEncadeada<String> ler(String linha) {
        FilaEncadeada<String> f = new FilaEncadeada<>();
        for (String s : linha.trim().split("\\s+")) f.enfileirar(s);
        return f;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        FilaEncadeada<String> a = ler(sc.nextLine());
        FilaEncadeada<String> b = ler(sc.nextLine());
        FilaEncadeada<String> r = new FilaEncadeada<>();
        int na = a.tamanho(), nb = b.tamanho();
        for (int i = 0; i < Math.max(na, nb); i++) {
            // tira da frente e devolve no fim: a original fica igual
            if (i < na) { String x = a.desenfileirar(); r.enfileirar(x); a.enfileirar(x); }
            if (i < nb) { String x = b.desenfileirar(); r.enfileirar(x); b.enfileirar(x); }
        }
        StringBuilder sb = new StringBuilder();
        while (!r.estaVazia()) sb.append(r.desenfileirar()).append(' ');
        System.out.println(sb.toString().trim());
    }
}
