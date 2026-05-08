# Hotel SOLID - Sistema de Reservas

Projeto Java didático para demonstrar, na prática, a aplicação dos princípios **SOLID** em um sistema simples de reservas de hotel.

## Objetivo

Este projeto compara duas abordagens:

- `caos/HotelCaos.java`: implementação monolítica com violações de SOLID.
- `br/com/hotel/*`: implementação organizada por camadas e abstrações.

A versão principal (`br/com/hotel`) aplica:

- **SRP**: cada classe com uma responsabilidade clara.
- **OCP**: novos tipos de quarto entram como novas estratégias.
- **LSP**: qualquer implementação de estratégia pode substituir outra.
- **ISP**: interfaces pequenas e específicas.
- **DIP**: service depende de abstrações, não de detalhes concretos.

## Estrutura do Projeto

```text
br/com/hotel
├── domain
│   ├── INotificacao.java
│   ├── IQuartoStrategy.java
│   ├── IReservaRepository.java
│   └── Reserva.java
├── service
│   └── ReservaService.java
├── infra
│   ├── notification
│   │   └── EmailNotification.java
│   ├── persistence
│   │   └── ReservaMemoriaRepository.java
│   └── strategy
│       ├── QuartoStandardStrategy.java
│       ├── QuartoDeluxeStrategy.java
│       ├── QuartoSuiteStrategy.java
│       └── QuartoChaleStrategy.java
└── Main.java
```

## Diagrama de Arquitetura

> Diagrama no estilo do modelo enviado (camadas `Domain`, `Service`, `Infra` e `Main`).

![Diagrama de Arquitetura](C:/Users/murilo_kerschbaum/.cursor/projects/c-Users-murilo-kerschbaum-Downloads-hotel-solid-hotel/assets/c__Users_murilo_kerschbaum_AppData_Roaming_Cursor_User_workspaceStorage_dd31f0bccd6a0cc4aa767c3e15fa001c_images_image-9531ab78-1529-4f4d-956c-a9893017c50d.png)

```mermaid
flowchart TB
  %% ===== DOMAIN =====
  subgraph DOMAIN["DOMAIN"]
    direction LR
    IQS["<<interface>><br/>IQuartoStrategy<br/>+ getNomeQuarto(): String"]
    IRR["<<interface>><br/>IReservaRepository<br/>+ salvar(r): void<br/>+ listarTodas(): List"]
    IN["<<interface>><br/>INotificacao<br/>+ notificar(d, m): void"]
    R["<<entity>><br/>Reserva<br/>- nomeCliente: String<br/>- dias: int<br/>- total: double"]
  end

  %% ===== SERVICE =====
  subgraph SERVICE["SERVICE"]
    direction TB
    RS["<<service>><br/>ReservaService<br/><br/>- repository: IReservaRepository<br/>- notificacao: INotificacao"]
  end

  %% ===== INFRA =====
  subgraph INFRA["INFRA"]
    direction LR
    QS["QuartoStandard<br/>Strategy<br/><br/>R$ 150,00 / dia"]
    QD["QuartoDeluxe<br/>Strategy<br/><br/>R$ 280,00 / dia"]
    QSU["QuartoSuite<br/>Strategy<br/><br/>R$ 500,00 / dia"]
    QC["QuartoChale<br/>Strategy<br/><br/>R$ 350,00 / dia<br/>+ OCP: novo sem editar"]
    RM["ReservaMemoriaRepository<br/><br/>- reservas: List<Reserva>"]
    EN["EmailNotification<br/><br/>notificar(dest, msg): void"]
  end

  %% ===== MAIN =====
  subgraph MAIN["MAIN"]
    M["Main<br/><br/>+ Injeção de dependência<br/>+ Menu Scanner interativo"]
  end

  %% Dependências centrais
  IQS --> R
  IRR --> RS
  IN --> RS
  R -.-> RS

  %% Implementações de infraestrutura
  QS -. implementa .-> IQS
  QD -. implementa .-> IQS
  QSU -. implementa .-> IQS
  QC -. implementa .-> IQS
  RM -. implementa .-> IRR
  EN -. implementa .-> IN

  %% Composition root
  M --> RS
  M -. cria .-> QS
  M -. cria .-> QD
  M -. cria .-> QSU
  M -. cria .-> QC
  M -. injeta .-> RM
  M -. injeta .-> EN

  %% Estilo visual aproximado da imagem
  style DOMAIN fill:#effaf0,stroke:#59a869,stroke-width:1px
  style SERVICE fill:#f7f0ff,stroke:#8d6ac8,stroke-width:1px
  style INFRA fill:#eef6ff,stroke:#5c8fdb,stroke-width:1px
  style MAIN fill:#fff1e8,stroke:#d58b63,stroke-width:1px
```

## Fluxo da Reserva

1. Usuário escolhe nome, dias e tipo de quarto no `Main`.
2. `Main` seleciona a estratégia (`IQuartoStrategy`) em tempo de execução.
3. `ReservaService` calcula valor e cria a entidade `Reserva`.
4. `ReservaService` salva em `IReservaRepository`.
5. `ReservaService` notifica via `INotificacao`.

## Como Executar

### 1) Compilar

No diretório raiz do projeto:

```bash
javac br/com/hotel/Main.java
```

### 2) Rodar

```bash
java br.com.hotel.Main
```

## Exemplo de Extensão (OCP)

Para adicionar um novo tipo de quarto:

1. Crie uma nova classe em `infra/strategy` implementando `IQuartoStrategy`.
2. Registre a opção no menu do `Main`.

Não é necessário alterar o `ReservaService`, mantendo o código fechado para modificação e aberto para extensão.

## Arquivo de Comparação

O arquivo `caos/HotelCaos.java` foi mantido para estudo, mostrando uma abordagem acoplada e difícil de manter. Use-o como referência de "antes e depois" da aplicação de SOLID.

