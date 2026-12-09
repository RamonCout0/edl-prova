package br.com.edl20262.aplicacoes.treino.h1;

import br.com.edl20262.estruturas.Heap;
import java.io.*;
import java.util.StringTokenizer;

public class Rapidos {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        if (n == 0) { System.out.println("VAZIA"); return; }
        // int[]{id, paginas}
        Heap<int[]> h = new Heap<>(n, (a, b) ->
                a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            h.offer(new int[]{Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())});
        }
        StringBuilder sb = new StringBuilder();
        while (!h.isEmpty()) sb.append(h.poll()[0]).append('\n');
        System.out.print(sb);
    }
}
