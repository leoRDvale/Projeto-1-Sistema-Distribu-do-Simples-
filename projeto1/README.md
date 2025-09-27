# Sistema Distribuído de Troca de Mensagens

## Descrição
Sistema distribuído básico implementado em Java que permite comunicação entre nós usando sockets TCP, com suporte a mensagens síncronas e assíncronas.

## Funcionalidades
- ✅ Comunicação entre pelo menos dois nós/processos
- ✅ Troca de mensagens síncrona e assíncrona via menu
- ✅ Interface de linha de comando intuitiva
- ✅ Suporte a múltiplos nós simultâneos

## Como Executar

### Opção 1: Script Automático
```bash
run.bat
```

### Opção 2: Manual
1. Compile o projeto:
```bash
cd src
javac *.java
```

2. Execute os nós em terminais separados:
```bash
# Terminal 1
java Node 1 8001 8002

# Terminal 2  
java Node 2 8002 8001
```

## Uso
Após iniciar os nós, use o menu interativo:
- **1** - Enviar mensagem síncrona (bloqueia até envio completo)
- **2** - Enviar mensagem assíncrona (não bloqueia)
- **0** - Sair

## Arquitetura
- **Message.java**: Classe para encapsular mensagens com tipo (SYNC/ASYNC)
- **Node.java**: Implementa servidor e cliente TCP com threading
- Cada nó roda um servidor em sua porta e pode conectar-se a outros nós