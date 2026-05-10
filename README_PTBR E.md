# 📚 Sistema de Cópia Genérica em Java

## 🚀 Sobre o projeto

Este projeto foi criado para demonstrar o funcionamento de **Generics**, **Wildcards**, **Covariância** e **Contravariância** em Java.

A aplicação copia elementos numéricos de uma lista para outra utilizando:

- `? extends`
- `? super`
- `?`

Além disso, este exercício ajuda a entender:

- Segurança de tipos
- Polimorfismo com Generics
- Leitura e escrita com listas genéricas
- O princípio PECS (*Producer Extends, Consumer Super*)

---

## 🛠 Tecnologias utilizadas

- Java
- Generics
- Collections Framework

---

## 📂 Estrutura do projeto

```bash
src/
└── application/
    └── Program.java
```

---

## 🧠 Conceitos aprendidos

### ✅ Covariância (`extends`)

```java
List<? extends Number>
```

Permite trabalhar com listas de subclasses de `Number`.

Exemplos:

- `List<Integer>`
- `List<Double>`
- `List<Float>`

Ideal para **leitura** de dados.

---

### ✅ Contravariância (`super`)

```java
List<? super Number>
```

Permite adicionar objetos do tipo `Number` em listas mais genéricas.

Exemplos:

- `List<Number>`
- `List<Object>`

Ideal para **escrita** de dados.

---

### ✅ Wildcards (`?`)

```java
List<?>
```

Aceita listas de qualquer tipo.

---

## 📖 Regra PECS

### Producer Extends, Consumer Super

- Quem PRODUZ dados → `extends`
- Quem CONSOME dados → `super`

---

## ▶️ Saída do programa

```bash
7 14 21
7 14 21 7.5 30.0 72.0
```

---

## 🎯 Objetivo do exercício

Entender como o Java utiliza Generics para criar código:

- Flexível
- Reutilizável
- Seguro
- Escalável

---

# 👨‍💻 Autor

Desenvolvido por Kayo Albuquerque durante os estudos de Java e Estrutura de Dados.
