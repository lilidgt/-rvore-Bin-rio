public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arv = new ArvoreBinaria();

        int[] dados = {14, 15, 4, 9, 7, 18, 3, 5, 16, 20, 17, 9, 5};
        for (int v : dados) {
            arv.inserir(v);
        }

        System.out.print("pre-ordem : ");
        arv.preOrdem(); //14 4 3 9 7 5 15 18 16 17 20

        System.out.print("in-ordem  : ");
        arv.inOrdem(); //3 4 5 7 9 14 15 16 17 18 20

        System.out.print("pos-ordem : ");
        arv.posOrdem(); //3 5 7 9 4 17 16 20 18 15 14

        arv.removerMaior(); //tira 20
        arv.removerMenor(); //tira 3
        arv.remover(16); //tira valor específico

        System.out.print("in-ordem dps de remover: ");
        arv.inOrdem(); //so pa ver
    }
}