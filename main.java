import java.util.Scanner;
public class harmoni_sayi_bulma {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("a sayısını giriniz :");
        int a = inp.nextInt();
        double result = 0.0;
        for(double i = 1.0; i <= a; i++){
            result += (1/i);
            // 1. döngü i = 1 result = 0 + (1/1) = 1;
            //2. döngü i = 2 result = 1 + (1/2) = 1.5;
         }
        System.out.print(result);

    }
}
