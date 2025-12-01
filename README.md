# 🪶 Padrão Flyweight – Relatório Financeiro

O padrão **Flyweight** é aplicado neste projeto para otimizar o uso de **memória**, compartilhando informações imutáveis (como o tipo do relatório) entre várias instâncias de relatórios financeiros.  
Essa abordagem é ideal para sistemas que manipulam **centenas ou milhares de objetos semelhantes**, reduzindo redundância e consumo de recursos.

---

## 📘 O que é o Padrão Flyweight?

O **Flyweight** é um padrão estrutural que divide o estado de um objeto em:

### 🔹 Estado **intrínseco**
- Compartilhado por múltiplas instâncias  
- **Imutável**  
- Criado apenas uma vez  
Exemplo no projeto:  
> Tipo do relatório: “Mensal”, “Trimestral”, “Anual”

### 🔹 Estado **extrínseco**
- Específico de cada objeto  
- Armazenado externamente ao flyweight  
Exemplo no projeto:
> Número, período, valor total, etc.

Isso permite que centenas de relatórios utilizem **uma única instância** de tipo, economizando memória.

---

## 📊 Benefícios no Relatório Financeiro
| Situação                       | Sem Flyweight        | Com Flyweight                   |
| ------------------------------ | -------------------- | ------------------------------- |
| Relatórios Mensais             | 100 tipos duplicados | Apenas **1 tipo compartilhado** |
| Memória para strings repetidas | MUITA duplicação     | **Zero duplicação**             |
| Consumo total                  | Alto                 | **Muito baixo**                 |

O padrão Flyweight reduz drasticamente o custo de memória quando muitos objetos compartilham dados semelhantes.

---

## 🧠 Quando usar Flyweight?
Use Flyweight quando:
- Há muitos objetos similares
- O estado compartilhado é imutável
- O sistema precisa ser otimizado para memória
- Há redundância evidente de informação (ex.: tipos de relatório)

---

## 🚀 Possíveis Extensões
- Cache com chave composta: nome + periodicidade
- Remoção de tipos não utilizados (WeakReference)
- Monitoramento da economia real de memória
- Balanceamento de cache para grandes sistemas financeiros
