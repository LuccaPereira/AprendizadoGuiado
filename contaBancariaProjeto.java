import java.lang.Object;
import java.util.UUID;

public class contaBancariaProjeto implements Comparable<contaBancariaProjeto> {
    private String nomeTitular;
    private UUID numeroConta;
    private double saldoDisponivel;

    public contaBancariaProjeto (String nomeTitular, UUID numeroConta, double saldoDisponivel){
        this.nomeTitular = nomeTitular;
        this.numeroConta = numeroConta;
        this.saldoDisponivel = saldoDisponivel;

    }

    public String getNome(){
        return nomeTitular;
    }

    public UUID getNumeroConta(){
        return numeroConta;
    }

    public double getSaldoDisponivel(){
        return saldoDisponivel;
    }

    public String setNome(String novoNome){
        return this.nomeTitular = novoNome;
    }

    public UUID setNumeroConta(UUID novoNumeroConta){
        return this.numeroConta = novoNumeroConta;
    }

    public double getExtrato(){
        return this.saldoDisponivel;
    }

    public double setExtrato(double novoSaldo){
        return this.saldoDisponivel = novoSaldo;
    }

    @Override
    public String toString(){
        return "Nome do Titular: " + this.nomeTitular + "\nNumero Conta: " + this.numeroConta + "\nSaldo Atual: " + this.saldoDisponivel;
    }
}
