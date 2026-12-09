package br.com.edl20262.aplicacoes.treino.p5;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Tags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        PilhaEncadeada<String> p = new PilhaEncadeada<>();
        boolean ok = true;
        int i = 0;
        while (ok && (i = s.indexOf('<', i)) >= 0) {
            int f = s.indexOf('>', i);
            if (f < 0) { ok = false; break; }
            String tag = s.substring(i + 1, f);
            if (tag.startsWith("/")) {
                ok = !p.estaVazia() && p.desempilhar().equals(tag.substring(1));
            } else if (!tag.endsWith("/")) {      // ignora <br/>
                p.empilhar(tag.split(" ")[0]);    // ignora atributos
            }
            i = f + 1;
        }
        System.out.println(ok && p.estaVazia() ? "VALIDO" : "INVALIDO");
    }
}
