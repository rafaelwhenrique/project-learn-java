package PrimeiroExercicioTiposPrimitivos;

/*
 * Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:
 * Eu <nome> <sobrenome>, morando no endereço <endereço>, confirmo que recebi o salário de <salário>, na data <data>.
 * 
 */

public class Aula03TiposPrimitivosExercicio {

    public static void main(String[] args) {
        String nome = "Rafael";
        String sobrenome = "Henrique";
        String endereco = "Rua A, 333";
        double salario = 1.164;
        String dateSalary = "25/08/2025";
        String relatorio = "Eu" + nome + " " + sobrenome + ", morando no endereço " + endereco + ", confirmo que recebi o salário de R$ " + salario + ", na data " + dateSalary + ".";
        System.out.println(relatorio);
        
    }

}
