# Roteirizador de Entregas

> Sistema que recebe pedidos e veículos, monta as rotas de menor custo respeitando
> capacidade e janela de horário, e mostra tudo num mapa.

**Status:** em construção (semana 1 de 8) · Java 21 · Maven · JUnit 5

## O problema de negócio

A *Distribuidora Alfa* (fictícia) tem um centro de distribuição em Barueri/SP e
entrega cerca de 30 pedidos por dia em lojas da Grande São Paulo com 4 caminhões
de capacidades diferentes. Hoje o planejador monta as rotas "no olho" numa
planilha. Cada km rodado a mais é diesel, pedágio e hora de motorista pagos sem
necessidade.

O objetivo é responder, com números: **quantos km e quantos caminhões dá para
economizar por dia?**

## Como rodar

Pré-requisito: JDK 21. Não é preciso instalar o Maven: o projeto traz o
Maven Wrapper (`mvnw`), que baixa a versão certa na primeira execução.

```bash
# Linux/macOS
./mvnw test

# Windows (PowerShell)
.\mvnw.cmd test
```

## Roadmap

| Semana | Tema | Entrega |
|---|---|---|
| 1 | Java moderno | domínio, leitor de CSV, relatórios, testes |
| 2 | SQL e dados | PostgreSQL, consultas de negócio, importação transacional |
| 3 | Algoritmos | grafo, Dijkstra, vizinho mais próximo, 2-opt |
| 4 | Otimização | CVRP, janelas de horário, benchmark com Timefold |
| 5 | Spring Boot | API REST, JPA, Swagger |
| 6 | Front | tela de pedidos e mapa com as rotas |
| 7 | Acabamento | indicadores (km, ocupação, R$), CI |

## Decisões técnicas

*Registradas aqui conforme o projeto avança.*
