package application;

import program.ContasBancarias;

public class Main {
    public static void main(String[] args) {

        //Criar um array para 4 objetos da classe ContaBancaria.
        ContasBancarias[] conta = new ContasBancarias[4];
        ContasBancarias cb1 = new ContasBancarias(1, "Santander", 'N', "1", 0, 0);
        ContasBancarias cb2 = new ContasBancarias(2, "Banco do Brasil", 'E', "2", 0, 3000);

        //Armazene uma conta conta bancária normal no primeiro elemento do array.
        conta[0] = cb1;
        //Armazene uma conta bancária especial com limite de crédito de R$ 3000 no segundo elemento do
        //array.
        conta[1] = cb2;

        //Mostre os dados de todas as contas cadastradas no array.
        for (int i = 0; i < conta.length; i++) {
            System.out.println(conta[i]);

        }
        System.out.println();
        System.out.println("===Depositositando R$ 1000,00 e R$ 2000,00 na primeira conta===");
        //Realizar dois depositos na primeira conta de R$ 1000,00 e R$ 2000,00, respectivamente.
        cb1.registrarDeposito(1000);
        cb1.registrarDeposito(2000);
        //Mostrar o saldo atual.
        System.out.println(cb1);
        System.out.println();
        //Realizar um deposito na segunda conta de R$ 5000,00.
        System.out.println("===Depositositando R$ 5000,00. na segunda conta===");
        cb2.registrarDeposito(5000);
        //Mostrar o saldo atual.
        System.out.println(cb2);
        System.out.println();

        //Realizar um saque de R$ 1800,00 na primeira conta.
        System.out.println("===Sacando R$ 1800 da primeira conta===");

        if (cb1.registrarSaque(1800)) {
            System.out.println(cb1);
            //Se o saque foi realizado, mostrar “Saque realizado com sucesso” e o saldo atual.
            System.out.println("Saque realizado com sucesso");

        } else {
            //Se o saque não foi realizado, mostrar “Saldo insuficiênte”.
            System.out.println("Saldo insuficiênte.");
        }
        System.out.println();
        //Realizar um saque de R$ 4000,00 na segunda conta.
        System.out.println("===Sacando R$ 4000,00 da segunda conta===");

        if (cb2.registrarSaque(4000)) {
            System.out.println(cb2);
            System.out.println("Saque realizado com sucesso");
        } else {
            System.out.println("Saldo insuficiênte.");
        }
        System.out.println();

        System.out.println();
        //Realizar um saque de R$ 2000,00 na primeira conta.
        System.out.println("===Sacando R$ 2000,00 da primeira conta===");

        if (cb1.registrarSaque(2000)) {
            System.out.println(cb1);
            System.out.println("Saque realizado com sucesso");

        } else {
            System.out.println("Saldo insuficiênte.");
        }
        System.out.println();
        //Altere o limite de crédito da segunda conta para R$ 5000,00.
        System.out.println("===Alterando limite de credito da segunda pra R$ 5000,00===");
        cb2.alterarLimite(5000);
        System.out.println();

        System.out.println("===Alterando tipo da primeira pra especial e limite de credito R$ 2000,00===");
        cb1.alterarTipo('E', 2000);
        System.out.println();

        //Mostre os dados de todas as contas cadastradas no array.
        System.out.println("===Mostrando os dados de todas as contas cadastradas no array.===");
        for (int i = 0; i < conta.length; i++) {
            System.out.println(conta[i]);

        }
    }
}
