import java.util.Scanner;

public class xuatsac2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        float speed;
        float time;
        do {

            System.out.println("Vui long nhap van toc (km): ");
            speed = Float.parseFloat(scanner.nextLine());

            System.out.println("Vui long nhap thoi gian (h): ");
            time = Float.parseFloat(scanner.nextLine());


            if (speed <= 0) {
                System.out.println("Vui long nhap van toc > 0");
            }

            if (time <= 0) {
                System.out.println("Vui long nhap thoi gian > 0");
            }


        } while (speed <= 0 || time <= 0);

        double distance = speed*time;

        System.out.printf("Quang Duong %.2f",distance);

    }
}
