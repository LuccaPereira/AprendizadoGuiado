import java.util.UUID;

public class contaDAO {


    public contaDAO(){

    }

    public contaBancariaProjeto criarContaBancaria(String nomeTitular, double saldoInicial) {
        System.out.println("Estamos criando a sua conta so um minuto! ");

        if(nomeTitular == null || nomeTitular.isBlank()){
            throw new IllegalArgumentException("Nome do titular está em branco! ");
        }

        UUID idConta = UUID.randomUUID(); 
        contaBancariaProjeto novaConta = new contaBancariaProjeto(nomeTitular, idConta, saldoInicial);

        nomeTitular = novaConta.setNome(nomeTitular);
        saldoInicial = novaConta.setExtrato(saldoInicial);
        novaConta.setNumeroConta(idConta);

        System.out.println("Conta criada com sucesso, porfavor cheque seus dados: \n" + novaConta.toString());
        return novaConta;
        
    }

    public double depositarSaldo(contaBancariaProjeto conta, double valorDeposito){
        double saldoAtual = conta.getExtrato();
        if (valorDeposito < 0){
            throw new IllegalArgumentException("Deposito precisa ser um valor positivo! ");
        }
        double saldoDepositado = saldoAtual + valorDeposito; 
        return conta.setExtrato(saldoDepositado);
    }

    public double sacarSaldo(contaBancariaProjeto conta, double sacar){
        double saldoAtual = conta.getExtrato();

        if(sacar > conta.getExtrato()){
            throw new IllegalArgumentException("Você não tem saldo suficiente para saque! ");
        }

        System.out.println("Seu pedido para retirada está sendo processado! ");
        double saldoSaque = saldoAtual - sacar;
        System.out.println("Seu novo saldo é: " + saldoSaque);
        return conta.setExtrato(saldoSaque);

    }
}    
