# Contador Interativo | Interactive Counter

Um aplicativo Android moderno e intuitivo que permite ao usuário gerenciar um contador com funcionalidades como incremento/decremento dinâmico e confirmação de reset.

A modern and intuitive Android application that allows users to manage a counter with features such as dynamic increment/decrement and reset confirmation.

---

# 📖 DOCUMENTAÇÃO EM PORTUGUÊS

## 📱 Descrição do Aplicativo

O **Contador Interativo** é um aplicativo desenvolvido em Kotlin para a plataforma Android. Ele oferece uma interface simples e amigável para que o usuário possa incrementar, decrementar e zerar um contador, com a possibilidade de personalizar o valor de ajuste conforme suas necessidades.

## ✨ Recursos Implementados

### 1. **Título da Aplicação**
- Exibe "Contador Interativo" no topo da tela
- Texto em negrito com tamanho de 28sp

### 2. **Contador Principal**
- Exibe o valor atual do contador de forma destacada
- Tamanho de fonte de 72sp em negrito
- Atualizado em tempo real conforme as operações

### 3. **Botão de Aumentar (+)**
- Cor verde
- Aumenta o contador de acordo com o valor de ajuste configurado

### 4. **Botão de Diminuir (-)**
- Cor vermelha
- Diminui o contador de acordo com o valor de ajuste configurado

### 5. **Caixa de Texto para Valor de Ajuste**
- Permite que o usuário escolha o valor de incremento/decremento
- Valor padrão: 1
- Aceita apenas números
- Posicionada entre os botões + e - e o botão Zerar

### 6. **Botão de Resetar (Zerar)**
- Cor cinza
- Centralizado na parte inferior da tela
- Exibe um AlertDialog de confirmação antes de zerar o contador
- Mensagem: "Deseja realmente zerar o contador?"
- Opções: "Sim" (reseta) ou "Não" (cancela)

### 7. **Internacionalização (i18n)**
- Todos os textos estão externalizados no arquivo `strings.xml`
- Sem strings hardcoded no código Java/Kotlin

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Kotlin
- **Framework**: Android SDK
- **Biblioteca de UI**: Android Jetpack (ConstraintLayout, AppCompat)
- **IDE**: Android Studio
- **Gradle**: Para build e gerenciamento de dependências

## 📋 Pré-requisitos

Para executar este projeto, você precisará de:

- **Android Studio** (versão 4.0 ou superior)
- **SDK do Android** (mínimo API 24)
- **Java Development Kit (JDK)** (versão 11 ou superior)
- **Gradle** (incluído no Android Studio)

## 🚀 Instruções de Execução

### 1. **Clonar o Repositório**

```bash
git clone https://github.com/AlexssanderCastro/MyContador.git
```

### 2. **Abrir o Projeto no Android Studio**

- Abra o Android Studio
- Clique em **File** → **Open**
- Navegue até a pasta do projeto `MyContador` e clique em **OK**
- O Gradle fará o sync automático das dependências

### 3. **Configurar o Emulador ou Dispositivo**

#### Opção A: Usando um Emulador
- No Android Studio, clique em **AVD Manager** (ícone de telefone com Android)
- Crie um novo dispositivo virtual ou use um existente
- Selecione uma imagem do sistema (mínimo Android 7.0 - API 24)
- Clique em **Play** para iniciar o emulador

#### Opção B: Usando um Dispositivo Real
- Conecte seu dispositivo Android ao computador via USB
- Ative o **Modo de Desenvolvedor** no dispositivo
- Ative **Depuração USB** nas opções de desenvolvedor
- Aceite a janela de permissão que aparecerá no dispositivo

### 4. **Compilar e Executar**

**Dentro do Android Studio:**
- Clique em **Run** → **Run 'app'** (ou pressione Shift + F10)
- Selecione o emulador ou dispositivo conectado
- O aplicativo será compilado e instalado automaticamente

### 5. **Usar o Aplicativo**

