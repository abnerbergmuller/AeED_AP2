# RELATÓRIO TÉCNICO
## Implementação de Estruturas de Dados com Listas Ligadas

**Aluno:** Abner Bergmüller

**Disciplina:** Algoritmos e Estruturas de Dados

---

## 1. INTRODUÇÃO

A implementação manual de estruturas de dados é fundamental para compreender como os dados são organizados e manipulados na memória do computador. Ao construir pilhas, filas e listas ligadas sem bibliotecas prontas, é necessário dominar conceitos essenciais como gerenciamento de memória e manipulação de ponteiros. O uso de ponteiros permite criar estruturas dinâmicas, onde os dados são alocados conforme a necessidade, evitando desperdício de memória e possibilitando operações eficientes. Este trabalho apresenta a implementação de três aplicações práticas utilizando diferentes tipos de listas ligadas, demonstrando a aplicabilidade dessas estruturas em cenários reais.

---

## 2. IMPLEMENTAÇÃO

### 2.1 Exercício 1: Sistema de Gerenciamento de Cafeteria

#### Estrutura do Nó
```java
class No {
    String pedido;
    No proximo;
}
```

#### Casos Críticos Tratados

**Pilha - Inserção em pilha vazia (push):**
```java
if (topo == null) {
    topo = novoNo;  // Primeiro elemento vira o topo
}
```

**Pilha - Remoção deixando pilha vazia (pop):**
```java
if (topo == null) {
    return null;  // Não há elementos para remover
}
```

**Fila - Inserção em fila vazia (enqueue):**
```java
if (fim == null) {
    inicio = novoNo;  // Ambos início e fim apontam para o mesmo nó
    fim = novoNo;
}
```

**Fila - Remoção do último elemento (dequeue):**
```java
inicio = inicio.proximo;
if (inicio == null) {
    fim = null;  // Fila ficou vazia, atualiza o fim também
}
```

#### Funcionalidades Implementadas
1. Adicionar Novo Pedido (enqueue na fila)
2. Atender Pedido (dequeue da fila)
3. Cancelar Pedido (dequeue da fila + push na pilha)
4. Restaurar Pedido (pop da pilha + enqueue na fila)
5. Imprimir Pedidos Pendentes
6. Imprimir Pedidos Cancelados

---

### 2.2 Exercício 2: Gerenciador de Músicas (Lista Duplamente Ligada)

#### Estrutura do Nó
```java
class NoMusica {
    String titulo;
    String artista;
    String album;
    int duracao;
    NoMusica proximo;
    NoMusica anterior;  // Ponteiro adicional para navegação reversa
}
```

#### Casos Críticos Tratados

**Inserção na posição - Lista vazia:**
```java
if (cabeca == null) {
    cabeca = novaMusica;
    cauda = novaMusica;
    atual = novaMusica;
}
```

**Remoção do único elemento:**
```java
if (temp == cabeca && temp == cauda) {
    cabeca = null;
    cauda = null;
    atual = null;
}
```

**Remoção da cabeça:**
```java
if (temp == cabeca) {
    cabeca = cabeca.proximo;
    cabeca.anterior = null;  // Remove o ponteiro reverso
}
```

**Remoção da cauda:**
```java
if (temp == cauda) {
    cauda = cauda.anterior;
    cauda.proximo = null;  // Remove o ponteiro para frente
}
```

**Remoção de elemento no meio:**
```java
temp.anterior.proximo = temp.proximo;  // Conecta o anterior ao próximo
temp.proximo.anterior = temp.anterior;  // Conecta o próximo ao anterior
```

#### Funcionalidades Implementadas
1. Navegação (próxima/anterior música)
2. Ordenação por título ou artista (Bubble Sort)
3. Tocar música (exibir detalhes)
4. Adicionar música (início/fim/posição específica)
5. Remover música por título
6. Listar todas as músicas
7. Buscar música por título (funcionalidade bônus)

#### Algoritmo de Ordenação
Foi utilizado o **Bubble Sort** adaptado para listas ligadas, trocando os dados dos nós ao invés de reordenar os ponteiros:

