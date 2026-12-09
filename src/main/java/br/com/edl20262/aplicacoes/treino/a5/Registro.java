package br.com.edl20262.aplicacoes.treino.a5;

import br.com.edl20262.estruturas.ListaEncadeada;
import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Registro {
    static class Item {
        int cod; String nome;
        Item(int cod, String nome) { this.cod = cod; this.nome = nome; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArvoreBinaria a = new ArvoreBinaria();       // chaves em ordem
        ListaEncadeada<Item> itens = new ListaEncadeada<>();  // dados
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");
            int cod = Integer.parseInt(c[0]);
            if (a.inserir(cod)) itens.adicionar(new Item(cod, c[1]));
        }
        String ordem = a.percurso("EM");
        if (ordem.equals("VAZIA")) { System.out.println("VAZIA"); return; }
        for (String s : ordem.split(" ")) {
            int cod = Integer.parseInt(s);
            for (int i = 0; i < itens.tamanho(); i++) {
                if (itens.obter(i).cod == cod) {
                    System.out.println(cod + " " + itens.obter(i).nome);
                    break;
                }
            }
        }
    }
}
