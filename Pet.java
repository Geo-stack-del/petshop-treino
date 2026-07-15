public class Pet {
public static void main(String[] args) {
    
}
    // 1. ATRIBUTOS
    public String nome;
    public String especie;
    public int idade;
    public double peso;

    // 2. CONSTRUTOR
    public Pet(String nomeInformado, String especieInformada, int idadeInformada, double pesoInformado) {
        this.nome = nomeInformado;
        this.especie = especieInformada;
        this.idade = idadeInformada;
        this.peso = pesoInformado;

    }

    // 3. MÉTODO PARA EXIBIR
    public void exibirFicha() {
        System.out.println("--- FICHA DO PET ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Espécie: " + this.especie);
        System.out.println("Peso: " + this.peso);
        System.out.println("Idade: " + this.idade);

    }
}