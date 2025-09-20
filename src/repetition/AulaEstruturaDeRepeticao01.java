package repetition;

public class AulaEstruturaDeRepeticao01 {
    public static void main(String[] args) {
        // while, do while, for
        int count = 0;
        while (count < 5) {
            System.out.println("Count w/ while = " + count);
            count+=1;
        }
        do {
            System.out.println("Count w/ do while = " + count);
            count+=1;
        } while (count < 10);
        for (int i = 0; i < 10; i++) {
            System.out.println("Count w/ for = " + i);
        }
    }
}
