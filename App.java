import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        contaBancariaProjeto conta = new contaBancariaProjeto(null, null, 0);

        System.out.println("Porfavor digite seu nome: ");
        String nome = scanner.nextLine();
        while(nome.isBlank() || !nome.matches("[a-zA-Z]+"))
            {
                System.out.println("para começar digite começar ou sair:");
                nome = scanner.nextLine();
            }
        while (!nome.matches("sair")) {
            if(nome == null || nome.isBlank()){
                System.out.println("Porfavor digite seu nome: ");
                nome = scanner.nextLine();
            }
            System.out.println("Para começarmos, qual operação você deseja executar? ");
            System.out.println(" 1 - Criar conta \n 2 - Verificar saldo da conta \n 3 - Sacar dinheiro disponivel \n 4 - Depositar");
            int operação = scanner.nextInt();
    
            switch (operação) {
                case 1:
                    conta.criarContaBancaria(nome, null, 0);    
                    break;
                case 2:
                    System.out.println("Extrato da conta: " + conta.getExtrato());    
                    break;
                case 3:
                    System.out.println("Qual valor deseja sacar? ");
                    double saque = scanner.nextDouble();
                    conta.sacarSaldo(saque);   
                    break;
                case 4:
                    System.out.println("Qual valor deseja depositar? ");
                    double depoisto = scanner.nextDouble();
                    conta.depositarSaldo(depoisto);   
                    break;
                default:
                    break;
            }

        }
    }

}

