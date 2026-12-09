package br.com.edl20262.aplicacoes.treino.f2;

import br.com.edl20262.estruturas.FilaVetor;
import java.util.Scanner;

public class Buffer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ini = sc.nextLine().trim().split("\\s+"); // CAPACIDADE N
        FilaVetor<String> f = new FilaVetor<>(Integer.parseInt(ini[0]));
        int n = Integer.parseInt(ini[1]);
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            if (c[0].equals("ENFILEIRAR")) {
                if (f.estaCheia()) System.out.println("CHEIA " + c[1]);
                else f.enfileirar(c[1]);
            } else { // IMPRIMIR
                if (f.estaVazia()) System.out.println("VAZIA");
                else System.out.println("IMPRESSO " + f.desinfileirar());
            }
        }
    }
}
