import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String palabrasecreta="inteligencia";
        int intentosMaximos=10;
        int intentos=0;
        boolean palabradivinada = false;
        char[] letrasAdivinadas=new char[palabrasecreta.length()];
        for (int i = 0; i <letrasAdivinadas.length ; i++) {
            letrasAdivinadas[i]='_';
        }
        while (!palabradivinada && intentos < intentosMaximos){
            System.out.println("Palabra a adivinar: "+String.valueOf(letrasAdivinadas)+" ("+palabrasecreta.length()+" letras)");
            System.out.println("Introduce una letra,porfavor");
            char letra = Character.toLowerCase(scanner.next().charAt(0));
            boolean letraCorrecta = false;
            for (int i = 0; i <palabrasecreta.length() ; i++) {
                if (palabrasecreta.charAt(i)==letra) {
                    letrasAdivinadas[i] = letra;
                    letraCorrecta=true;
                }
            }
            if (!letraCorrecta){
                intentos++;
                System.out.println("Incorrectos, Te quedan "+(intentosMaximos-intentos)+" intentos" );
            }
            if(String.valueOf(letrasAdivinadas).equals(palabrasecreta)){
                palabradivinada = true;
                System.out.println("Felicidades advinaste la palabra secreta : "+palabrasecreta);
            }
        }
        if (!palabradivinada){
            System.out.println("Que pena te quedaste sin intentos GAME OVER");
        }
        scanner.close();
    }
}