1. Após a instalação, o app será aberto automaticamente
2. Você verá:
   - **Título**: "Contador Interativo" no topo
   - **Contador**: Mostrando "0" como valor inicial
   - **Campo de Valor**: "Valor de ajuste: 1"
   - **Botões**: "+" (verde) e "-" (vermelho)
   - **Botão Zerar**: "Zerar" (cinza)

3. **Funcionamento**:
   - Digite um número no campo "Valor de ajuste" (ex: 5)
   - Clique no botão **+** para aumentar o contador em 5
   - Clique no botão **-** para diminuir o contador em 5
   - Clique em **Zerar** para resetar o contador (aparecerá um AlertDialog pedindo confirmação)

---

# 📖 DOCUMENTATION IN ENGLISH

## 📱 Application Description

The **Interactive Counter** is an application developed in Kotlin for the Android platform. It offers a simple and user-friendly interface for users to increment, decrement, and reset a counter, with the ability to customize the adjustment value according to their needs.

## ✨ Implemented Features

### 1. **Application Title**
- Displays "Interactive Counter" at the top of the screen
- Bold text with size 28sp

### 2. **Main Counter**
- Displays the current counter value prominently
- Font size of 72sp in bold
- Updated in real-time according to operations

### 3. **Increase Button (+)**
- Green color
- Increases the counter according to the configured adjustment value

### 4. **Decrease Button (-)**
- Red color
- Decreases the counter according to the configured adjustment value

### 5. **Text Box for Adjustment Value**
- Allows the user to choose the increment/decrement value
- Default value: 1
- Accepts only numbers
- Positioned between the + and - buttons and the Reset button

### 6. **Reset Button (Clear)**
- Gray color
- Centered in the lower part of the screen
- Displays an AlertDialog for confirmation before clearing the counter
- Message: "Do you really want to reset the counter?"
- Options: "Yes" (resets) or "No" (cancels)

### 7. **Internationalization (i18n)**
- All texts are externalized in the `strings.xml` file
- No hardcoded strings in Java/Kotlin code

## 🛠️ Technologies Used

- **Language**: Kotlin
- **Framework**: Android SDK
- **UI Library**: Android Jetpack (ConstraintLayout, AppCompat)
- **IDE**: Android Studio
- **Gradle**: For build and dependency management

## 📋 Prerequisites

To run this project, you will need:

- **Android Studio** (version 4.0 or higher)
- **Android SDK** (minimum API 24)
- **Java Development Kit (JDK)** (version 11 or higher)
- **Gradle** (included in Android Studio)

## 🚀 Execution Instructions

### 1. **Clone the Repository**

```bash
git clone https://github.com/AlexssanderCastro/MyContador.git
```

### 2. **Open the Project in Android Studio**

- Open Android Studio
- Click on **File** → **Open**
- Navigate to the project folder `MyContador` and click **OK**
- Gradle will automatically sync the dependencies

### 3. **Configure the Emulator or Device**

#### Option A: Using an Emulator
- In Android Studio, click on **AVD Manager** (phone with Android icon)
- Create a new virtual device or use an existing one
- Select a system image (minimum Android 7.0 - API 24)
- Click **Play** to start the emulator

#### Option B: Using a Real Device
- Connect your Android device to the computer via USB
- Enable **Developer Mode** on the device
- Enable **USB Debugging** in developer options
- Accept the permission window that appears on the device

### 4. **Build and Run**

**Inside Android Studio:**
- Click on **Run** → **Run 'app'** (or press Shift + F10)
- Select the emulator or connected device
- The application will be compiled and installed automatically

### 5. **Using the Application**

1. After installation, the app will open automatically
2. You will see:
   - **Title**: "Interactive Counter" at the top
   - **Counter**: Showing "0" as initial value
   - **Value Field**: "Adjustment value: 1"
   - **Buttons**: "+" (green) and "-" (red)
   - **Reset Button**: "Reset" (gray)

3. **How it works**:
   - Type a number in the "Adjustment value" field (e.g., 5)
   - Click the **+** button to increase the counter by 5
   - Click the **-** button to decrease the counter by 5
   - Click **Reset** to reset the counter (an AlertDialog will appear asking for confirmation)

