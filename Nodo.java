public class Nodo {
    private String caractere;
    private Nodo esquerda;
    private Nodo direita;
    
    public Nodo() {
        this.caractere = "";
        this.esquerda = null;
        this.direita = null;
    }
    
    public void setCaractere(String c) {
        this.caractere = c;
    }
    
    public String getCaractere() {
        return this.caractere;
    }
    
    public void setEsquerda(Nodo nodo) {
        this.esquerda = nodo;
    }
    
    public Nodo getEsquerda() {
        return this.esquerda;
    }
    
    public void setDireita(Nodo nodo) {
        this.direita = nodo;
    }
    
    public Nodo getDireita() {
        return this.direita;
    }
}
