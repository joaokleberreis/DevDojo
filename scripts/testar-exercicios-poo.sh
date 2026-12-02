#!/usr/bin/env bash
set -Eeuo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

BUILD_DIR="$(mktemp -d)"
trap 'rm -rf "$BUILD_DIR"' EXIT

mapfile -t FONTES < <(find 06-Exercicios/POO -type f -name '*.java' | sort)

if [[ ${#FONTES[@]} -eq 0 ]]; then
    echo "ERRO: nenhum arquivo Java encontrado em 06-Exercicios/POO."
    exit 1
fi

echo "===== TESTES AUTOMATIZADOS — POO ====="

javac -encoding UTF-8 -d "$BUILD_DIR" "${FONTES[@]}"

for classe in CalculadoraTest01 CarroTest01 PessoaTest01 ProdutoTest01; do
    echo
    echo "===== $classe ====="
    java -cp "$BUILD_DIR" "POO.test.$classe"
done

echo
echo "TODOS OS TESTES DE POO PASSARAM."
