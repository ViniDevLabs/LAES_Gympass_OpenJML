#!/usr/bin/env bash
set -euo pipefail

mvn --batch-mode --no-transfer-progress \
  org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies \
  -DincludeScope=compile -DoutputDirectory=/workspace/target/dependencies

jars=(/workspace/target/dependencies/*.jar)
printf -v classpath '%s:' "${jars[@]}"
classpath="${classpath%:}"

# Somente a cópia gerada no volume de trabalho é substituída.
rm -rf /workspace/target/delombok
java -jar /workspace/target/dependencies/lombok-1.18.36.jar \
  delombok /workspace/src/main/java --classpath "$classpath" \
  -d /workspace/target/delombok

sources=()
if [[ $# -eq 0 ]]; then
  mapfile -t sources < <(find /workspace/target/delombok -type f -name '*.java' | sort)
else
  for relative in "$@"; do
    if [[ "$relative" == /* || "$relative" == *..* || "$relative" != *.java ]]; then
      echo "Informe a classe relativa a com/gympass/, como utils/Coordenada.java." >&2
      exit 1
    fi
    source="/workspace/target/delombok/com/gympass/$relative"
    [[ -f "$source" ]] || { echo "Classe não encontrada: $relative" >&2; exit 1; }
    sources+=("$source")
  done
fi

exec openjml --esc --progress --timeout=10 --timeout-method=30 \
  --class-path "$classpath" --source-path /workspace/target/delombok \
  "${sources[@]}"
