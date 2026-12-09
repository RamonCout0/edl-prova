package br.com.edl20262.aplicacoes.treino.f7;

import br.com.edl20262.estruturas.DequeVetor;
import java.util.Scanner;

public class Historico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ini = sc.nextLine().trim().split("\\s+"); // CAPACIDADE N
        DequeVetor<String> h = new DequeVetor<>(Integer.parseInt(ini[0]));
        int n = Integer.parseInt(ini[1]);
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            if (c[0].equals("REGISTRAR")) {
                if (h.estaCheio()) System.out.println("DESCARTADA " + h.removerFrente());
                h.inserirTras(c[1]);              // TRÁS = mais recente
            } else if (h.estaVazio()) {
                System.out.println("VAZIO");
            } else if (c[0].equals("APAGAR")) {
                System.out.println("APAGADA " + h.removerTras());
            } else { // ULTIMA
                System.out.println(h.consultarTras());
            }
        }
    }
}
