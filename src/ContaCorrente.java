public class ContaCorrente {

    private String nomeTitular;
    private double saldo;

    public String getNomeTitular(){
        return nomeTitular;
    }

    public double getSaldo(){
        return saldo;
    };

    public void setNomeTitular(String nome){
        nomeTitular = nome;
    }

    public void sacar(double valor) {
        if (valor < 0){
            throw new IllegalArgumentException("Preço Inválido!");
        }
        saldo -= valor;
    }

    public void depositar(double valor){
        if (valor < 0){
            throw new IllegalArgumentException("Preço Inválido!");
        }
        saldo += valor;
    }
}
