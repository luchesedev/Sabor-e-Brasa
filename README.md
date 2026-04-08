# 🍽️ Sabor & Brasa - Calculadora de Comanda

O **Sabor & Brasa** é um aplicativo Android nativo desenvolvido para modernizar a gestão de mesas em restaurantes. Ele automatiza o cálculo de consumo, taxas de serviço e a divisão da conta, eliminando erros manuais e agilizando o fechamento do caixa.

---

## 🚀 Funcionalidades

* **Gestão de Consumo:** Entrada de valores para itens consumidos e couvert artístico.
* **Taxa de Serviço Automática:** Aplicação da taxa de 10% sobre o subtotal.
* **Divisão Inteligente:** Cálculo instantâneo do valor por pessoa (rachar a conta).
* **Extrato Virtual:** Geração de um resumo detalhado dos custos para conferência.
* **Validação de Dados:** Sistema de proteção contra campos vazios ou divisão por zero.

---

## 🛠️ Stack Técnica

* **Linguagem:** Java (JDK 17+)
* **Plataforma:** Android Nativo
* **UI/UX:** XML com Material Components
* **Arquitetura:** Activity-based com passagem de dados via `Bundle/Intent`
* **Versionamento:** Git & GitHub

---

## 📊 Regras de Negócio

O sistema segue a lógica financeira abaixo para garantir a precisão:

$$Subtotal = Consumo + Couvert$$
$$Taxa = Subtotal \times 0.10$$
$$Total\_Geral = Subtotal + Taxa$$
$$Valor\_Individual = \frac{Total\_Geral}{Quantidade\_Pessoas}$$

---
