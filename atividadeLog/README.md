# AtividadeLog

Projeto de exemplo demonstrando padrões Singleton para `Logger` e `ConfigManager`.

Como compilar e executar (Windows):

1. Abra um Prompt de Comando no diretório `c:\Users\user\Downloads\atividadeLog`

2. Compile as classes:

```bash
javac -d out src\com\example\logging\Logger.java src\com\example\config\ConfigManager.java src\com\example\app\Application.java
```

3. Execute a aplicação:

```bash
java -cp out com.example.app.Application
```

Após a execução, o arquivo `atividadeLog.log` será criado no mesmo diretório e conterá as linhas de log.
