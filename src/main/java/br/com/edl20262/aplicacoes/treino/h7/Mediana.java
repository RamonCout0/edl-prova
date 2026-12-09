package br.com.edl20262.aplicacoes.treino.h7;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;

public class Mediana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());
        Heap<Integer> menores = new Heap<>(n + 1, (a, b) -> Integer.compare(b, a)); // max
        Heap<Integer> maiores = new Heap<>(n + 1, Integer::compare);                // min
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (menores.isEmpty() || x <= menores.peek()) menores.offer(x);
            else maiores.offer(x);
            if (menores.size() > maiores.size() + 1) maiores.offer(menores.poll());
            if (maiores.size() > menores.size()) menores.offer(maiores.poll());
            System.out.println(menores.peek());   // mediana inferior
        }
    }
}
