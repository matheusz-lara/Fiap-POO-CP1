# 🚗 Sistema de Gerenciamento de Veículos (Java)

Este repositório contém uma implementação em Java para o gerenciamento básico de veículos, desenvolvida como parte dos estudos de Programação Orientada a Objetos (POO). O projeto foca no encapsulamento, validação de dados e lógica de controle de combustível.

## 📌 Funcionalidades

- **Controle de Combustível**: Métodos para adicionar e gastar gasolina com verificações de capacidade máxima e saldo disponível.
- **Validação de Placa**: Regra de negócio que permite apenas placas com exatamente 8 caracteres.
- **Segurança de Dados**: Atributos protegidos por métodos assessores (Getters e Setters) com validações de integridade (ex: impede nomes vazios ou valores negativos no tanque).

## 🛠️ Tecnologias e Conceitos

- **Linguagem**: Java
- **Paradigma**: Programação Orientada a Objetos (POO)
- **Pacote**: `br.com.fiapride.model`

## 📂 Estrutura da Classe

A classe `Veiculos` possui os seguintes atributos:

| Atributo | Tipo | Descrição |
| :--- | :--- | :--- |
| `nomeDono` | String | Nome do proprietário do veículo. |
| `placa` | String | Placa de identificação (8 caracteres). |
| `gasolinaDoCarro` | double | Volume atual de combustível. |
| `tanqueCapacidade` | double | Capacidade total do reservatório. |

## Astah do projeto

<img width="282" height="371" alt="image" src="https://github.com/user-attachments/assets/11de3f15-7de1-4940-9c90-82b2f477e675" />

