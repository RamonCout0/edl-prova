package br.com.edl20262.aplicacoes.treino.f4;

import br.com.edl20262.estruturas.FilaEncadeada;
import java.util.Scanner;

public class Cancelar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilaEncadeada<String> f = new FilaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("ADICIONAR")) {
                f.enfileirar(c[1]);
            } else if (c[0].equals("CANCELAR")) {
                boolean achou = false;
                int t = f.tamanho();
                for (int k = 0; k < t; k++) {       // uma volta completa
                    String x = f.desenfileirar();
                    if (!achou && x.equals(c[1])) achou = true;
                    else f.enfileirar(x);
                }
                System.out.println(achou ? "CANCELADO " + c[1] : "NAO_ENCONTRADO");
            } else { // LISTAR
                StringBuilder sb = new StringBuilder("FILA");
                for (int k = 0; k < f.tamanho(); k++) {
                    String x = f.desenfileirar();
                    sb.append(' ').append(x);
                    f.enfileirar(x);
                }
                System.out.println(sb);
            }
        }
    }
}
