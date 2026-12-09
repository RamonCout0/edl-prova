package br.com.edl20262.aplicacoes.treino.f6;

import br.com.edl20262.estruturas.FilaEncadeada;
import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Veterinaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada<String> f = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("COMUM")) {
                f.adicionar(c[1] + " " + c[2]);
            } else if (c[0].equals("URGENTE")) {
                f.adicionar(0, c[1] + " " + c[2]);
            } else if (f.tamanho() > 0) {            // ATENDER
                System.out.println("ATENDIDO " + f.remover(0));
            }
        }
        for (int i = 0; i < f.tamanho(); i++) System.out.println("FILA " + f.obter(i));
        System.out.println("TAMANHO " + f.tamanho());
        // Se urgentes devem respeitar a chegada entre si: use 2 FilaEncadeada
        // (urgentes e comuns) e atenda primeiro a de urgentes.
    }
}
