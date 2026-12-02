#!/usr/bin/env bash
set -euo pipefail
shopt -s nullglob

src=/workspace/src/main/java
specs=/workspace/specs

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
  # --dirs: o OpenJML expande cada pasta em todos os .java dela (recursivamente)
  # e usa arquivos .java como estão.
  sources=(--dirs)
  for relative in "$@"; do
    if [[ "$relative" == /* || "$relative" == *..* ]]; then
      echo "Informe uma classe ou pasta relativa a com/gympass/, como utils/Coordenada.java ou usecases/exceptions." >&2
      exit 1
    fi
    alvo="$src/com/gympass/$relative"
    if [[ ! -d "$alvo" && ! ( "$relative" == *.java && -f "$alvo" ) ]]; then
      echo "Classe ou pasta não encontrada: $relative" >&2
      exit 1
    fi
    sources+=("$alvo")
  done
fi

exec openjml --esc --progress --timeout=10 --timeout-method=30 \
  --class-path "$classpath" --source-path "$src" --specs-path "$src:$specs" \
  "${sources[@]}"
