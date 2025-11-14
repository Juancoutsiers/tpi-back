@echo off
REM Script para configurar Keycloak en Windows
REM Espera a que Keycloak esté listo y luego importa el realm

echo Esperando a que Keycloak este disponible...

set MAX_ATTEMPTS=24
set ATTEMPT=0

:WAIT_LOOP
set /a ATTEMPT+=1
if %ATTEMPT% GTR %MAX_ATTEMPTS% (
    echo Error: Keycloak no respondio en el tiempo esperado
    exit /b 1
)

timeout /t 5 /nobreak > nul
curl -s http://localhost:8080/health/ready > nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo Keycloak esta listo!
    goto :KEYCLOAK_READY
)

echo Esperando... intento %ATTEMPT% de %MAX_ATTEMPTS%
goto :WAIT_LOOP

:KEYCLOAK_READY
echo Esperando 10 segundos adicionales para asegurar estabilidad...
timeout /t 10 /nobreak > nul

echo Obteniendo token de administracion...
curl -s -X POST "http://localhost:8080/realms/master/protocol/openid-connect/token" ^
  -H "Content-Type: application/x-www-form-urlencoded" ^
  -d "username=admin" ^
  -d "password=admin" ^
  -d "grant_type=password" ^
  -d "client_id=admin-cli" > token.json

echo Token obtenido

echo Importando realm tpi-logistics...
curl -X POST "http://localhost:8080/admin/realms" ^
  -H "Content-Type: application/json" ^
  -d @keycloak\realm-export.json

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ===================================
    echo Configuracion de Keycloak completada
    echo ===================================
    echo.
    echo Usuarios creados:
    echo   - cliente1 / cliente123 (Rol: CLIENTE^)
    echo   - cliente2 / cliente123 (Rol: CLIENTE^)
    echo   - operador1 / operador123 (Rol: OPERADOR^)
    echo   - operador2 / operador123 (Rol: OPERADOR^)
    echo   - transportista1 / transportista123 (Rol: TRANSPORTISTA^)
    echo   - transportista2 / transportista123 (Rol: TRANSPORTISTA^)
    echo.
    echo Cliente OAuth2: tpi-backend
    echo ===================================
) else (
    echo Error al importar el realm
    exit /b 1
)

del token.json 2>nul
