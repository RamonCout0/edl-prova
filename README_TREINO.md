# Aplicações para a prova de Estruturas de Dados

As classes em `estruturas/` são do professor e **não foram alteradas**.
Cada aplicação está em `aplicacoes/treino/<id>/` com `entrada.txt` e `saida.txt` (exemplo do enunciado).

Rodar uma: `mvn -q compile` e depois
`java -cp target/classes br.com.edl20262.aplicacoes.treino.p1.Caixas < src/main/java/br/com/edl20262/aplicacoes/treino/p1/entrada.txt`

Rodar todas e conferir: `bash testar_todas.sh`

## Armadilhas das classes
- `ListaEncadeada`: depois de remover o último, `toString()` ainda mostra o removido; percorra com `obter(i)`. `remover(i)` não valida índice.
- `DequeVetor`: `inserirFrente` perde elementos; use `inserirTras`, ou `ListaEncadeada` se precisar das duas pontas.
- `ArvoreBinaria.procuraVersao`: erra quando o valor é igual ao limite e quebra com árvore vazia; use `percurso("EM")`.
- `FilaVetor` usa `desinfileirar`; `FilaEncadeada` usa `desenfileirar`.

## Índice
| Id | Estrutura | Título | Quando usar | Arquivo |
|---|---|---|---|---|
| P1 | Pilha | Entrar / sair / topo | último que entra é o primeiro que sai; empilhar caixas, pratos, itens | `treino/p1/Caixas.java` |
| P2 | Pilha | Pilha com capacidade máxima (PilhaVetor) | comporta no máximo K; recusar quando cheia ou vazia | `treino/p2/Dispensador.java` |
| P3 | Pilha | Tirar item do MEIO com pilha auxiliar | retirar a caixa C mantendo a ordem das outras | `treino/p3/RetirarCaixa.java` |
| P4 | Pilha | Delimitadores balanceados ( ) [ ] { } | fórmula válida, parênteses, abertura e fechamento | `treino/p4/Delimitadores.java` |
| P5 | Pilha | Tags HTML / blocos ABRIR-FECHAR | <b>...</b>, tags aninhadas, BEGIN/END | `treino/p5/Tags.java` |
| P6 | Pilha | Inverter / palíndromo | ler ao contrário, inverter palavra ou sequência | `treino/p6/Palindromo.java` |
| P7 | Pilha | Desfazer / refazer (2 pilhas) | editor, undo/redo, navegador voltar/avançar | `treino/p7/Desfazer.java` |
| P8 | Pilha | Calculadora pós-fixa (RPN) | expressão posfixa, 3 4 + 5 * | `treino/p8/PosFixa.java` |
| P9 | Pilha | Infixa para pós-fixa | converter expressão; precedência de operadores | `treino/p9/Converter.java` |
| F1 | Fila | Chegou / atender / próximo | ordem de chegada; quem espera há mais tempo | `treino/f1/Clinica.java` |
| F2 | Fila | Buffer com capacidade (FilaVetor) | fila circular, no máximo K, recusar se cheia | `treino/f2/Buffer.java` |
| F3 | Fila | Intercalar filas (preservando as originais) | alternar fila A e fila B; sobras mantêm a ordem | `treino/f3/Intercalar.java` |
| F4 | Fila | Cancelar item do meio e percorrer a fila | remover um código específico usando só fila (girar a fila) | `treino/f4/Cancelar.java` |
| F5 | Fila | Rodízio (round-robin / batata quente) | cada um usa Q de tempo e volta ao fim; eliminar o K-ésimo | `treino/f5/Rodizio.java` |
| F6 | Fila | Urgente entra no início, comum no fim | prioridade de 2 níveis; emergência passa na frente | `treino/f6/Veterinaria.java` |
| F7 | Fila | Histórico limitado (DequeVetor sem inserirFrente) | guardar só as K mais recentes; apagar a mais recente | `treino/f7/Historico.java` |
| F8 | Fila | Duas pontas: entra/sai LESTE e OESTE | deque, pátio ferroviário | `treino/f8/Patio.java` |
| L1 | Lista | Adicionar / buscar / remover / listar | cadastro de códigos, sensores, matrículas | `treino/l1/Sensores.java` |
| L2 | Lista | Playlist: inserir depois de uma referência | INSERIR_DEPOIS / INSERIR_ANTES | `treino/l2/Playlist.java` |
| L3 | Lista | Rota separada por ; com parada nova | linha com itens separados por ; e saída com -> | `treino/l3/Rota.java` |
| L4 | Lista | Lista de OBJETOS: remover por id e somar | itens com id, título, duração/preço; total restante | `treino/l4/Radio.java` |
| L5 | Lista | Servidor de impressão: adicionar / cancelar / imprimir | fila com cancelamento + total pendente | `treino/l5/Servidor.java` |
| L6 | Lista | Inserção ordenada sem duplicados | catálogo/ranking sempre em ordem | `treino/l6/Catalogo.java` |
| L7 | Lista | Operações extras na lista | remover todos, mover, inverter, maior, contar | `treino/l7/Extras.java` |
| A1 | Árvore | Inserir / remover / buscar / percursos / altura | comandos diretos de árvore binária de busca | `treino/a1/Arvores.java` |
| A2 | Árvore | Maior valor menor ou igual ao limite (piso) | versão compatível; não pode passar de X | `treino/a2/Versao.java` |
| A3 | Árvore | Valor mais próximo (lê até FIM) | menor diferença; empate fica com o menor | `treino/a3/Ajuste.java` |
| A4 | Árvore | Mínimo, máximo, intervalo, k-ésimo, soma | consultas sobre o conjunto ordenado | `treino/a4/Consultas.java` |
| A5 | Árvore | Árvore com NOME junto do código | a árvore só guarda int: o nome fica numa ListaEncadeada | `treino/a5/Registro.java` |
| H1 | Heap | Menor primeiro, empate por menor id | trabalhos rápidos; menor tempo/páginas/custo primeiro | `treino/h1/Rapidos.java` |
| H2 | Heap | Maior primeiro e só os K selecionados | bolsas, top K, ranking | `treino/h2/Bolsas.java` |
| H3 | Heap | Chegadas e atendimentos por prioridade (empate por chegada) | pronto-socorro, comandos misturados, nome + gravidade | `treino/h3/ProntoSocorro.java` |
| H4 | Heap | K maiores em fluxo (min-heap de tamanho K) | manter só os K melhores enquanto chegam; K-ésimo maior | `treino/h4/TopK.java` |
| H5 | Heap | Juntar os dois menores (custo mínimo) | unir cordas/arquivos com menor custo total | `treino/h5/Juntar.java` |
| H6 | Heap | K atendentes / máquinas (quem libera primeiro) | caixas, servidores; distribuir tarefas na ordem | `treino/h6/Maquinas.java` |
| H7 | Heap | Mediana corrente (2 heaps) | mediana a cada número que chega | `treino/h7/Mediana.java` |
