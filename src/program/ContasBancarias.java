package program;

public class ContasBancarias {

    private int idConta;
    private String agencia;
    private char tipo;
    private String numeroConta;
    private double saldo;
    private double limiteCredito;

    public ContasBancarias(int idConta, String agencia, char tipo, String numeroConta,double saldo, double limiteCredito) {
        this.idConta = idConta;
        this.agencia = agencia;
        this.tipo = tipo;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.limiteCredito = limiteCredito;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public boolean alterarLimite(double valorNovoLimite){

         if (tipo == 'E') {
             if (limiteCredito <= 0) {
                 tipo = 'N';
             }
             return true;
         }
         return false;
     }

     public boolean alterarTipo(char novoTipo, double valorNovoLimite){

         if (novoTipo != tipo ) {
             tipo = novoTipo;

             if (novoTipo == 'N') {
                 limiteCredito = 0;
             }
             else{
                 limiteCredito = valorNovoLimite;
             }
             return true;
         }
         return false;
     }

     public void registrarDeposito(double valor){
        saldo += valor;
     }

     public boolean registrarSaque(double valor){

         if (tipo == 'N' && saldo >0) {
             if (saldo - valor <0) return false;

            }
         if (tipo == 'E' && saldo - valor < -limiteCredito)return false;
         this.saldo -= valor;

         return true;
     }

    public String toString() {
        return "ID: " + idConta +
                " | Agência: " + agencia +
                " | Número: " + numeroConta +
                " | Tipo: " + tipo +
                " | Limite: " + limiteCredito +
                " | Saldo: "+ saldo;
    }

}
