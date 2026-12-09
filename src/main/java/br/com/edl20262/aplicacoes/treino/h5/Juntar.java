package br.com.edl20262.aplicacoes.treino.h5;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class Juntar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        Heap<Long> h = new Heap<>(n, Long::compare);
        for (int i = 0; i < n; i++) h.offer(sc.nextLong());
        long custo = 0;
        while (h.size() > 1) {
            long s = h.poll() + h.poll();
            custo += s;
            h.offer(s);
        }
        System.out.println(custo);
        // "esmagar os 2 maiores": comparador (a,b)->Long.compare(b,a)
        // e devolver a diferença com h.offer(a - b) se a != b
    }
}
