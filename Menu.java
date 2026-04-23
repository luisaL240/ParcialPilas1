import java.util.Scanner;
import java.util.Stack;
public class Menu {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        
        Stack<PaginaWeb> pila = new Stack<>();
        Metodos m = new Metodos();
        boolean bandera = true;
        while (bandera) {
            System.out.println("Bienvenidos");
            System.out.println("Por favor seleccione la acción a realizar");
            System.out.println("1. Visitar página web");
            System.out.println("2. Retroceder");
            System.out.println("3. Ver historial ");
            System.out.println("4. Salir");
            System.out.println(" ");
            int opc = sc.nextInt();
            switch (opc) {
                case 1:
                    pila = m.visitarPagina(pila, sc);
                    break;
                case 2:
                    pila = m.retroceder(pila);
                    break;
                case 3:
                    pila = m.verHistorial(pila);
                    break;
                case 4:
                    System.out.println("Hasta luego");
                    bandera= false;
                    break;
            
                default:
                    System.out.println("Esta Opción no es valida");
                    break;
            }

        }
    }
}