```java
while (temp.proximo != null) {
    if (temp.titulo.compareToIgnoreCase(temp.proximo.titulo) > 0) {
        // Troca os dados entre os nós
        String tituloTemp = temp.titulo;
        temp.titulo = temp.proximo.titulo;
        temp.proximo.titulo = tituloTemp;
        // (e assim para os outros atributos)
    }
}
```

---

### 2.3 Exercício 3: Carrossel de Anúncios (Lista Circular)

#### Estrutura do Nó
```java
class NoAnuncio {
    int id;
    String nomeEmpresa;
    String descricao;
    int exibicoes;  // Contador bônus
    NoAnuncio proximo;
}
```

#### Característica Principal: Circularidade
O último nó sempre aponta para o primeiro:
```java
novoAnuncio.proximo = cabeca;  // Fecha o círculo
```

#### Casos Críticos Tratados

**Inserção no carrossel vazio:**
```java
if (cabeca == null) {
    cabeca = novoAnuncio;
    novoAnuncio.proximo = cabeca;  // Aponta para si mesmo
    atual = cabeca;
}
```

**Inserção no carrossel com elementos:**
```java
NoAnuncio temp = cabeca;
while (temp.proximo != cabeca) {  // Percorre até o último
    temp = temp.proximo;
}
temp.proximo = novoAnuncio;  // Conecta o último ao novo
novoAnuncio.proximo = cabeca;  // Novo aponta para o início
```

**Remoção do único elemento:**
```java
if (temp == cabeca && temp.proximo == cabeca) {
    cabeca = null;
    atual = null;
}
```

**Remoção da cabeça:**
```java
NoAnuncio ultimo = cabeca;
while (ultimo.proximo != cabeca) {
    ultimo = ultimo.proximo;
}
cabeca = cabeca.proximo;
ultimo.proximo = cabeca;  // Mantém a circularidade
```

**Percorrer ciclo completo (listar):**
```java
do {
    // Processa o nó atual
    temp = temp.proximo;
} while (temp != cabeca);  // Para quando volta ao início
```

#### Funcionalidades Implementadas
1. Exibir e Avançar (mostra anúncio atual e move o ponteiro)
2. Adicionar Anúncio
3. Remover Anúncio por ID
4. Listar Ciclo Completo
5. Contador de Exibições (bônus)
6. Tempo de Exibição Fixo com delay (bônus)

---

## 3. EVIDÊNCIAS DE EXECUÇÃO

Em anexo na pasta "images"

---

## 4. CONCLUSÃO

### 4.1 Aprendizados

Este trabalho proporcionou uma compreensão profunda sobre:

1. **Manipulação de Ponteiros:** A implementação manual de todas as estruturas exigiu atenção detalhada à manipulação de referências, especialmente em casos críticos como inserção/remoção em listas vazias ou com um único elemento.

2. **Diferenças entre Estruturas:**
   - **Pilha:** Acesso restrito ao topo, ideal para operações de desfazer/restaurar
   - **Fila:** Processamento em ordem de chegada, perfeita para filas de atendimento
   - **Lista Circular:** Navegação contínua sem início/fim, útil para rotações
   - **Lista Duplamente Ligada:** Navegação bidirecional, facilitando operações em ambas as direções

3. **Casos Críticos:** Identificar e tratar corretamente situações especiais (lista vazia, único elemento, primeiro/último elemento) é essencial para garantir a integridade da estrutura.

### 4.2 Dificuldades Encontradas

- Manter a circularidade correta na lista circular, especialmente durante remoções
- Atualizar corretamente ambos os ponteiros (proximo e anterior) na lista duplamente ligada
- Garantir que o ponteiro `atual` seja atualizado adequadamente após remoções

### 4.3 Considerações Finais

A implementação manual dessas estruturas, sem o uso de bibliotecas prontas, foi fundamental para entender profundamente como funcionam internamente as estruturas de dados. O conhecimento adquirido sobre manipulação de ponteiros e gerenciamento de memória será aplicável não apenas em Java, mas em qualquer linguagem de programação que utilize conceitos similares.

As três aplicações práticas (cafeteria, playlist musical e carrossel de anúncios) demonstraram que a escolha correta da estrutura de dados tem impacto direto na eficiência e simplicidade da solução de problemas reais.

---


