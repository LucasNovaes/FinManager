# FinManager

Aplicativo Android para acompanhamento de investimentos, definição de meta financeira e visualização da composição da carteira por categoria.

O projeto foi construído com **Kotlin**, **Jetpack Compose** e organização em camadas inspirada em **MVVM**, com separação entre `ui`, `viewmodel`, `domain` e `data`.

## Visão geral

O FinManager tem como objetivo centralizar investimentos e mostrar, de forma visual, quanto da meta já foi atingido.

A tela principal permite:

- visualizar o total investido no centro de um anel;
- dividir o anel por categoria de investimento;
- comparar o total acumulado com uma meta;
- exibir a parte restante da meta como área neutra do círculo;
- ajustar a meta por campo de texto ou slider;
- adicionar novos investimentos manualmente;
- filtrar os itens por categoria ao tocar nos chips;
- acompanhar valores com uma interface moderna, com gradientes, sombras e animações.

## Funcionalidades atuais

### 1. Meta de investimentos
- definição de meta por campo de texto;
- ajuste rápido por slider;
- exibição da meta atual formatada em moeda.

### 2. Visualização por categorias
- componente visual `GoalCategoryRing`;
- total investido exibido no centro do anel;
- segmentos coloridos por categoria;
- parte neutra do anel representando o valor que falta para atingir a meta;
- animação de entrada dos segmentos;
- animação do valor central com contador progressivo.

### 3. Interação com categorias
- chips com cor e percentual por categoria;
- toque no chip para destacar/filtrar uma categoria no anel e na lista;
- indicação visual da categoria selecionada.

### 4. Cadastro manual de investimento
- campo para instituição;
- campo para valor;
- seleção de categoria;
- inclusão do item na lista.

### 5. Persistência local
A base do projeto já possui uma camada local com:
- `RoomDatabase`;
- `Dao` para investimentos;
- entidade local para armazenamento;
- mapper entre entidade local e entidade de domínio;
- repositório para abstração do acesso aos dados.

## Stack utilizada

- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **Android ViewModel**
- **StateFlow**
- **Kotlin Coroutines**
- **Room**
- **Gradle Kotlin DSL**

## Requisitos do projeto

Com base na configuração atual do código:

- **Min SDK:** 24
- **Target SDK:** 36
- **Compile SDK:** 36
- **Java:** 11

## Arquitetura

O projeto está organizado em camadas para manter responsabilidades separadas.

### `ui`
Responsável pelos componentes visuais e telas.

Exemplos:
- `MainScreen`
- `GoalCategoryRing`
- `AppCard`
- tema do app

### `viewmodel`
Responsável por expor o estado da tela e reagir às interações do usuário.

Exemplos:
- `HomeViewModel`
- `HomeUiState`

### `domain`
Responsável pelas entidades e regras de negócio mais centrais.

Exemplos:
- `InvestmentEntity`
- `CategoryEnum`
- `GetInvestmentsUsecase`

### `data`
Responsável por acesso a dados, persistência local, datasource, repositório e mapeamentos.

Exemplos:
- `InvestmentRepository`
- `LocalInvestmentDatasource`
- `InvestmentDao`
- `FinManagerDatabase`
- `InvestmentLocalEntity`
- `InvestmentMapper`

## Fluxo simplificado

```text
UI (Compose)
   ↓
HomeViewModel
   ↓
GetInvestmentsUsecase
   ↓
InvestmentRepository
   ↓
LocalInvestmentDatasource
   ↓
Room / DAO / Banco local
```

## Estrutura de pastas

```text
FinManager/
├── app/
│   ├── src/main/java/com/example/finmanager/
│   │   ├── data/
│   │   │   ├── datasources/
│   │   │   ├── local/
│   │   │   │   ├── dao/
│   │   │   │   ├── database/
│   │   │   │   └── entities/
│   │   │   ├── mappers/
│   │   │   ├── models/
│   │   │   └── repositories/
│   │   ├── domain/
│   │   ├── ui/
│   │   │   ├── components/
│   │   │   ├── model/
│   │   │   ├── screen/
│   │   │   └── theme/
│   │   ├── utils/
│   │   ├── viewmodel/
│   │   └── MainActivity.kt
│   └── src/test/
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Modelos principais

### `InvestmentEntity`
Entidade de domínio usada pela aplicação:
- `id`
- `institutionName`
- `amount`
- `imageUrl`
- `category`

### `InvestmentLocalEntity`
Entidade local usada para persistência.

Atualmente inclui:
- `id` com `autoGenerate = true`;
- nome da instituição;
- valor salvo localmente;
- imagem;
- categoria.

### Categorias disponíveis
As categorias hoje definidas em `CategoryEnum` são:
- `CDI`
- `CRIPTO`
- `CDB`
- `LCA`
- `LCI`
- `OTHER`

## Componente visual de destaque: `GoalCategoryRing`

O `GoalCategoryRing` é o principal componente visual do projeto.

Ele foi pensado para:
- mostrar o total investido no centro;
- distribuir os investimentos por categoria em segmentos do anel;
- usar gradientes diferentes para cada categoria;
- representar o restante da meta em cor neutra;
- animar a entrada dos segmentos;
- animar o valor central;
- permitir filtro por categoria via chips interativos.

## Como executar o projeto

### 1. Clonar o repositório
```bash
git clone https://github.com/LucasNovaes/FinManager.git
cd FinManager
```

### 2. Abrir no Android Studio
Abra a pasta do projeto no Android Studio e aguarde a sincronização do Gradle.

### 3. Executar no emulador ou dispositivo físico
Você pode executar o app diretamente pela IDE ou pelo terminal:

```bash
./gradlew assembleDebug
```

Se quiser instalar em um dispositivo conectado com `adb` configurado:

```bash
./gradlew installDebug
```

## Testes

O projeto possui teste unitário para a regra de cálculo do anel em:

- `app/src/test/java/com/example/finmanager/ui/model/GoalRingCalculatorTest.kt`

Para rodar os testes unitários:

```bash
./gradlew testDebugUnitTest
```

## Pontos de evolução

Algumas evoluções naturais para o projeto:

- injeção de dependência com Hilt ou Koin;
- criação de tela de edição e remoção de investimentos;
- persistência completa da meta do usuário;
- melhoria do fluxo de inicialização do banco e providers do ViewModel;
- suporte a mais relatórios e indicadores financeiros;
- testes de UI com Compose;
- internacionalização e formatação monetária por localidade.

## Status

Projeto em evolução, com foco em:
- visualização de metas;
- organização por categoria;
- persistência local;
- refinamento da arquitetura.

## Autor

Desenvolvido por **Lucas Novaes**.

