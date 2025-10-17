import java.util.*;

/**
 * Classe principal que implementa o jogo de inverter palavras.
 * 
 * O programa permite ao usuário:
 * <ul>
 *     <li> invertir el orden de una   frase (invirtiendo el orden de las palabras) </li>
 *     <li> Ver las frases ya puestas , e orden alfabetico </li>
 *     <li> Deshacer la última inversión </li>
 *     <li> Invertir las letras de cada palabra </li>
 *     <li> Sair del  programa </li>
 * </ul>
 * 
 * Utiliza:
 * <ul>
 *     <li> Una pilha para almazenar  el  histórico de inversiones </li>
 *     <li> Uma lista para armazenar as frases originais </li>
 * </ul>
 * 
 * @author Daniel Enrique Howell Paz 
 * @version 1.0
 */
public class Jogo {
    private static final Scanner scanner =new Scanner(System.in);
    private static final List<String> frasesOriginal = new ArrayList<>();
    private static final Deque<String> historico = new ArrayDeque<>();
    private static final int LIMITE_HISTORICO = 5;

    /**
     * Método principal que inicia el programa.
     * 
     * @param args Argumentos de linia de comando (no utilizados).
     */
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = lerEntero("Escoge una opcion : ");
            switch (opcion) {
                case 1 -> invertirFrase();
                case 2 -> mostrarFrasesInsertadas();
                case 3 -> DeshacerUltimaInvercion();
                case 4 -> invertirLetras();
                case 5 -> System.out.println("Saliendo del  programa!");
                default -> System.out.println("Opcion  invalida! Intente de nuevo.");
            }
        } while (opcion != 5);
    }
    /**
     * Exibe el menu principal del juego.
     */
    private static void mostrarMenu() {
        System.out.println("\n==== Juego de invertir las palabras ===");
        System.out.println("1 - Inverter una nueva frase");
        System.out.println("2 - Ver frases ya insertadas");
        System.out.println("3 - Deshacer  la ultima inversion");
        System.out.println("4 - Invertir las letras de cada palabra");
        System.out.println("5 - Salir");
        System.out.println("=====================================");
    }
    /**
     * Lee un entero del teclado con manejo de errores.
     *
     * @param mensagemMensaje que se mostrará al usuario.
     * @return El número entero leído.
     */
    private static int lerEntero(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite un numero valido!");
            }
        }
    }
    /**
     * Solicita al usuario una oración, invierte el orden de las palabras y muestra el resultado.
     * También almacena las oraciones originales e invertidas en las estructuras adecuadas. 
     */
    private static void invertirFrase() {
        System.out.print("Escribe una frase : ");
        String frase = scanner.nextLine();
        frasesOriginal.add(frase);
        
        String fraseInvertida = invertirOrdenDeLasPalabras(frase);
        System.out.println("Frase original: " + frase);
        System.out.println("Frase invertida: " + fraseInvertida);
        adicionarAlHistorico(fraseInvertida);
    }
    /**
     * Invierte el orden de las palabras en una oración, utilizando una pila.     * 
     * @param frase Frase original.
     * @return Frase con la orden de las palabras invertidas 
     */
    private static String invertirOrdenDeLasPalabras(String frase) {
        Stack<String> pila = new Stack<>();
        String[] palabras = frase.split(" ");

        for (String palabra : palabras) {
            pila.push(palabra);
        }
        
        StringBuilder invertida = new StringBuilder();
        while (!pila.isEmpty()) {
            invertida.append(pila.pop()).append(" ");
        }

       
        return invertida.toString().trim();
    }
    /**
     * Exibe todas as frases originais armazenadas, em ordem alfabética.
     */
    private static void mostrarFrasesInsertadas() {
        if (frasesOriginal.isEmpty()) {
            System.out.println("No se han escrito frases.");
            return;
        }
        List<String> ordenadas = new ArrayList<>(frasesOriginal);
        Collections.sort(ordenadas);
        System.out.println("\n--- Frases Insertadas (Ordem Alfabética) ---");
        for (String frase : ordenadas) {
            System.out.println(frase);
        }
    }

    /**
     * Deshace la última inversión realizada, eliminándola del historial.
     */
    private static void DeshacerUltimaInvercion() {
        if (historico.isEmpty()) {
            System.out.println("No hay inversion que deshacer.");
            return;
        }
        String removida = historico.pop();
        System.out.println("Última inversión deshecha: " + removida);
    }
    /**
     * Invierte las letras de cada palabra individualmente, manteniendo el orden de las palabras.
     */
    private static void invertirLetras() {
        System.out.print("Escribe  una frase: ");
        String frase = scanner.nextLine();
        frasesOriginal.add(frase);
        
        String[] palabras = frase.split(" ");
        StringBuilder resultado = new StringBuilder();

        for (String palabra : palabras) {
            String invertida = new StringBuilder(palabra).reverse().toString();
            resultado.append(invertida).append(" ");
        }

        String fraseFinal = resultado.toString().trim();
        System.out.println("Frase original: " + frase);
        System.out.println("Frase con letras invertidas: " + fraseFinal);
        adicionarAlHistorico(fraseFinal);
    }
    /**
     * Añade una frase al historial, respetando el límite máximo.
     *
     * @param frase Oración invertida para agregarla a la historia.
     */
    private static void adicionarAlHistorico(String frase) {
        if (historico.size() == LIMITE_HISTORICO) {
            historico.removeLast(); // remover las mas vieja 
        }
        historico.push(frase);
    }
}
