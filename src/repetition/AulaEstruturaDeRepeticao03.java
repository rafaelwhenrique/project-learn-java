package repetition;

public class AulaEstruturaDeRepeticao03 {
    public static void main(String[] args) {
        //break
        int valueMax = 50;
        for (int i = 1; i <= valueMax; i++) {
            if (i <= 25) {
                System.out.println("i = " + i);
            } else {
                break;
            }
        }

        //Dado o valor de um carro, descubra em quantas vezes ele pode ser parcelado
        //Considerando que o valor da parcela não pode ser menor que R$ 1.000,00
        int carValue = 55000;
        for (int parcela = 1; parcela <= carValue; parcela++) {
            int valorParcela = carValue / parcela;
            if (valorParcela >= 1000) {
                System.out.println("Parcela " + parcela + " R$ " + valorParcela);
            } else {
                break;
            }
        }

        //Video version
        int cValue = 55000;
        for (int parcela = 1; parcela <= carValue; parcela++) {
            int valorParcela = cValue / parcela;
            if (valorParcela < 1000) {
                break;
            }
            System.out.println("Video: Parcela " + parcela + " R$ " + valorParcela);
        }


        
    }
}
