#!/usr/bin/env bash
set -euo pipefail
shopt -s nullglob

src=/workspace/src/main/java

mvn --batch-mode --no-transfer-progress \
  org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies \
  -DincludeScope=compile -DoutputDirectory=/workspace/target/dependencies

jars=(/workspace/target/dependencies/*.jar)
classpath=""
if (( ${#jars[@]} > 0 )); then
  printf -v classpath '%s:' "${jars[@]}"
  classpath="${classpath%:}"
fi

sources=()
if [[ $# -eq 0 ]]; then
  mapfile -t sources < <(find "$src" -type f -name '*.java' | sort)
else
  for relative in "$@"; do
    if [[ "$relative" == /* || "$relative" == *..* || "$relative" != *.java ]]; then
      echo "Informe a classe relativa a com/gympass/, como utils/Coordenada.java." >&2
      exit 1
    fi
    source="$src/com/gympass/$relative"
    [[ -f "$source" ]] || { echo "Classe não encontrada: $relative" >&2; exit 1; }
    sources+=("$source")
  done
fi

exec openjml --esc --progress --timeout=10 --timeout-method=30 \
  --class-path "$classpath" --source-path "$src" \
  "${sources[@]}"
