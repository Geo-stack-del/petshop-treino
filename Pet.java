public class Pet {
    
    // 1. ATRIBUTOS PRIVADOS (Totalmente protegidos)
    private String nome;
    private String especie;
    private int idade;
    private double peso;

    // 2. CONSTRUTOR (Preenche os dados ao nascer)
    public Pet(String nome, String especie, int idade, double peso) {
        this.nome = nome;
        this.especie = especie;
        this.setIdade(idade); // Passa pela validação do setter já no nascimento
        this.peso = peso;
    }

    // 3. GETTER E SETTER (Apenas para o que realmente precisa ser alterado/lido)
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }

    // 4. MÉTODOS DE AÇÃO
    public void exibirFicha() {
        System.out.println("--- FICHA DO PET ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Espécie: " + this.especie);
        System.out.println("Idade: " + this.idade + " anos");
        System.out.println("Peso: " + this.peso + " kg");
<<<<<<< HEAD
    }

    // 5. MÉTODO MAIN (Onde roda os testes)
    public static void main(String[] args) {
        Pet meuPet = new Pet("Vincenzo", "Golden Retriever", 5, 15.0);
        meuPet.exibirFicha();

        System.out.println("\n--- TESTANDO VALIDAÇÕES DE IDADE ---");

        meuPet.setIdade(-3); // Bloqueia a alteração
        meuPet.setIdade(6);  // Aceita a alteração
        
        System.out.println("Nova idade (via Get): " + meuPet.getIdade() + " anos");
=======
>>>>>>> bcf06836359ad41f1d7af1bc7caae354292f94ca
    }

    // 5. MÉTODO MAIN (Onde roda os testes)
    public static void main(String[] args) {
        Pet meuPet = new Pet("Vincenzo", "Golden Retriever", 5, 15.0);
        meuPet.exibirFicha();

        System.out.println("\n--- TESTANDO VALIDAÇÕES DE IDADE ---");

        meuPet.setIdade(-3); // Bloqueia a alteração
        meuPet.setIdade(6);  // Aceita a alteração
        
        System.out.println("Nova idade (via Get): " + meuPet.getIdade() + " anos");
    }
}
