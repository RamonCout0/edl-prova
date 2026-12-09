package br.com.edl20262.aplicacoes.treino.h3;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class ProntoSocorro {
    static class Pac {
        String nome; int prio, ordem;
        Pac(String nome, int prio, int ordem) {
            this.nome = nome; this.prio = prio; this.ordem = ordem;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        Heap<Pac> h = new Heap<>(n, (a, b) -> a.prio != b.prio
                ? Integer.compare(b.prio, a.prio)       // maior prioridade
                : Integer.compare(a.ordem, b.ordem));   // quem chegou antes
        int chegada = 0;
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            if (c[0].equals("CHEGOU")) {
                h.offer(new Pac(c[1], Integer.parseInt(c[2]), chegada++));
            } else if (h.isEmpty()) {
                System.out.println("VAZIA");
            } else if (c[0].equals("ATENDER")) {
                System.out.println(h.poll().nome);
            } else { // PROXIMO
                System.out.println(h.peek().nome);
            }
        }
    }
}
