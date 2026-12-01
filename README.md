# Exercício 2 — Backup e Restauração (Padrão Command)

**Disciplina:** Padrões de Projetos Orientados a Objetos (PPOO) — IFPE Campus Belo Jardim  
**Atividade:** Lista de Exercícios Avaliativa II (Questão 2 — Backup e Restauração)  
**Dupla:** Xavier e Danniel

## Sobre a solução

O sistema simula a automação residencial dos sete dispositivos do diagrama (`Light`, `TV`, `Sound`, `CeilingFan`, `GarageDoor`, `Hottub` e `SecurityControl`) utilizando o padrão **Command** com persistência em disco via `store()` e `load()`.  
Cada comando executado pelo `ControleRemoto` é salvo em `comandos_backup.ser`; após uma pane elétrica simulada, o histórico é recarregado do arquivo e executado na mesma ordem.

## Como compilar e executar

```powershell
javac -d out src/dispositivos/*.java src/comandos/*.java src/ControleRemoto.java src/Main.java
java -cp out Main
```

## Documentação do uso de IA

### Prompt utilizado
> "Dessa lista, fazer apenas o segundo exercício, que é o de Backup e Restauração. Com isso, quero um passo a passo para terminar a questão, em que cada passo será um commit que farei. Leia as instruções para fazer isso."

A implementação seguiu um plano incremental em etapas, gerando um commit curto e objetivo para cada passo.

### Ajustes e decisões técnicas sobre a solução
1. **Reescrita da lista completa no `BackupManager.store()`:**  
   Gravar objetos diretamente em modo *append* com `ObjectOutputStream` corrompe a leitura posterior porque cada abertura escreve um novo cabeçalho de stream (`StreamCorruptedException`). Para evitar o erro, o `BackupManager` carrega a lista atual, adiciona o novo comando e regrava a lista serializada.
2. **Todos os dispositivos e comandos implementando `Serializable` com `serialVersionUID = 1L`:**  
   Como cada comando concreto guarda uma referência ao receptor (dispositivo), os dispositivos também precisaram implementar `Serializable` para que os objetos de comando fossem persistidos e restaurados com seu estado (como canal, volume, temperatura e velocidade).
3. **Separação em pacotes `dispositivos` e `comandos` + `*.ser` no `.gitignore`:**  
   Organizar os receptores e comandos em pacotes separados deixa o histórico e a manutenção mais claros, e ignorar `*.ser` evita versionar arquivos binários temporários de execução.
