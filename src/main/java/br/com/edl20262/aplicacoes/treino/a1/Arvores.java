package br.com.edl20262.aplicacoes.treino.a1;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class Arvores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreBinaria a = new ArvoreBinaria();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] c = sc.nextLine().trim().split("\\s+");

            switch (c[0]) {
                case "INSERIR":
                    if (!a.inserir(Integer.parseInt(c[1]))) System.out.println("REPETIDO");
                    break;
                case "REMOVER":
                    System.out.println(a.remover(Integer.parseInt(c[1]))
                            ? "REMOVIDO" : "NAO_ENCONTRADO");
                    break;
                case "BUSCAR":
                    System.out.println(a.contem(Integer.parseInt(c[1]))
                            ? "ENCONTRADO" : "NAO_ENCONTRADO");
                    break;
                case "PRE": case "EM": case "POS":
                    System.out.println(a.percurso(c[0]));  // "VAZIA" se vazia
                    break;
                case "LARGURA": System.out.println(a.largura()); break;
                case "ALTURA":  System.out.println(a.altura());  break; // folha=0, vazia=-1
                case "TAMANHO": System.out.println(a.tamanho()); break;
            }
        }
    }
}
