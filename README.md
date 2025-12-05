# 📋 Lista de Compras

![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-24%2B-green?logo=android&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-orange)
![Target SDK](https://img.shields.io/badge/Target%20SDK-35-brightgreen)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2024.09.00-purple?logo=jetpack-compose)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)
![Platform](https://img.shields.io/badge/Platform-Android-lightgrey?logo=android)

Um aplicativo Android moderno e intuitivo para gerenciar suas listas de compras, desenvolvido com Kotlin e Jetpack Compose.

## 📱 Sobre o Projeto

O **Lista de Compras** é um aplicativo mobile que permite aos usuários criar e gerenciar suas listas de compras de forma simples e eficiente. Com uma interface moderna e responsiva, você pode adicionar itens, definir quantidades e preços, marcar itens como comprados e acompanhar o valor total da sua compra.

## ✨ Funcionalidades

- ➕ **Adicionar Itens**: Adicione produtos à sua lista com nome, quantidade e preço
- ✅ **Marcar como Comprado**: Marque itens que já foram adquiridos
- ✏️ **Editar Itens**: Modifique informações de itens existentes
- 🗑️ **Remover Itens**: Delete itens que não são mais necessários
- 📊 **Resumo Financeiro**: Visualize o valor total da lista e o valor já gasto
- 💰 **Cálculo Automático**: Cálculo automático do valor total por item e da lista completa

## 🛠️ Tecnologias Utilizadas

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - Framework de UI declarativa
- **Material Design 3** - Design system moderno
- **Android Architecture Components**:
  - ViewModel - Gerenciamento de estado da UI
  - StateFlow - Reatividade e observação de dados
  - Lifecycle - Gerenciamento do ciclo de vida
- **Coroutines** - Programação assíncrona

## 📋 Requisitos

- **Android Studio** Hedgehog | 2023.1.1 ou superior
- **JDK 11** ou superior
- **Android SDK**:
  - MinSdk: 24 (Android 7.0 - Nougat)
  - TargetSdk: 35
  - CompileSdk: 35
- **Gradle** 8.10.1 ou superior

## 🚀 Como Executar

1. **Clone o repositório**
   ```bash
   git clone https://github.com/seu-usuario/lista-de-compras.git
   cd lista-de-compras
   ```

2. **Abra o projeto no Android Studio**
   - Abra o Android Studio
   - Selecione "Open an Existing Project"
   - Navegue até a pasta do projeto e selecione-a

3. **Sincronize o projeto**
   - O Android Studio irá sincronizar automaticamente as dependências do Gradle
   - Aguarde a conclusão da sincronização

4. **Execute o aplicativo**
   - Conecte um dispositivo Android ou inicie um emulador
   - Clique em "Run" (▶️) ou pressione `Shift + F10`

## 📦 Estrutura do Projeto

```
app/src/main/java/com/aronalvarenga/listadecompras/
├── data/
│   └── ShoppingItem.kt          # Modelo de dados do item
├── ui/
│   ├── components/
│   │   ├── AddItemForm.kt       # Formulário de adicionar item
│   │   ├── EditItemDialog.kt    # Diálogo de edição
│   │   ├── ShoppingItemRow.kt   # Linha do item na lista
│   │   └── SummaryCard.kt       # Card de resumo financeiro
│   ├── screen/
│   │   └── ShoppingListScreen.kt # Tela principal
│   ├── theme/
│   │   ├── Color.kt             # Cores do tema
│   │   ├── Theme.kt             # Configuração do tema
│   │   └── Type.kt              # Tipografia
│   └── viewmodel/
│       └── ShoppingListViewModel.kt # ViewModel da lista
└── MainActivity.kt              # Activity principal
```

## 🏗️ Arquitetura

O projeto segue a arquitetura **MVVM (Model-View-ViewModel)**:

- **Model**: `ShoppingItem` - Representa os dados do item de compra
- **View**: Componentes Compose (`ShoppingListScreen`, `AddItemForm`, etc.)
- **ViewModel**: `ShoppingListViewModel` - Gerencia o estado e a lógica de negócio

### Fluxo de Dados

```
View (Compose) ←→ ViewModel ←→ StateFlow ←→ Model
```

O ViewModel utiliza `StateFlow` para gerenciar o estado reativo da lista de itens, garantindo atualizações automáticas da UI quando os dados mudam.

## 📝 Funcionalidades Detalhadas

### Adicionar Item
- Validação de campos obrigatórios
- Cálculo automático do valor total (quantidade × preço)
- Limpeza automática do formulário após adicionar

### Gerenciar Itens
- Toggle de status de comprado/não comprado
- Edição inline através de diálogo
- Remoção com confirmação visual

### Resumo Financeiro
- **Valor Total**: Soma de todos os itens da lista
- **Valor Gasto**: Soma apenas dos itens marcados como comprados

## 🎨 Interface

O aplicativo utiliza **Material Design 3** para uma experiência visual moderna e consistente:
- Design limpo e minimalista
- Navegação intuitiva
- Feedback visual para ações do usuário
- Suporte a temas claro/escuro (preparado)

## 🧪 Testes

O projeto inclui estrutura para testes:
- **Testes Unitários**: `app/src/test/java/`
- **Testes de Interface**: `app/src/androidTest/java/`

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## 👤 Autor

**Aron Alvarenga**

## 🤝 Contribuindo

Contribuições são sempre bem-vindas! Sinta-se à vontade para:

1. Fazer um Fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abrir um Pull Request

## 📮 Contato

Para dúvidas, sugestões ou problemas, abra uma [issue](https://github.com/aron-alvarenga/lista-de-compras-app-mobile/issues) no repositório.

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

