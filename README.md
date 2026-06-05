# RH Connect — Employee Experience Platform

> Portal central do colaborador. Comunicados, vagas internas, aplicativos corporativos e gestão de perfil — tudo em um app Android nativo de nível enterprise.

---

## Visão Geral

**RH Connect** é um aplicativo Android nativo construído com as tecnologias mais modernas do ecossistema Android. A identidade visual combina o feed fluido do Instagram, a densidade de informação do LinkedIn e a confiabilidade de plataformas como Workday e SAP Fiori — com glassmorphism, micro animações e dark mode nativos.

---

## Stack Técnica

| Camada | Tecnologia |
|---|---|
| Linguagem | Kotlin 2.0 |
| UI | Jetpack Compose + Material Design 3 |
| Arquitetura | Clean Architecture + MVVM |
| DI | Hilt |
| Reatividade | Coroutines + Flow / StateFlow |
| Banco local | Room |
| Rede | Retrofit + OkHttp |
| Imagens | Coil |
| Push | Firebase Cloud Messaging |
| Segurança | EncryptedSharedPreferences + SSL Pinning |
| Build | Gradle Kotlin DSL + Version Catalog |

---

## Arquitetura

```
app/
└── src/main/java/br/com/apprh/
    ├── core/               # Infra transversal
    │   ├── di/             # Módulos Hilt (Network, Database, Repository)
    │   ├── network/        # Interceptors, NetworkResult<T>
    │   ├── security/       # SecureStorage (EncryptedSharedPreferences)
    │   ├── utils/          # CpfUtils, DateUtils, Extensions
    │   ├── mock/           # MockData — dados realistas para modo debug
    │   └── fcm/            # FirebaseMessagingService
    │
    ├── domain/             # Regras de negócio puras (sem Android)
    │   ├── model/          # User, Post, Job, CorporateApp, Notification
    │   ├── repository/     # Interfaces de repositório
    │   └── usecase/        # Casos de uso (Login, GetFeed, GetJobs, GetProfile…)
    │
    ├── data/               # Implementações de infra
    │   ├── local/          # Room (Entities, DAOs, AppDatabase)
    │   ├── remote/         # Retrofit (APIs, DTOs)
    │   └── repository/     # Implementações dos repositórios
    │
    └── presentation/
        ├── designsystem/   # Tema, tipografia, cores, formas, componentes
        ├── navigation/     # AppNavigation, Screen sealed class
        └── screens/        # 11 telas + ViewModels
            ├── splash/
            ├── login/
            ├── home/       # Feed + NewsDetail
            ├── apps/       # Hub de aplicativos corporativos
            ├── jobs/       # Listagem + JobDetail
            ├── profile/    # Perfil + EditProfile
            ├── settings/
            └── notifications/
```

---

## Telas

| # | Tela | Descrição |
|---|---|---|
| 1 | Splash | Logo animado com transição de fade + pulse |
| 2 | Login | CPF + data de nascimento, máscaras automáticas, validação elegante |
| 3 | Home Feed | Stories corporativos + feed com like, favorito, share |
| 4 | Detalhe da Notícia | Leitura imersiva com ações |
| 5 | Hub de Aplicativos | Grid com categorias, badges de pendência, pesquisa |
| 6 | Vagas Internas | Lista com filtros, indicador de match com IA |
| 7 | Detalhe da Vaga | Requisitos, benefícios, candidatura rápida |
| 8 | Perfil | Visão social com competências e conquistas |
| 9 | Editar Perfil | Formulário completo de dados pessoais e endereço |
| 10 | Configurações | Notificações, tema claro/escuro, conta |
| 11 | Notificações | Centro de notificações com marcação de lida |

---

## Design System

### Paleta de Cores

```
Azul Navy     #172554 → #1E3A8A → #2563EB
Neon Accent   #0EA5E9 → #38BDF8
Sucesso       #10B981
Alerta        #F59E0B
Erro          #EF4444
```

### Componentes

- `RhButton` — botão com gradiente + loading state
- `RhTextField` — campo com validação animada
- `PostCard` — card do feed com ações
- `StoryCard` — stories com ring gradient
- `JobCard` — vaga com match indicator
- `AppCard` — ícone de app com badge
- `SkeletonLoader` — shimmer animado para loading states

---

## Configuração

### Pré-requisitos

- Android Studio Hedgehog (2023.1.1) ou superior
- JDK 17
- Android SDK 35

### 1. Clonar e abrir

```bash
git clone https://github.com/sua-empresa/rh-connect-android.git
cd rh-connect-android
```

Abra o projeto no Android Studio.

### 2. Firebase

Substitua `app/google-services.json` com o arquivo do seu projeto Firebase (Console → Configurações do projeto → Google Services).

### 3. Build de desenvolvimento (modo mock)

O build `debug` usa `BuildConfig.USE_MOCK = true`, que injeta dados reais simulados sem necessidade de backend. As credenciais mock são:

- **CPF:** `123.456.789-01`
- **Data de nascimento:** `15/05/1990`

### 4. Apontar para seu backend

Em `app/build.gradle.kts`, ajuste `BASE_URL`:

```kotlin
buildConfigField("String", "BASE_URL", "\"https://sua-api.com.br/v1/\"")
```

Para produção, troque os pinos de SSL em `network_security_config.xml`.

---

## Integração Futura

| Sistema | Status | Estratégia |
|---|---|---|
| SAP SuccessFactors / HCM | Planejado | Adaptar DTOs para API OData v4 |
| Active Directory / LDAP | Planejado | Substituir login CPF+nascimento por OAuth2 ADFS |
| Microsoft 365 | Planejado | Deep link para Teams/Outlook via Intent |
| Ponto eletrônico | Em andamento | Módulo no Hub de Apps |
| Holerite | Em andamento | Módulo no Hub de Apps |

---

## Segurança

- **JWT** — tokens armazenados em `EncryptedSharedPreferences` (AES-256-GCM)
- **SSL Pinning** — configurado via `network_security_config.xml`
- **Refresh token** — renovação automática com `AuthInterceptor`
- **Logs** — `HttpLoggingInterceptor.Level.BODY` apenas em debug
- **Backup desativado** para dados sensíveis (`data_extraction_rules.xml`)
- **ProGuard** — regras completas para release

---

## Contribuindo

1. `git checkout -b feature/nome-da-feature`
2. Siga o padrão Clean Architecture — toda regra de negócio fica em `domain/`
3. Use `NetworkResult<T>` para wrapping de respostas
4. Adicione mock correspondente em `MockData.kt`
5. Abra um Pull Request descrevendo a mudança

---

## Licença

Propriedade da empresa. Uso interno. Todos os direitos reservados.
