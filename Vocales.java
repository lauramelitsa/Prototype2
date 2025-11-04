import java.util.Scanner;

public class Vocales {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Ingresa una palabra: ");

    String palabra = scanner.nextLine().toLowerCase();
    
    int contador = 0;

    for(int i = 0; i < palabra.length(); i++){
        char letra = palabra.charAt(i);

        if(letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
            contador++;
        }
    }
    
    System.out.println("numero de vocales " + contador);

 }
}
