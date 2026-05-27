# 🎮 Fliperama Store - Minha API de Jogos!

Olá! Seja muito bem-vindo(a) ao **Fliperama Store**, um projeto super especial que desenvolvi para gerenciar uma loja de jogos virtuais.

Esta é uma API REST feita no Bootcamp da Generation para colocar em prática meus conhecimentos em desenvolvimento backend, organização de banco de dados e regras de negócio. Com ela, é possível cadastrar, buscar, atualizar e deletar tanto os jogos quanto as categorias deles.

---

## 🚀 O que este projeto faz? (Funcionalidades)

A API conta com um **CRUD completo de 6 métodos** (as operações básicas de um sistema) divididos em duas partes que se conversam: **Produtos (Jogos)** e **Categorias**.

### 🏷️ Gerenciamento de Categorias

Sabe quando você entra em uma loja e os jogos estão separados por "RPG", "Ação" ou "Terror"? É exatamente isso que essa parte faz!

- 📋 Lista todas as categorias de uma vez.
- 🔍 Encontra uma categoria pelo número do ID dela.
- 🔤 Busca categorias digitando apenas uma parte do nome.
- ➕ Cadastra novas categorias no sistema.
- ✏️ Edita o nome de uma categoria existente.
- ❌ Apaga categorias que não são mais necessárias.

### 🕹️ Gerenciamento de Produtos (Jogos)

Aqui é onde a mágica acontece com os jogos de verdade! Cada jogo criado fica guardado dentro de uma das categorias que criamos acima.

- 📋 Lista todos os jogos disponíveis na loja.
- 🔍 Busca um jogo específico pelo ID.
- 🔤 Procura jogos pelo nome (e o sistema é inteligente: ele ignora se você digitou em maiúsculo ou minúsculo!).
- ➕ Cadastra novos jogos com nome, descrição, console e preço certinho.
- ✏️ Atualiza as informações do jogo caso o preço mude ou ele mude de console.
- ❌ Remove jogos do catálogo da loja.

---

## 🛠️ Tecnologias e Ferramentas

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white)

Para construir essa aplicação, usei ferramentas modernas e muito requisitadas no mercado de tecnologia:

- **Java 21** - A linguagem base do projeto, robusta e orientada a objetos.
- **Spring Boot** - O framework que agiliza a criação da nossa API.
- **Spring Data JPA / Hibernate** - Os responsáveis por traduzir o código Java para a linguagem do banco de dados de um jeito super simples.
- **MySQL** - O banco de dados onde todas as informações dos jogos ficam salvas com segurança.

---

## 🏗️ Como os dados se organizam?

O projeto usa uma regra de relacionamento do tipo **Um-para-Muitos** (`@OneToMany`).
Isso significa que pensamos no sistema assim:

- **Uma categoria** (como _Ação_) pode ter **muitos jogos** grudados nela (_Spider-Man 2_, _God of War_, etc.).
- Mas **cada jogo** pertence a **apenas uma categoria** por vez.

---
