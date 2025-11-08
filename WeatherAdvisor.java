import java.util.Scanner;

public class WeatherAdvisor{
    public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa el número inicial del rango: ");
        int inicio = scanner.nextInt();

        System.out.print("Ingresa el número final del rango: ");
        int fin = scanner.nextInt();

        for (int i = 1; i <= 100; i++) {
    if ((i%3) == 0){
     System.out.println("Fizz El Número Seria multiplo de 3 : " + i);    
    }
    if ((i%5) == 0){
    System.out.println("Buzz El Numero seria multiplo de 5: " + i);
    }
    if ((i%7) ==0){
    System.out.println("Flash El numerio seria multiplo de 7: " +i);
    }
    if ((i%3)== 0 && (i%5) ==0){
    System.out.println("FizzBuzzBoom Para ambos metodos: " + i);
    }
    System.out.println("el resultado seria el mismo: " +i);
    
}
scanner.close();


    }
}

 
