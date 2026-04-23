import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    public Stack<PaginaWeb> visitarPagina(Stack<PaginaWeb> pila, Scanner sc) {

        PaginaWeb p = new PaginaWeb();

 
            System.out.println("Ingrese la URL:");
            String url = sc.next();
            p.setUrl(url);

            System.out.println("Ingrese el titulo:");
            String titulo = sc.next();
            p.setTitulo(titulo);

            System.out.println("Ingrese la fecha de acceso:");
            String fecha = sc.next();
            p.setFechaAcceso(fecha);
            System.out.println(" ");
        pila.push(p);

        return pila;
    }
    public Stack<PaginaWeb> retroceder(Stack<PaginaWeb> pila){
            if (!pila.isEmpty()) {

                
            PaginaWeb eliminada = pila.pop();

            System.out.println("Se eliminó: " + eliminada.getTitulo());
            System.out.println(" ");

        
             if (!pila.isEmpty()) {
            System.out.println("Página actual: " + pila.peek().getTitulo());
            } else {
            System.out.println("No hay más páginas en el historial");
            System.out.println(" ");
            }

            } else {
            System.out.println("La pila está vacía");
            System.out.println(" ");
            }

    return pila;

    }
    public Stack<PaginaWeb> verHistorial(Stack<PaginaWeb> pila) {

    if (!pila.isEmpty()) {

        for (PaginaWeb p : pila) {
            System.out.println("URL: " + p.getUrl());
            System.out.println("Título: " + p.getTitulo());
            System.out.println("Fecha: " + p.getFechaAcceso());
            System.out.println("---------------------");
        }

    } else {
        System.out.println("El historial está vacío");
    }

    return pila;
}
}