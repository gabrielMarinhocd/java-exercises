# 📐 Geometric Exercise

## 📌 Sobre o Projeto

Este é um aplicativo simples em Java executado no console que calcula a área de formas geométricas.

O usuário escolhe uma forma no menu, informa as dimensões necessárias e o sistema calcula e exibe o resultado da área.

O projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais de Programação Orientada a Objetos (POO).

---

## 🚀 Funcionalidades

O programa permite calcular a área das seguintes formas:

- ✅ Quadrado
- ✅ Retângulo
- ✅ Círculo
- ✅ Opção para sair do programa

---

## 🧠 Conceitos Utilizados

Este projeto aplica os seguintes conceitos:

### 🔹 Abstração
Uso da interface (ou classe abstrata) `GeometricForm` para representar uma forma geométrica genérica.

### 🔹 Polimorfismo
A variável `GeometricForm geometricForm` pode armazenar diferentes tipos de objetos (`Square`, `Rectangle`, `Circle`), permitindo que o método `getArea()` seja executado dinamicamente conforme o objeto instanciado.

### 🔹 Encapsulamento
Cada classe é responsável pelo cálculo da sua própria área.

### 🔹 Estruturas Condicionais
Utilização de `if / else` para controle do fluxo do programa.

### 🔹 Laço de Repetição
Uso de `while (true)` para manter o menu ativo até que o usuário escolha sair.

---

## ⚙️ Como o Programa Funciona

1. O sistema exibe um menu com quatro opções.
2. O usuário escolhe uma forma geométrica.
3. O programa solicita as dimensões necessárias.
4. Um objeto da forma escolhida é criado.
5. O método `getArea()` é chamado.
6. O resultado é exibido no console.
7. O programa continua executando até que a opção 4 seja selecionada.

---

## 🖥️ Exemplo de Execução

