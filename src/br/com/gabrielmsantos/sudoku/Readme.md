# 🧩 Jogo de Sudoku - DIO - CI&T - Backend com Java & AWS

Projeto desenvolvido em Java com o objetivo de criar um jogo de **Sudoku** executado via console, utilizando menu
interativo.

📚 Referência sobre o jogo:  
https://pt.wikipedia.org/wiki/Sudoku

---

# 📋 Requisitos

O sistema deve possuir um **menu interativo**, permitindo ao usuário escolher entre as seguintes opções:

---

## 1️⃣ Iniciar um novo jogo

- Deve exibir o tabuleiro inicial na tela.
- Os números fixos devem ser informados através dos **args do método `main`**, contendo:
    - Linha
    - Coluna
    - Valor

---

## 2️⃣ Colocar um novo número

O sistema deve solicitar:

- Número a ser inserido (1 a 9)
- Índice da linha (0 a 8)
- Índice da coluna (0 a 8)

### Regras:

- Não permitir inserir número em posição já preenchida.
- Não permitir alterar números fixos do tabuleiro.

---

## 3️⃣ Remover um número

O sistema deve solicitar:

- Índice da linha
- Índice da coluna

### Regra:

- Se for um número fixo, deve exibir mensagem informando que não pode ser removido.

---

## 4️⃣ Verificar jogo

- Exibir o estado atual do tabuleiro.

---

## 5️⃣ Verificar status do jogo

O sistema deve informar:

- **Não iniciado**
- **Incompleto**
- **Completo**

Além disso, deve indicar se:

- Contém erros
- Não contém erros

### Regras:

- O jogo está **errado** quando há números em posições conflitantes.
- O status **"Não iniciado"** é sempre sem erro.

---

## 6️⃣ Limpar

- Remove todos os números inseridos pelo usuário.
- Mantém apenas os números fixos do jogo.

---

## 7️⃣ Finalizar o jogo

- Se o tabuleiro estiver completamente preenchido e válido → Encerrar o jogo.
- Caso contrário → Informar ao usuário que ainda existem espaços vazios ou erros.

---

# ⭐ Extras (Opcionais)

1 - Implementar modo de **rascunho**, permitindo anotações nos quadrados.

---

# 🎯 Args iniciais do tabuleiro (Opcional)

Os valores iniciais devem ser informados no formato:

linha,coluna,valor

Onde:

- `linha` → 0 a 8
- `coluna` → 0 a 8
- `valor` → 1 a 9

---

## 🧩 Exemplo de configuração inicial

0,0,9 0,1,5 0,2,8 0,7,2
1,3,2 1,4,5 1,5,6 1,7,4
2,2,6 2,6,5 2,7,1 2,8,7
3,0,6 3,3,3 3,4,7 3,5,8
4,0,7 4,1,8 4,2,4 4,6,9 4,7,3 4,8,2
5,3,4 5,4,2 5,5,9 5,8,8
6,0,4 6,1,9 6,2,2 6,6,1
7,1,6 7,3,5 7,4,8 7,5,1
8,1,1 8,6,7 8,7,6 8,8,3

---

## ▶️ Exemplo de execução no terminal

```bash
java Main \
0,0,9 0,1,5 0,2,8 0,7,2 \
1,3,2 1,4,5 1,5,6 1,7,4 \
2,2,6 2,6,5 2,7,1 2,8,7 \
3,0,6 3,3,3 3,4,7 3,5,8 \
4,0,7 4,1,8 4,2,4 4,6,9 4,7,3 4,8,2 \
5,3,4 5,4,2 5,5,9 5,8,8 \
6,0,4 6,1,9 6,2,2 6,6,1 \
7,1,6 7,3,5 7,4,8 7,5,1 \
8,1,1 8,6,7 8,7,6 8,8,3

