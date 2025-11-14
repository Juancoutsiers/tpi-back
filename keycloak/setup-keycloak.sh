#!/bin/bash

# Script para configurar Keycloak automáticamente
# Espera a que Keycloak esté listo y luego importa el realm

echo "Esperando a que Keycloak esté disponible..."

# Esperar a que Keycloak esté listo (máximo 2 minutos)
timeout=120
elapsed=0
interval=5

while [ $elapsed -lt $timeout ]; do
    if curl -s http://localhost:8080/health/ready > /dev/null 2>&1; then
        echo "Keycloak está listo!"
        break
    fi
    echo "Esperando... ($elapsed/$timeout segundos)"
    sleep $interval
    elapsed=$((elapsed + interval))
done

if [ $elapsed -ge $timeout ]; then
    echo "Error: Keycloak no respondió en el tiempo esperado"
    exit 1
fi

echo "Esperando 10 segundos adicionales para asegurar estabilidad..."
sleep 10

# Obtener token de administración
echo "Obteniendo token de administración..."
TOKEN=$(curl -s -X POST "http://localhost:8080/realms/master/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "username=admin" \
  -d "password=admin" \
  -d "grant_type=password" \
  -d "client_id=admin-cli" | grep -o '"access_token":"[^"]*' | cut -d'"' -f4)

if [ -z "$TOKEN" ]; then
    echo "Error: No se pudo obtener el token de administración"
    exit 1
fi

echo "Token obtenido exitosamente"

# Importar el realm
echo "Importando realm tpi-logistics..."
curl -X POST "http://localhost:8080/admin/realms" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d @/opt/keycloak/data/import/realm-export.json

if [ $? -eq 0 ]; then
    echo "✓ Realm tpi-logistics importado exitosamente"
    echo ""
    echo "==================================="
    echo "Configuración de Keycloak completada"
    echo "==================================="
    echo ""
    echo "Usuarios creados:"
    echo "  - cliente1 / cliente123 (Rol: CLIENTE)"
    echo "  - cliente2 / cliente123 (Rol: CLIENTE)"
    echo "  - operador1 / operador123 (Rol: OPERADOR)"
    echo "  - operador2 / operador123 (Rol: OPERADOR)"
    echo "  - transportista1 / transportista123 (Rol: TRANSPORTISTA)"
    echo "  - transportista2 / transportista123 (Rol: TRANSPORTISTA)"
    echo ""
    echo "Cliente OAuth2: tpi-backend"
    echo "==================================="
else
    echo "Error al importar el realm"
    exit 1
fi
