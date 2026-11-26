# Pokedex – Favoritos, Pesquisa em Tempo Real e Índice MCA

Aplicação Android em Kotlin com a lista de Pokémon da [PokéAPI](https://pokeapi.co/). Projeto do 1.º ano do CTeSP em Desenvolvimento para Dispositivos Móveis, no ISTEC Lisboa.

> **Base do projeto:** este trabalho parte do repositório open-source [skydoves/Pokedex](https://github.com/skydoves/Pokedex), da autoria de skydoves, licenciado sob Apache 2.0 (ver `LICENSE`). A arquitetura e a estrutura base são dele. As funcionalidades abaixo foram implementadas por mim sobre essa base.

## O que implementei
- **Favoritos:** marcar e desmarcar Pokémon com uma estrela, guardado automaticamente em Room, e um ecrã de Favoritos que se atualiza sozinho através de Flow.
- **Pesquisa em tempo real:** a lista filtra-se enquanto se escreve, combinando a lista paginada com o termo de pesquisa (`StateFlow`, `combine` e `.filter {}`).
- **Índice MCA (Motor de Cálculo de Afinidade Dinâmica):** cálculo do Índice de Afinidade Dinâmica de cada Pokémon a partir dos seus atributos e tipos, apresentado no ecrã de detalhe.

## Tecnologias
- Kotlin, Coroutines e Flow
- MVVM, Hilt e Data Binding
- Room (base de dados local)
- Retrofit e Sandwich (rede)
- Projeto multi-módulo: `app`, `core-data`, `core-database`, `core-network` e `core-model`

## Como correr
1. Abre a pasta do projeto no **Android Studio**.
2. Espera que o Gradle sincronize.
3. Corre a app num emulador ou telemóvel Android.

## Créditos
Projeto base: [skydoves/Pokedex](https://github.com/skydoves/Pokedex), licença Apache 2.0.
