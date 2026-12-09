package br.com.edl20262.aplicacoes.treino.h2;

import br.com.edl20262.estruturas.Heap;
import java.io.*;
import java.util.StringTokenizer;

public class Bolsas {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken());
        // int[]{id, nota}: nota DECRESCENTE (b antes de a), id crescente
        Heap<int[]> h = new Heap<>(n, (a, b) ->
                a[1] != b[1] ? Integer.compare(b[1], a[1]) : Integer.compare(a[0], b[0]));
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            h.offer(new int[]{Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())});
        }
        for (int i = 0; i < k && !h.isEmpty(); i++) System.out.println(h.poll()[0]);
    }
}
