import java.util.Scanner;

public class Cars extends Showroom implements utility {
    String car_name;
    String fuel_type;
    String car_color;
    int car_price;
    String transmission;
    String car_type;

    public void get_details(){
        System.out.println("NAME: " + car_name);
        System.out.println("FUEL TYPE: " + fuel_type);
        System.out.println("COLOR: " + car_color);
        System.out.println("PRICE: " + car_price);
        System.out.println("TRANSMISSION: " + transmission);
        System.out.println("CAR TYPE: " + car_type);
    }

    public void set_details(Scanner sc){
        System.out.println("=========================**ENTER CAR DETAILS**=========================");
        System.out.print("CAR NAME: ");
        car_name = sc.nextLine();

        System.out.print("FUEL TYPE: ");
        fuel_type = sc.nextLine();

        System.out.print("CAR COLOR: ");
        car_color = sc.nextLine();

        System.out.print("PRICE: ");
        car_price = sc.nextInt();
        sc.nextLine();  // consume leftover newline

        System.out.print("TRANSMISSION: ");
        transmission = sc.nextLine();

        System.out.print("CAR TYPE: ");
        car_type = sc.nextLine();
    }
}
