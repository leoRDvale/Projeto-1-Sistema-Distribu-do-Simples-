@echo off
echo Compilando o projeto...
cd src
javac *.java

echo.
echo Para testar o sistema distribuído, abra 2 terminais:
echo.
echo Terminal 1: java Node 1 8001 8002
echo Terminal 2: java Node 2 8002 8001
echo.
echo Pressione qualquer tecla para continuar...
pause > nul

echo Iniciando Nó 1 na porta 8001...
start cmd /k "java Node 1 8001 8002"

timeout /t 2 > nul

echo Iniciando Nó 2 na porta 8002...
start cmd /k "java Node 2 8002 8001"