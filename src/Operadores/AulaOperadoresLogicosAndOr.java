package Operadores;

public class AulaOperadoresLogicosAndOr {
    public static void main(String[] args) {
        // && = and (ambos true)

        int idade = 19;
        float salario = 3500F;
        boolean isDentroDaLeiMaiorQue30 = idade >= 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQue30 = idade < 30 && salario >= 3381;
        System.out.println("isDentroDaLeiMaiorQue30: " + isDentroDaLeiMaiorQue30);
        System.out.println("isDentroDaLeiMenorQue30: " + isDentroDaLeiMenorQue30);

        // || = or (um ou outro true) = se 1 cond for true tudo vai ser true

        double contaPoupanca = 5.512;
        double contaCorrente = 3.330;

        double Valorplaystations = 4.420;

        boolean isCompravel = contaPoupanca > Valorplaystations || contaCorrente > Valorplaystations;
        System.out.println("isCompravel: " + isCompravel);
    }
}
