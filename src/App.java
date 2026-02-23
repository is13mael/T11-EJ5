import java.io.BufferedReader;
import java.io.FileReader;

public class App {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Uso: java ContadorPalabras <nombre_fichero> <palabra>");
            System.exit(1);
        }

        String nombreFichero = args[0];
        String palabraBuscada = args[1].toLowerCase();
        int ocurrencias = 0;

        try(BufferedReader lector = new BufferedReader(new FileReader(nombreFichero))){
            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] palabras = linea.toLowerCase().split("[^a-záéíóúüñ]+");

                for(String palabra : palabras){
                    if (palabra.equals(palabraBuscada)) {
                        ocurrencias++;
                    }
                }
            }
            System.out.println("La palabra \"" + args[1] + "\" aparece " + ocurrencias + " veces en el fichero \"" + nombreFichero + "\".");
        }
    }
}
