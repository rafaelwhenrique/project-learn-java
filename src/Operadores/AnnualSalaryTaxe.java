package Operadores;
// i know how to much i have to pay  in the Netherlands 2020 based on my annual salary
// this code i writed based on a video from youtube
public class AnnualSalaryTaxe {
    public static void main(String[] args) {
        float salary = 70000F;
        String tax = "";
        if (salary <= 1900) {
            tax = "9.70%";
        } else if (salary > 34.713 && salary <= 68.507) {
            tax = "37.35%";
        } else if (salary > 68.507 && salary <= 205.521) {
            tax = "49,50%";
        } 
        System.out.println("With a salary of " + salary + " the tax is: " + tax);
        
        // THE VIDEO CODE
        double salarioAnual = 70000F;
        double primeiraFaixa = 9.70 /100;
        double SegundaFaixa = 37.35 /100;
        double TerceiraFaixa = 49.50 /100;
        double impostoValue;
        if(salarioAnual <= 19000){
            impostoValue = salarioAnual * primeiraFaixa;
        } else if (salarioAnual > 19000 && salarioAnual <= 68507){
            impostoValue = salarioAnual * SegundaFaixa;
        } else {
            impostoValue = salarioAnual * TerceiraFaixa;
        }
        System.out.println("O imposto a ser pago é de: " + impostoValue);

    }
}


