package PooAulas;

public class App {

    public static void main (String[] args){

        Computador pc = new Computador(); //Dei um nome a variável Computador que é pc e atribui um ponteiro na memória, assim ele passou a ser um objeto.

        pc.modelo = "G5";
        pc.marca = "Dell";
        pc.espacoHD = 256;
        pc.memoriaRAm = 8;
        pc.placaDeVideoDedicada = true;
        pc.processador = "i7";
        pc.preco = 5200.50;

        /*Computador note = new Computador();

        note.modelo = "h1";*/

        Fabricante dell = new Fabricante();
        dell.endereco = "Av. Paulista";
        dell.nome = "Dell pc";

        pc.fabricante = dell;

        double valroDesconto = pc.calcularDesconto(0.1);
        System.out.printf("Valor com desconto: R$ %.2f " ,  valroDesconto);


        boolean sucesso = pc.adicionarMemoriaRam(8);

        if(sucesso){
            System.out.println(" Memória Ram adiocinada");
            System.out.println(" Quantidade de memória Ram: " + pc.memoriaRAm);
            System.out.println(" Novo valor do computador:  " + pc.preco);
        } else System.out.println(" Não foi possível adicionar memória");

    }
}