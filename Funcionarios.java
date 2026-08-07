public class Funcionarios {
    // 1. ATRIBUTOS (O que o funcionário tem)
    public String nome;
    public String cargo;
    public double salario;

    // 2. CONSTRUTOR (Como o funcionário nasce)
    public Funcionarios(String nomeInformado, String cargoInformado, double salarioInformado) {
        this.nome = nomeInformado;
        this.cargo = cargoInformado;
        this.salario = salarioInformado;
    }

    // 3. MÉTODOS / VOID (Ações do funcionário - Exibir dados)
    public void exibirDados() {
        System.out.println(" Nome: " + this.nome);
        System.out.println(" Cargo: " + this.cargo);
        System.out.println(" Salario: R$ " + this.salario);
        System.out.println("_____________");
    }

    // 4. MAIN (Onde o programa começa de verdade)
    public static void main(String[] args) {
        // Criando a funcionária Ana na memória do computador
        Funcionarios func1 = new Funcionarios("Ana Silva", "Desenvolvedora Junior", 3500.00);
        
        // Chamando a ação para mostrar os dados da Ana na tela
        func1.exibirDados();

        Funcionarios func2 = new Funcionarios ("Geovana Carvalho", "Aprendiz", 800);
        func2.exibirDados(); 

        Funcionarios func3 = new Funcionarios("Lerys", "Professora", 17000);

        func3.exibirDados();

        
    }
}