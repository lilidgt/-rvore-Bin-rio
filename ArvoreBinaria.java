//busca
public class ArvoreBinaria {
    private Node raiz;

    //construtor
    public ArvoreBinaria() {
        this.raiz = null;
    }

    //INSERÇÃO
    //regra bst
    public void inserir(int valor) {
        raiz = inserirRecursivos(raiz, valor);
    }

    private Node inserirRecursivos(Node atual, int valor) {
        if (atual == null) {
            return new Node(valor);
        }
        if (valor < atual.getInfo()) {
            atual.setEsquerda(inserirRecursivos(atual.getEsquerda(), valor));
        } else if (valor > atual.getInfo()) {
            atual.setDireita(inserirRecursivos(atual.getDireita(), valor));
        } //se igual, faz nd
        return atual;
    }

    //PERCURSOS
    //pré-ordem: raiz, esq, dir
    //in-ordem:  esq, raiz, dir
    //pós-ordem: esq, dir, raiz

    public void preOrdem() { preOrdem(raiz); System.out.println(); }
    private void preOrdem(Node n) {
        if (n == null) return;
        System.out.print(n.getInfo() + " ");
        preOrdem(n.getEsquerda());
        preOrdem(n.getDireita());
    }

    public void inOrdem() { inOrdem(raiz); System.out.println(); }
    private void inOrdem(Node n) {
        if (n == null) return;
        inOrdem(n.getEsquerda());
        System.out.print(n.getInfo() + " ");
        inOrdem(n.getDireita());
    }

    public void posOrdem() { posOrdem(raiz); System.out.println(); }
    private void posOrdem(Node n) {
        if (n == null) return;
        posOrdem(n.getEsquerda());
        posOrdem(n.getDireita());
        System.out.print(n.getInfo() + " ");
    }

    //remover maior
    public void removerMaior() {
        raiz = removerMaiorRecursivo(raiz);
    }

    private Node removerMaiorRecursivo(Node n) {
        if (n == null) return null;
        if (n.getDireita() == null) {
            return n.getEsquerda();
        }
        n.setDireita(removerMaiorRecursivo(n.getDireita()));
        return n;
    }

    //remover o menor
    //anda tudo p esquerda.
    public void removerMenor() {
        raiz = removerMenorRecursivo(raiz);
    }

    private Node removerMenorRecursivo(Node n) {
        if (n == null) return null;
        if (n.getEsquerda() == null) {
            return n.getDireita();
        }
        n.setEsquerda(removerMenorRecursivo(n.getEsquerda()));
        return n;
    }

    //remover um elemento de valor N:
    //folha - null
    //1 filho - próprio filho
    //2 filhos - troca pelo sucessor (menor da direita), remove sucessor (direita)
    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private Node removerRecursivo(Node n, int valor) {
        if (n == null) return null;

        if (valor < n.getInfo()) {
            n.setEsquerda(removerRecursivo(n.getEsquerda(), valor));
        } else if (valor > n.getInfo()) {
            n.setDireita(removerRecursivo(n.getDireita(), valor));
        } else {
            //achou nó p remover
            if (n.getEsquerda() == null) return n.getDireita();
            if (n.getDireita() == null) return n.getEsquerda();

            //2 fío: pega menor valor da direita
            int sucessor = menorValor(n.getDireita());
            n.setInfo(sucessor);
            //remove sucessor da direita
            n.setDireita(removerRecursivo(n.getDireita(), sucessor));
        }
        return n;
    }

    //retorna menor a partir de um nó
    private int menorValor(Node n) {
        Node atual = n;
        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }
        return atual.getInfo();
    }
}