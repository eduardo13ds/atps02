# Arvore Binaria - Codigo Morse

Trabalho desenvolvido para a disciplina de Estrutura de Dados.

## Descricao

Este projeto implementa uma arvore binaria para representar o codigo morse. Cada letra do alfabeto e numero de 0 a 9 esta armazenado na arvore seguindo a logica do morse, onde pontos vao para esquerda e tracos vao para direita.

## Estrutura do Projeto

O projeto possui tres classes principais:

- **Nodo.java**: Representa cada no da arvore com um caractere e referencias para os filhos esquerdo e direito.
- **ArvoreBinariaMorse.java**: Implementa a arvore binaria com os metodos de insercao, busca, remocao e exibicao.
- **Main.java**: Classe principal com menu interativo para o usuario.

## Funcionamento

A arvore funciona da seguinte forma:
- A raiz eh vazia
- Pontos (.) levam para o filho da esquerda
- Tracos (-) levam para o filho da direita
- As letras ficam nas folhas da arvore

Por exemplo, a letra S tem o codigo "..." entao ela fica na posicao: raiz -> esquerda -> esquerda -> esquerda.

## Funcionalidades

O programa oferece as seguintes opcoes:

1. Inserir caractere: Permite adicionar um novo caractere na arvore informando seu codigo morse
2. Buscar caractere: Busca um caractere pelo codigo morse e retorna qual letra ele representa
3. Remover caractere: Remove um caractere da arvore mantendo a estrutura
4. Exibir arvore: Mostra toda a estrutura da arvore de forma hierarquica
5. Decodificar mensagem: Recebe uma mensagem em morse e converte para texto normal
6. Sair: Encerra o programa

## Exemplos de Uso

### Buscar um caractere
Digite o codigo morse "..." e o programa retorna "S".

### Decodificar mensagem
Digite "... --- ..." (separando por espacos) e o programa retorna "SOS".

## Codigo Morse das Letras

- A: .-
- B: -...
- C: -.-.
- D: -..
- E: .
- F: ..-.
- G: --.
- H: ....
- I: ..
- J: .---
- K: -.-
- L: .-..
- M: --
- N: -.
- O: ---
- P: .--.
- Q: --.-
- R: .-.
- S: ...
- T: -
- U: ..-
- V: ...-
- W: .--
- X: -..-
- Y: -.--
- Z: --..

## Codigo Morse dos Numeros

- 1: .----
- 2: ..---
- 3: ...--
- 4: ....-
- 5: .....
- 6: -....
- 7: --...
- 8: ---..
- 9: ----.
- 0: -----

## Observacoes Tecnicas

O projeto foi desenvolvido seguindo as restricoes da atividade:
- Uso apenas de tipos primitivos (String, int, float)
- Nao utiliza estruturas como ArrayList, Vector ou StringBuilder
- Nao utiliza tratamento de excecoes (try-catch ou throws)
- O metodo length foi usado apenas para manipulacao de String

## Detalhes de Implementacao

### Insercao
A insercao percorre a arvore seguindo o codigo morse. Para cada ponto cria ou acessa o filho esquerdo, para cada traco o filho direito. No final do codigo, insere o caractere.

### Busca
A busca funciona de forma parecida com a insercao, percorre a arvore seguindo o codigo e retorna o caractere encontrado no final.

### Remocao
A remocao limpa o caractere do no. Se o no nao tiver filhos, ele eh removido completamente. Se tiver filhos, apenas o caractere eh limpo mas a estrutura permanece para nao perder os outros dados.

### Exibicao
A exibicao eh feita de forma recursiva mostrando a estrutura hierarquica da arvore. Cada nivel eh identado para facilitar a visualizacao.

