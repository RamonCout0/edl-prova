package br.com.edl20262.aplicacoes.treino.h4;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class TopK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int k = Integer.parseInt(sc.nextLine().trim());
        Heap<Integer> h = new Heap<>(k + 1, Integer::compare);
        for (String s : sc.nextLine().trim().split("\\s+")) {
            h.offer(Integer.parseInt(s));
            if (h.size() > k) h.poll();          // joga fora o menor
        }
        System.out.println("KESIMO " + h.peek());
        int[] v = new int[h.size()];
        for (int i = v.length - 1; i >= 0; i--) v[i] = h.poll();
        for (int x : v) System.out.println(x);
    }
}
