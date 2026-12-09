public class Celular {

    // Atributos
    private String marca;
    private String modelo;
    private int bateria; // porcentagem de 0 a 100
    private boolean ligado;

    // Getters e Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getBateria() {
        return bateria;
    }

    public void setBateria(int bateria) {
        if (bateria >= 0 && bateria <= 100) {
            this.bateria = bateria;
        } else {
            System.out.println("Nível de bateria inválido.");
        }
    }

    public boolean isLigado() {
        return ligado;
    }

    // Métodos
    public void ligar() {
        if (ligado) {
            System.out.println("O " + modelo + " já está ligado.");
        } else if (bateria == 0) {
            System.out.println("O " + modelo + " não pode ser ligado: bateria descarregada.");
        } else {
            ligado = true;
            System.out.println("O " + modelo + " foi ligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
        System.out.println("Situação: " + (ligado ? "Ligado" : "Desligado"));
    }

    public void carregarBateria() {
        System.out.println("Carregando o " + modelo + "...");
        while (bateria < 100) {
            bateria += 10;
            if (bateria > 100) {
                bateria = 100;
            }
            System.out.println("Bateria: " + bateria + "%");
        }
        System.out.println("Carregamento concluído.");
    }

    // Método main
    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.setMarca("Samsung");
        celular1.setModelo("Galaxy S23");
        celular1.setBateria(35);

        Celular celular2 = new Celular();
        celular2.setMarca("Apple");
        celular2.setModelo("iPhone 14");
        celular2.setBateria(0);

        System.out.println("=== Informações dos aparelhos ===\n");
        celular1.exibirInformacoes();
        System.out.println();
        celular2.exibirInformacoes();

        System.out.println("\n=== Ligando os aparelhos ===\n");
        celular1.ligar();
        celular2.ligar(); // teste: bateria zerada

        System.out.println("\n=== Carregando as baterias ===\n");
        celular1.carregarBateria();
        System.out.println();
        celular2.carregarBateria();

        System.out.println("\n=== Após o carregamento ===\n");
        celular2.ligar(); // agora consegue ligar
        System.out.println();
        celular1.exibirInformacoes();
        System.out.println();
        celular2.exibirInformacoes();
    }
}
