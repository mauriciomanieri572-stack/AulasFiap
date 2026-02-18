package PooAulas;

public class Computador {

    String modelo;

    String marca;

    double preco;

    int memoriaRAm;

    int espacoHD;

    String processador;

    boolean placaDeVideoDedicada;

    Fabricante fabricante;

    public double calcularDesconto(double desconto){
        return preco * desconto;
    }

    boolean adicionarMemoriaRam(int quantidade){
        if (quantidade % 2 ==1) return false;
        memoriaRAm += quantidade;
        preco +=quantidade * 150;
        return true;
    }

}