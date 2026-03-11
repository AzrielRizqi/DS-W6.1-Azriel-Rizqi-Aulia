import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input Umur: ");
        String input = sc.nextLine();

        String[] stringNumbers = input.split(" ");
        int[] intNumbers = new int[stringNumbers.length];
        
        for (int i = 0; i < stringNumbers.length; i++) {
            intNumbers[i] = Integer.parseInt(stringNumbers[i].trim());
        }

        Queue<Integer> ageLolos = new PriorityQueue<>();
        Queue<Integer> ageTidakLolos = new PriorityQueue<>();

        for (int i = 0; i < intNumbers.length; i++) {
            int currentAge = intNumbers[i];

            if (currentAge >= 28 && currentAge <= 118) {
                ageLolos.add(currentAge);
            } else {
                ageTidakLolos.add(currentAge);
            }
        }
        
        System.out.println("Yang lolos: ");
        while (!ageLolos.isEmpty()) {
            System.out.println(ageLolos.remove() + "");
        }
        System.out.println("Yang tidak lolos: ");
        while (!ageTidakLolos.isEmpty()) {
            System.out.println(ageTidakLolos.remove() + "");
        } System.out.println();

        sc.close();
    }

}
