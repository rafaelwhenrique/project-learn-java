public class switchStastementExecise {
    public static void main(String[] args) {
        // Dado os valores de 1 a 7, imprima se é dia util ou final de semana
        // Considerando 1 como domingo
        // this code i writed based on a video from youtube
        int dia = 5;
        switch (dia) {
            case 1:
                System.out.println("Domingo: Final de semana");
                break;
            case 2:
                System.out.println("Segunda: Dia util");
                break;
            case 3:
                System.out.println("Terça: Dia util");
                break;
            case 4:
                System.out.println("Quarta: Dia util");
                break;
            case 5:
                System.out.println("Quinta: Dia util");
                break;
            case 6:
                System.out.println("Sexta: Dia util");
                break;
            case 7:
                System.out.println("Sábado: Final de semana");
                break;
            default:
                System.out.println("Dia invalido");
        }

        // THE VIDEO CODE
        byte d = 5;
        switch (d) {
            case 1:
                System.out.println("Domingo: Final de semana");
                break;
            case 7:
                System.out.println("Sábado: Final de semana");
                break;
            case 2:
                System.out.println("Segunda: Dia util");
                break;
            case 3:
                System.out.println("Terça: Dia util");
                break;
            case 4:
                System.out.println("Quarta: Dia util");
                break;
            case 5:
                System.out.println("Quinta: Dia util");
                break;
            case 6:
                System.out.println("Sexta: Dia util");
                break;
            default:
                System.out.println("Dia invalido");
        }
    }
}
