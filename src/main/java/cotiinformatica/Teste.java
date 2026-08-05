package cotiinformatica;

//INTERFACE
interface Dispositivo {
    //MÉTODO ABSTRATO
    void ligar();
}

class Lampada implements Dispositivo {

    @Override
    public void ligar() {
        System.out.println("Lampada acesa!");
    }
}

public class Teste {

    static void main() {

    }
}
