import java.util.Scanner;

public class App {
    private static void create_menu() {
        System.out.println("1. Fahrenheit to Celcius");
        System.out.println("2. Celcius to Fahrenheit");
        System.out.println("0. Exit");
        System.out.print("Nhap vao lua chon cua ban: ");
    }

    private static void c_to_f (double celcius) {
        double fahrenheit = celcius * (9.0/5) + 32;
        System.out.println("=> " +celcius +"C = " +fahrenheit+ "F");
        System.out.println("_________________________");
    }

    private static  void f_to_c (double fahrenheit) {
        double celcius = (5.0 / 9) * (fahrenheit - 32);
        System.out.println("=> " +fahrenheit +"F = " +celcius+ "C");
        System.out.println("_________________________");
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            create_menu();
            choice = scanner.nextInt();
            if(choice < 0 || Math.abs(choice) != choice) {
                System.out.println("=> Invalid input !!");
                System.out.println("_________________________");
            } else {
                switch (choice) {
                case 1:
                    System.out.print("Nhap vao gia tri Fahrenheit: ");
                    double fahrenheit = scanner.nextDouble();
                     f_to_c(fahrenheit);
                    break;

                case 2:
                    System.out.print("Nhap vao gia tri Celcius: ");
                    double celcius = scanner.nextDouble();
                     c_to_f(celcius);
                    break;
                case 0:
                    System.out.println("BYE !!");
                    return;    
                default:
                System.out.println("=> Invalid input !!");
                System.out.println("_________________________");
                break;
            }
            }


            
        } while (true) ;

    }
}
