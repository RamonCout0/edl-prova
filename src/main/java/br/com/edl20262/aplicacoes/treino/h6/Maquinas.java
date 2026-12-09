package br.com.edl20262.aplicacoes.treino.h6;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class Maquinas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt(), n = sc.nextInt();
        // long[]{livreEm, idMaquina}
        Heap<long[]> h = new Heap<>(k, (a, b) -> a[0] != b[0]
                ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        for (int i = 1; i <= k; i++) h.offer(new long[]{0, i});
        long fim = 0;
        for (int i = 0; i < n; i++) {
            long dur = sc.nextLong();
            long[] m = h.poll();
            m[0] += dur;
            System.out.println("TAREFA " + (i + 1) + " MAQUINA " + m[1]);
            fim = Math.max(fim, m[0]);
            h.offer(m);                 // altera DEPOIS do poll, nunca dentro
        }
        System.out.println("TEMPO " + fim);
    }
}
