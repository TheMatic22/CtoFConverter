import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       double celcius = 0;
       boolean validInput = false;

       do{
           System.out.println("Enter Temperature in Celcius: ");
           if (input.hasNextDouble()){
               celcius = input.nextDouble();
               validInput = true;
           }else{
               System.out.println("Invalid Input. Please Enter a Valid Value.");
               input.nextLine();
           }
       }while (!validInput);
       double fahrenheit = (celcius * 9/5) + 32;

        System.out.printf("%.2f°C is %.2f°F\n", celcius, fahrenheit);

        input.close();
    }
}