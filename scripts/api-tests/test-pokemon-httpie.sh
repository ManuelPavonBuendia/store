#!/bin/bash
# scripts/api-tests/test-pokemon-httpie.sh
# Uso: source ./env.sh && ./test-pokemon-httpie.sh

set -e

echo "=== 1. GET lista de Pokemon ==="
http GET "$POKEMON_API" Accept:application/json

echo -e "\n=== 2. POST crear Pokemon ==="
http POST "$POKEMON_API" \
  nombre="Pikachu" \
  tipo="Electrico" \
  precio:=25

echo -e "\n=== 3. PUT editar Pokemon ==="
http PUT "$POKEMON_API/1" \
  nombre="Raichu" \
  tipo="Electrico" \
  precio:=30

echo -e "\n=== 4. DELETE eliminar Pokemon ==="
http DELETE "$POKEMON_API/2"