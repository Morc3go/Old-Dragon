# Old Dragon — Criador e Gerenciador de Fichas (Android)

Aplicativo Android nativo desenvolvido em **Kotlin** com **Jetpack Compose** e **Room Database** para criação, cálculo automático e armazenamento local de fichas de personagens do sistema de RPG de mesa **Old Dragon**.

## Funcionalidades

- **Fluxo guiado em 5 etapas** para criação de personagens:
  1. **Identificação:** definição do nome do aventureiro.
  2. **Sistema de Atributos:** suporte aos três modos clássicos de rolagem:
     - *Tradicional:* `3d6` em ordem fixa.
     - *Heroico:* `4d6` descartando o menor dado.
     - *Distribuível (Livre):* `3d6` com permutação interativa dos valores rolados entre os seis atributos.
  3. **Raça:** *Humano*, *Elfo*, *Anão* e *Halfling*, com aplicação imutável de modificadores raciais, deslocamento, infravisão e talentos raciais.
  4. **Classe:** *Guerreiro*, *Clérigo*, *Mago* e *Ladrão*, com verificação automática de pré-requisitos de atributo principal, dados de vida, equipamentos permitidos e jogadas de proteção.
  5. **Ficha Completa:** cálculo automático de **Pontos de Vida (PV)**, **Classe de Armadura (CA)**, **Bônus de Ataque (BA)** e persistência local em banco SQLite via **Room**.
- **Gerenciamento de fichas salvas:** listagem reativa com `StateFlow` / `Flow`, visualização detalhada com modificadores e exclusão com confirmação.

## Arquitetura e Tecnologias

O projeto segue separação em camadas (**Clean Architecture + MVVM**):

- **Linguagem:** Kotlin 1.9 (`compileSdk 34`, `minSdk 24`)
- **UI:** Jetpack Compose + Material 3 (suporte a tema claro e escuro)
- **Estado & Ciclo de Vida:** `AndroidViewModel` + `Kotlin Coroutines` + `StateFlow`
- **Persistência Local:** Room Database `2.6.1` com processamento de anotações via **KSP**
- **Testes Unitários:** JUnit 4 validando cálculos de modificadores, imutabilidade racial, permutação de atributos e regras de ficha (`app/src/test/`)

```text
app/src/main/java/com/olddragon/app/
├── data/          # Room Database, PersonagemEntity, PersonagemDao e Repository
├── domain/        # Modelos de domínio, Raças, Classes e Sistemas de Rolagem
└── presentation/  # Telas Compose, Componentes de etapas, Tema e ViewModel
```

## Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/Morc3go/Old-Dragon.git
   ```
2. Abra a pasta no **Android Studio** (o arquivo `local.properties` com o caminho do Android SDK será gerado automaticamente pela IDE).
3. Sincronize o Gradle e execute no emulador ou dispositivo físico (`API 24+`).
4. Para rodar os testes unitários de domínio via terminal:
   ```bash
   ./gradlew testDebugUnitTest
   ```
