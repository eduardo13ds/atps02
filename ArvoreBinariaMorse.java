public class ArvoreBinariaMorse {
    private Nodo raiz;
    
    public ArvoreBinariaMorse() {
        this.raiz = null;
    }
    
    public void inicializar() {
        this.raiz = new Nodo();
        this.raiz.setCaractere("");
    }
    
    public void inserir(String codigo, String caractere) {
        if (this.raiz == null) {
            inicializar();
        }
        
        Nodo atual = this.raiz;
        int i = 0;
        
        while (i < codigo.length()) {
            String simbolo = codigo.substring(i, i + 1);
            
            if (simbolo.equals(".")) {
                if (atual.getEsquerda() == null) {
                    Nodo novoNodo = new Nodo();
                    atual.setEsquerda(novoNodo);
                }
                atual = atual.getEsquerda();
            } else if (simbolo.equals("-")) {
                if (atual.getDireita() == null) {
                    Nodo novoNodo = new Nodo();
                    atual.setDireita(novoNodo);
                }
                atual = atual.getDireita();
            }
            
            i = i + 1;
        }
        
        atual.setCaractere(caractere);
    }
    
    public String buscar(String codigo) {
        if (this.raiz == null) {
            return "";
        }
        
        Nodo atual = this.raiz;
        int i = 0;
        
        while (i < codigo.length()) {
            String simbolo = codigo.substring(i, i + 1);
            
            if (simbolo.equals(".")) {
                if (atual.getEsquerda() == null) {
                    return "";
                }
                atual = atual.getEsquerda();
            } else if (simbolo.equals("-")) {
                if (atual.getDireita() == null) {
                    return "";
                }
                atual = atual.getDireita();
            } else if (simbolo.equals(" ")) {
                i = i + 1;
                continue;
            }
            
            i = i + 1;
        }
        
        return atual.getCaractere();
    }
    
    public void remover(String codigo) {
        if (this.raiz == null) {
            return;
        }
        
        Nodo atual = this.raiz;
        Nodo pai = null;
        String ultimaDirecao = "";
        int i = 0;
        
        while (i < codigo.length()) {
            String simbolo = codigo.substring(i, i + 1);
            pai = atual;
            
            if (simbolo.equals(".")) {
                ultimaDirecao = "esquerda";
                if (atual.getEsquerda() == null) {
                    return;
                }
                atual = atual.getEsquerda();
            } else if (simbolo.equals("-")) {
                ultimaDirecao = "direita";
                if (atual.getDireita() == null) {
                    return;
                }
                atual = atual.getDireita();
            }
            
            i = i + 1;
        }
        
        atual.setCaractere("");
        
        if (atual.getEsquerda() == null && atual.getDireita() == null) {
            if (pai != null) {
                if (ultimaDirecao.equals("esquerda")) {
                    pai.setEsquerda(null);
                } else if (ultimaDirecao.equals("direita")) {
                    pai.setDireita(null);
                }
            }
        }
    }
    
    public void exibir() {
        if (this.raiz == null) {
            System.out.println("Arvore vazia");
            return;
        }
        
        System.out.println("Estrutura da Arvore Morse:");
        System.out.println("Raiz");
        exibirRecursivo(this.raiz, "", 0);
    }
    
    private void exibirRecursivo(Nodo nodo, String codigo, int nivel) {
        if (nodo == null) {
            return;
        }
        
        String espacos = "";
        int i = 0;
        while (i < nivel) {
            espacos = espacos + "  ";
            i = i + 1;
        }
        
        if (codigo.length() > 0) {
            if (nodo.getCaractere().length() > 0) {
                System.out.println(espacos + codigo + " -> " + nodo.getCaractere());
            } else {
                System.out.println(espacos + codigo);
            }
        }
        
        if (nodo.getEsquerda() != null) {
            exibirRecursivo(nodo.getEsquerda(), codigo + ".", nivel + 1);
        }
        
        if (nodo.getDireita() != null) {
            exibirRecursivo(nodo.getDireita(), codigo + "-", nivel + 1);
        }
    }
    
    public void carregarAlfabeto() {
        inserir(".-", "A");
        inserir("-...", "B");
        inserir("-.-.", "C");
        inserir("-..", "D");
        inserir(".", "E");
        inserir("..-.", "F");
        inserir("--.", "G");
        inserir("....", "H");
        inserir("..", "I");
        inserir(".---", "J");
        inserir("-.-", "K");
        inserir(".-..", "L");
        inserir("--", "M");
        inserir("-.", "N");
        inserir("---", "O");
        inserir(".--.", "P");
        inserir("--.-", "Q");
        inserir(".-.", "R");
        inserir("...", "S");
        inserir("-", "T");
        inserir("..-", "U");
        inserir("...-", "V");
        inserir(".--", "W");
        inserir("-..-", "X");
        inserir("-.--", "Y");
        inserir("--..", "Z");
        inserir(".----", "1");
        inserir("..---", "2");
        inserir("...--", "3");
        inserir("....-", "4");
        inserir(".....", "5");
        inserir("-....", "6");
        inserir("--...", "7");
        inserir("---..", "8");
        inserir("----.", "9");
        inserir("-----", "0");
    }
    
    public String decodificarMensagem(String mensagem) {
        String resultado = "";
        String codigoAtual = "";
        int i = 0;
        
        while (i < mensagem.length()) {
            String simbolo = mensagem.substring(i, i + 1);
            
            if (simbolo.equals(" ")) {
                if (codigoAtual.length() > 0) {
                    String caractere = buscar(codigoAtual);
                    resultado = resultado + caractere;
                    codigoAtual = "";
                }
            } else {
                codigoAtual = codigoAtual + simbolo;
            }
            
            i = i + 1;
        }
        
        if (codigoAtual.length() > 0) {
            String caractere = buscar(codigoAtual);
            resultado = resultado + caractere;
        }
        
        return resultado;
    }
}
