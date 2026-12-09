package br.com.edl20262.aplicacoes.treino.p2;

import br.com.edl20262.estruturas.PilhaVetor;
import java.util.Scanner;

public class Dispensador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ini = sc.nextLine().trim().split("\\s+"); // CAPACIDADE N
        PilhaVetor<Integer> p = new PilhaVetor<>(Integer.parseInt(ini[0]));
        int n = Integer.parseInt(ini[1]);
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            if (c[0].equals("COLOCAR")) {
                if (!p.empilhar(Integer.parseInt(c[1]))) System.out.println("CHEIO");
            } else { // RETIRAR
                Integer x = p.desempilhar(); // null se vazia
                System.out.println(x == null ? "VAZIO" : "RETIRADA " + x);
            }
        }
    }
}
