public class Teste {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  Teste da Arvore Binaria - Codigo Morse");
        System.out.println("==============================================");
        System.out.println();
        
        ArvoreBinariaMorse arvore = new ArvoreBinariaMorse();
        arvore.inicializar();
        
        System.out.println("1. Inserindo caracteres...");
        arvore.inserir("...", "S");
        arvore.inserir("---", "O");
        arvore.inserir(".", "E");
        System.out.println("Caracteres inseridos: S (...), O (---), E (.)");
        System.out.println();
        
        System.out.println("2. Buscando caracteres...");
        String s = arvore.buscar("...");
        String o = arvore.buscar("---");
        String e = arvore.buscar(".");
        System.out.println("Busca de '...': " + s);
        System.out.println("Busca de '---': " + o);
        System.out.println("Busca de '.': " + e);
        System.out.println();
        
        System.out.println("3. Carregando alfabeto completo...");
        arvore.carregarAlfabeto();
        System.out.println("Alfabeto carregado com sucesso!");
        System.out.println();
        
        System.out.println("4. Decodificando mensagem SOS...");
        String mensagem = "... --- ...";
        String resultado = arvore.decodificarMensagem(mensagem);
        System.out.println("Mensagem morse: " + mensagem);
        System.out.println("Mensagem decodificada: " + resultado);
        System.out.println();
        
        System.out.println("5. Exibindo estrutura da arvore...");
        arvore.exibir();
        System.out.println();
        
        System.out.println("6. Testando remocao...");
        System.out.println("Removendo caractere 'S' (...)");
        arvore.remover("...");
        String buscaDepoisRemocao = arvore.buscar("...");
        if (buscaDepoisRemocao.length() == 0) {
            System.out.println("Caractere removido com sucesso!");
        }
        System.out.println();
        
        System.out.println("==============================================");
        System.out.println("  Todos os testes foram executados!");
        System.out.println("==============================================");
    }
}
