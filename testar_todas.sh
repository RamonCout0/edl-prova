#!/bin/bash
# compila e confere cada aplicação com seu entrada.txt / saida.txt
cd "$(dirname "$0")"; mvn -q compile || exit 1
ok=0; bad=0
for d in src/main/java/br/com/edl20262/aplicacoes/treino/*/; do
  p=$(basename $d); c=$(basename $(ls $d*.java))
  got=$(java -cp target/classes br.com.edl20262.aplicacoes.treino.$p.${c%.java} < $d/entrada.txt 2>&1 | sed 's/[ \t]*$//')
  if [ "$got" == "$(sed 's/[ \t]*$//' $d/saida.txt)" ]; then ok=$((ok+1)); else bad=$((bad+1)); echo "FALHOU $p"; fi
done
echo "$ok ok, $bad falhas"
