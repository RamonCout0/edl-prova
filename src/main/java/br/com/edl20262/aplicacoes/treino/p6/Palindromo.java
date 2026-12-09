package br.com.edl20262.aplicacoes.treino.p6;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        PilhaEncadeada<Character> p = new PilhaEncadeada<>();
        for (char c : s.toCharArray()) p.empilhar(c);
        StringBuilder inv = new StringBuilder();
        while (!p.estaVazia()) inv.append(p.desempilhar());
        System.out.println("INVERTIDO " + inv);
        String a = s.replace(" ", "").toLowerCase();
        String b = inv.toString().replace(" ", "").toLowerCase();
        System.out.println(a.equals(b) ? "PALINDROMO" : "NAO_PALINDROMO");
    }
}
