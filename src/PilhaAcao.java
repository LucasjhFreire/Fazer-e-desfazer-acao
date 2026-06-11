public class PilhaAcao {

    private Acao[] elementos;
    private int topo;

    public PilhaAcao(int capacidade) {
        elementos = new Acao[capacidade];
        topo = -1;
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    public boolean isFull() {
        return topo == elementos.length - 1;
    }

    public void push(Acao acao) {

        if (isFull()) {
            System.out.println("Não é possível adicionar. Pilha cheia!");
            return;
        }

        elementos[++topo] = acao;
        System.out.println("Ação registrada.");
    }

    public Acao pop() {

        if (isEmpty()) {
            return null;
        }

        Acao acao = elementos[topo];
        elementos[topo] = null;
        topo--;

        return acao;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Nenhuma ação para desfazer.");
            return;
        }

        System.out.println("\nAções disponíveis para desfazer:");

        for (int i = topo; i >= 0; i--) {
            System.out.println("- " + elementos[i]);
        }
    }
}