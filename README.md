# 📚 Generic Copy System in Java | Sistema de Cópia Genérica em Java

---

# 🇺🇸 English Version

## 🚀 About the project

This project was created to demonstrate how **Generics**, **Wildcards**, **Covariance**, and **Contravariance** work in Java.

The application copies numeric elements from one list to another using:

- `? extends`
- `? super`
- `?`

This exercise also helps understand:

- Type safety
- Generic polymorphism
- Reading and writing with generics
- The PECS principle (*Producer Extends, Consumer Super*)

---

## 🛠 Technologies used

- Java
- Generics
- Collections Framework

---

## 📂 Project Structure

```bash
src/
└── application/
    └── Program.java
```

---

## 💻 Main Code

```java
package application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Program {

    public static void main(String[] args) {

        List<Integer> myInts = Arrays.asList(7, 14, 21);
        List<Double> myDoubles = Arrays.asList(7.5, 30.0, 72.0);

        List<Object> myObjects = new ArrayList<>();

        copy(myInts, myObjects);
        printList(myObjects);

        copy(myDoubles, myObjects);
        printList(myObjects);
    }

    public static void copy(
            List<? extends Number> source,
            List<? super Number> destiny) {

        for (Number number : source) {
            destiny.add(number);
        }
    }

    public static void printList(List<?> list) {

        for (Object obj : list) {
            System.out.print(obj + " ");
        }

        System.out.println();
    }
}
```

---

## 🧠 Concepts Learned

### ✅ Covariance (`extends`)

```java
List<? extends Number>
```

Allows lists of subclasses of `Number`.

Examples:

- `List<Integer>`
- `List<Double>`
- `List<Float>`

Best used for **reading** data.

---

### ✅ Contravariance (`super`)

```java
List<? super Number>
```

Allows inserting `Number` objects into more generic lists.

Examples:

- `List<Number>`
- `List<Object>`

Best used for **writing** data.

---

### ✅ Wildcards (`?`)

```java
List<?>
```

Accepts lists of any type.

---

## 📖 PECS Rule

### Producer Extends, Consumer Super

- Producer → `extends`
- Consumer → `super`

---

## ▶️ Program Output

```bash
7 14 21
7 14 21 7.5 30.0 72.0
```

---

## 🎯 Exercise Goal

Understand how Java uses Generics to create code that is:

- Flexible
- Reusable
- Type-safe
- Scalable

---

# 🇧🇷 Versão em Português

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

# 👨‍💻 Author | Autor

Developed by Kayo Albuquerque during Java and Data Structures studies.
