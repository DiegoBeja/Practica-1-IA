import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Busquedas {

    public Busquedas(){

    }

    public void busquedaDFS(char objetivo, char raiz) throws IOException {
        Map<Character, List<Character>> grafo = leerListaAdyacencia("C:\\Users\\bombo\\OneDrive\\Desktop\\6to\\IA\\Practica1\\Practica1\\src\\pruebas.txt");
        List<Character> visitados = new ArrayList<>();
        Deque<Character> pila = new ArrayDeque<>();

        pila.push(raiz);

        while(!pila.isEmpty()){
            char nodoActual = pila.pop();

            visitados.add(nodoActual);

            List<Character> hijos = grafo.getOrDefault(nodoActual, List.of());
            for(char x: hijos){
                pila.push(x);
            }

            System.out.println("~~DFS~~");
            System.out.println("Visitados=" + visitados.toString());
            System.out.println("Pila auxiliar=" + pila.toString());

            if(nodoActual == objetivo){
                System.out.println("Nodo referencia encontrado: " + nodoActual);
                return;
            }
        }
    }

    public void busquedaBFS(char objetivo, char raiz) throws IOException{
        Map<Character, List<Character>> grafo = leerListaAdyacencia("C:\\Users\\bombo\\OneDrive\\Desktop\\6to\\IA\\Practica1\\Practica1\\src\\pruebas.txt");
        Set<Character> visitados = new LinkedHashSet<>();
        Queue<Character> cola = new ArrayDeque<>();

        cola.offer(raiz);

        while(!cola.isEmpty()){
            char nodoActual = cola.poll();

            if(!visitados.contains(nodoActual)){
                visitados.add(nodoActual);

                List<Character> hijos = grafo.getOrDefault(nodoActual, List.of());
                for(char x: hijos){
                    if(!cola.contains(x)){
                        cola.offer(x);
                    }
                }

                System.out.println("~~BFS~~");
                System.out.println("Visitados=" + visitados.toString() );
                System.out.println("Cola auxiliar=" + cola.toString());

                if(nodoActual == objetivo){
                    System.out.println("Nodo referencia encontrado: " + nodoActual);
                    return;
                }
            }
        }
    }

    public Map<Character, List<Character>> leerListaAdyacencia(String rutaArchivo) throws IOException {
        Map<Character, List<Character>> grafo = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            boolean primeraLinea = true;
            List<Character> nodos = new ArrayList<>();

            while((linea = br.readLine()) != null){
                String[] partes = linea.trim().split("\\s+");
                if(primeraLinea){
                    for(int i = 1; i < partes.length; i++){
                        nodos.add(partes[i].charAt(0));
                    }
                    primeraLinea = false;
                } else {
                    char nodo = partes[0].charAt(0);
                    List<Character> vecinos = new ArrayList<>();

                    for(int i = 1; i < partes.length; i++){
                        if(Integer.parseInt(partes[i]) == 1){
                            vecinos.add(nodos.get(i - 1));
                        }
                    }
                    grafo.put(nodo, vecinos);
                }
            }
        }
        return grafo;
    }
}
