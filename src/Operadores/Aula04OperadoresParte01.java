package Operadores;

public class Aula04OperadoresParte01 {
    public static void main(String[] args) {
        int numero = 5;
        numero = -numero; // operador unário
        System.out.println(numero);

        numero = numero * -1;
        System.out.println(numero);

        numero = +numero; // operador unário
        System.out.println(numero);

        numero++; // operador unário de incremento
        System.out.println(numero);

        numero--; // operador unário de decremento
        System.out.println(numero);

        boolean variavel = true;
        System.out.println(variavel);
        variavel = !variavel; // operador unário de negação
        System.out.println(variavel);

        variavel = !variavel;
        System.out.println(variavel);

        //Operador de Resto e Lógico
        int a, b;
        a = 5;  b = 3;

        int resto = a % b;
        System.out.println(resto);
        boolean resultado = a % 2 == 0 && b % 2 == 0; //Operadores Lógicos
        System.out.println(resultado);

        //Operadores de Igualdade e Relacionais
        int c,d;
        c = 5; d = 6;
        System.out.println("c: " + c);
        System.out.println("d: " + d);   
        boolean isCigualD = c == d;
        System.out.println("isCigualD: " + isCigualD);
        boolean isCdiferenteD = c != d;
        System.out.println("isCdiferenteD: " + isCdiferenteD);
        boolean isCmaiorD = c > d;
        System.out.println("isCmaiorD: " + isCmaiorD);
        boolean isCmenorD = c < d;
        System.out.println("isCmenorD: " + isCmenorD);
        boolean isCmaiorIgualD = c >= d;
        System.out.println("isCmaiorIgualD: " + isCmaiorIgualD);
        boolean isCmenorIgualD = c <= d;
        System.out.println("isCmenorIgualD: " + isCmenorIgualD);
        // Operador ternario = condição ? true : false
    }
}
 