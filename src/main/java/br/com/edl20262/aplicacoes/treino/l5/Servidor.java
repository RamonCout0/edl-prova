package br.com.edl20262.aplicacoes.treino.l5;

import br.com.edl20262.estruturas.ListaEncadeada;
import java.util.Scanner;

public class Servidor {
    static class Trab {
        String cod; int pag;
        Trab(String cod, int pag) { this.cod = cod; this.pag = pag; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada<Trab> l = new ListaEncadeada<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            if (c[0].equals("ADICIONAR")) {
                l.adicionar(new Trab(c[1], Integer.parseInt(c[2])));
            } else if (c[0].equals("CANCELAR")) {
                for (int j = 0; j < l.tamanho(); j++) {
                    if (l.obter(j).cod.equals(c[1])) {
                        l.remover(j);
                        System.out.println("CANCELADO " + c[1]);
                        break;
                    }
                }
            } else if (l.tamanho() > 0) {   // IMPRIMIR
                Trab t = l.remover(0);
                System.out.println("IMPRESSO " + t.cod + " " + t.pag);
            }
        }
        StringBuilder sb = new StringBuilder("FILA ");
        int total = 0;
        for (int j = 0; j < l.tamanho(); j++) {
            Trab t = l.obter(j);
            if (j > 0) sb.append(" -> ");
            sb.append(t.cod).append('(').append(t.pag).append(')');
            total += t.pag;
        }
        System.out.println(sb);
        System.out.println("PAGINAS_PENDENTES " + total);
    }
}
