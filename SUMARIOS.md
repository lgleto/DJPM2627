# Sumários — Desenvolvimento de Jogos para Plataformas Móveis

Ano letivo 2026/2027. Período de 14 de setembro a 2 de dezembro de 2026.

## Horário
**segunda-feira**: 14h-17h
**quarta-feira**: 10h-13h

O dia 5 de outubro é feriado nacional (Implantação da República).

---

## 14/09/2026 — segunda-feira

**Título:** Apresentação da unidade curricular

**Descrição:** Apresentação dos objetivos, dos conteúdos programáticos, da metodologia e da avaliação. Enquadramento do desenvolvimento de aplicações para plataformas móveis.

## 16/09/2026 — quarta-feira

**Título:** Fundamentos da linguagem Kotlin

**Descrição:** Sintaxe de Kotlin: variáveis imutáveis e mutáveis, tipos e inferência de tipos, funções e parâmetros com valor por omissão. Estruturas de controlo de fluxo. Nulidade e chamadas seguras. Funções de ordem superior e lambdas.

## 21/09/2026 — segunda-feira

**Título:** Estrutura de uma aplicação com Jetpack Compose

**Descrição:** Projeto Android com Jetpack Compose. `Activity`, `setContent` e tema da aplicação. Primeiro ecrã composto dentro de um `Scaffold`.

## 23/09/2026 — quarta-feira

**Título:** Funções composable, estado e eventos

**Descrição:** Funções composable, previsualização e disposição de texto e botões em `Column` e `Row`. Estado com `remember` e `mutableStateOf`. Eventos de clique e lambdas passadas como parâmetro dos componentes.

## 28/09/2026 — segunda-feira

**Título:** Estado da interface e entrada numérica

**Descrição:** Estado da interface em Jetpack Compose, com `remember` e `mutableStateOf`, e recomposição do ecrã quando o estado muda. Tratamento de eventos de interação através de callbacks e atualização do valor apresentado.

## 30/09/2026 — quarta-feira

**Título:** Layout em grelha e lógica de operações

**Descrição:** Layouts em Jetpack Compose com `Column` e `Row`, distribuição do espaço e espaçamento. Uso do tema para personalizar componentes. Separação entre a interface e a lógica de negócio, com enumerados para representar operações. Operações binárias e unárias e reposição do estado.

## 05/10/2026 — segunda-feira

**Título:** Feriado

**Descrição:** Feriado da Implantação da República. Sem aula.

## 07/10/2026 — quarta-feira

**Título:** Execução do exemplo anterior

**Descrição:** Execução, pelos alunos, do exemplo da aula anterior: layouts em grelha, separação entre a interface e a lógica de negócio, e operações.

## 12/10/2026 — segunda-feira

**Título:** Listas lazy e modelos de dados

**Descrição:** Modelação de dados e apresentação de coleções com listas lazy (`LazyColumn`), compondo cada elemento a partir das propriedades do modelo.

## 14/10/2026 — quarta-feira

**Título:** Pedidos HTTP, ViewModel e imagens remotas

**Descrição:** Pedidos HTTP e interpretação de respostas JSON. Arquitetura com `ViewModel`, `StateFlow` e corrotinas para expor dados, estado de carregamento e erros. Carregamento assíncrono de imagens.

## 19/10/2026 — segunda-feira

**Título:** WebView e navegação entre ecrãs

**Descrição:** Visualização de conteúdo web com `WebView`. Navegação entre ecrãs com rotas e argumentos, incluindo a codificação de parâmetros passados na navegação.

## 21/10/2026 — quarta-feira

**Título:** Temas Material 3

**Descrição:** Temas Material 3, com paletas para modo claro e modo escuro. Recursos gráficos de ícones.

## 26/10/2026 — segunda-feira

**Título:** Barra superior e partilha com Intent

**Descrição:** Barra superior da aplicação e navegação para trás na pilha de ecrãs. Intents implícitos para partilhar conteúdo com outras aplicações.

## 28/10/2026 — quarta-feira

**Título:** Navegação inferior e organização em pacotes

**Descrição:** Organização do código em pacotes por responsabilidade. Barra de navegação inferior e navegação entre destinos, com passagem de parâmetros para filtrar os dados apresentados.

## 02/11/2026 — segunda-feira

**Título:** Autenticação e sessão do utilizador

**Descrição:** Formulário com campos de texto e estado num `StateFlow`. Autenticação por email e palavra-passe com Firebase Authentication. Verificação da sessão já existente e terminar sessão. Navegação entre o ecrã de autenticação e o ecrã seguinte.

## 04/11/2026 — quarta-feira

**Título:** Não houve aula

**Descrição:** Não houve aula.

## 09/11/2026 — segunda-feira

**Título:** Consultas e listeners no Firestore

**Descrição:** Escrita do documento do utilizador autenticado no Cloud Firestore. Consulta de uma coleção filtrada e escuta de alterações com snapshot listener. Apresentação dos documentos recebidos numa lista e criação de um documento novo.

## 11/11/2026 — quarta-feira

**Título:** Subcoleções e atualização de documentos

**Descrição:** Modelos de dados para o Firestore, com o identificador do documento excluído da serialização. Subcoleções: criar, ler e atualizar documentos. Navegação com o identificador do documento passado como argumento da rota.

## 16/11/2026 — segunda-feira

**Título:** Navegação

**Descrição:** Navegação e argumentos para passar na navegação. Argumentos opcionais nas rotas de navegação. Distinção entre um argumento ausente e um argumento com valor.

## 18/11/2026 — quarta-feira

**Título:** Execução de exemplo

**Descrição:** Execução, pelos alunos, de mini projecto com firebase.

## 23/11/2026 — segunda-feira

**Título:** Game Loop

**Descrição:** Recursos gráficos da aplicação: imagens em drawable para desenho no ecrã. Criação de game loop com recurso a `SurfaceView`.

## 25/11/2026 — quarta-feira

**Título:** Sprites e vista desenhada no ecrã

**Descrição:** Orientação do ecrã e modo imersivo. Desenho 2D com canvas, bitmaps e sprites. Integração de uma `SurfaceView` no Jetpack Compose através de `AndroidView`.

## 30/11/2026 — segunda-feira

**Título:** Ciclo de jogo, colisão e toque

**Descrição:** Ciclo de jogo numa thread. Colisão por interseção de retângulos. Áudio com `SoundPool`. Desenho de texto no canvas. Eventos de toque com `MotionEvent`.

## 02/12/2026 — quarta-feira

**Título:** Clean architecture e injeção de dependências

**Descrição:** Camada de repositórios. Injeção de dependências com Hilt. `Flow` e `callbackFlow`. Estado de uma operação com um tipo selado de resultado: carregamento, sucesso e erro.
