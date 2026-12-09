package br.com.edl20262.aplicacoes.treino.p3;

import br.com.edl20262.estruturas.PilhaEncadeada;
import java.util.Scanner;

public class RetirarCaixa {
    static boolean retirarCaixa(PilhaEncadeada<String> principal, String codigo) {
        PilhaEncadeada<String> aux = new PilhaEncadeada<>();
        boolean achou = false;
        while (!principal.estaVazia() && !achou) {
            String x = principal.desempilhar();
            if (x.equals(codigo)) achou = true;   // descarta
            else aux.empilhar(x);
        }
        while (!aux.estaVazia()) principal.empilhar(aux.desempilhar());
        return achou;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PilhaEncadeada<String> p = new PilhaEncadeada<>();
        for (String s : sc.nextLine().trim().split("\\s+")) p.empilhar(s); // base -> topo
        String alvo = sc.nextLine().trim();
        System.out.println(retirarCaixa(p, alvo) ? "RETIRADA " + alvo : "NAO_ENCONTRADA");
        // mostrar da base ao topo (esvazia a pilha)
        PilhaEncadeada<String> aux = new PilhaEncadeada<>();
        while (!p.estaVazia()) aux.empilhar(p.desempilhar());
        StringBuilder sb = new StringBuilder("PILHA");
        while (!aux.estaVazia()) {
            String x = aux.desempilhar();
            p.empilhar(x);
            sb.append(' ').append(x);
        }
        System.out.println(sb);
    }
}
