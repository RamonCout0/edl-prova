package br.com.edl20262.aplicacoes.treino.f5;

import br.com.edl20262.estruturas.FilaEncadeada;
import java.util.Scanner;

public class Rodizio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ini = sc.nextLine().trim().split("\\s+"); // N QUANTUM
        int n = Integer.parseInt(ini[0]), q = Integer.parseInt(ini[1]);
        FilaEncadeada<String> nomes = new FilaEncadeada<>();
        FilaEncadeada<Integer> resto = new FilaEncadeada<>(); // anda junto
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            nomes.enfileirar(c[0]);
            resto.enfileirar(Integer.parseInt(c[1]));
        }
        int tempo = 0;
        while (!nomes.estaVazia()) {
            String nome = nomes.desenfileirar();
            int r = resto.desenfileirar();
            int usa = Math.min(q, r);
            tempo += usa;
            if (r > usa) { nomes.enfileirar(nome); resto.enfileirar(r - usa); }
            else System.out.println(nome + " " + tempo);
        }
        // Batata quente: repetir K vezes f.enfileirar(f.desenfileirar());
        // depois f.desenfileirar() elimina; parar quando f.tamanho() == 1
    }
}
