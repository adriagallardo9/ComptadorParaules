import java.io.*;
import java.util.Scanner;

public class ComptadorParaules {

    public static void main(String[] args) {
        String fitxerEntrada = "entrada.txt";
        String fitxerSortida = "sortida.txt";
        
        int totalParaules = 0;

        try (Scanner lector = new Scanner(new File(fitxerEntrada))) {
            
            while (lector.hasNext()) {
                lector.next();
                totalParaules++;
            }
            
            System.out.println("S'han comptat " + totalParaules + " paraules.");

        } catch (FileNotFoundException e) {
            System.out.println("Error: El fitxer '" + fitxerEntrada + "' no s'ha trobat.");
            return; 
        } catch (Exception e) {
            System.out.println("Ha sorgit un error inesperat durant la lectura.");
        }

        try (PrintWriter escriptor = new PrintWriter(new FileWriter(fitxerSortida))) {
            
            escriptor.println("Nombre total de paraules: " + totalParaules);
            System.out.println("Resultat guardat correctament a " + fitxerSortida);

        } catch (IOException e) {
            System.out.println("Error en intentar escriure al fitxer de sortida.");
        }
    }
}