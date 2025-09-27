import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, IOException {
        Busquedas x = new Busquedas();
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuál será el nodo raíz?");
        String nodoRaiz = scanner.nextLine();
        nodoRaiz = nodoRaiz.toUpperCase();
        char raiz = nodoRaiz.charAt(0);

        System.out.print("¿Cuál es el nodo objetivo?");
        String nodoObjetivo = scanner.nextLine();
        nodoObjetivo = nodoObjetivo.toUpperCase();
        char objetivo = nodoObjetivo.charAt(0);

        scanner.close();

        x.busquedaBFS(objetivo, raiz);
        System.out.println("");
        //x.busquedaDFS(objetivo, raiz);
    }
}