package malaspalabras1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


public class Test
{
    
 static ArrayList<String> tpalabros = new ArrayList <String>
 (Arrays.asList("caca","culo","pedo","pis"));

    
    public static void main ( String argv[]){
    	String linea = "";
    	do {
    		try {
    			Scanner sc= new Scanner(System.in);
                System.out.println("Introduce tus mensajes, o pulsa . Para terminar:");
                 
                linea = leerLineaOK(sc);
                if (!linea.equals(".")) {
					System.out.println("OK.");
				}
			} catch (BurradaNOException e) {
				System.out.println(e.getMessage());
			}
		} while (!linea.equals("."));
       System.out.println("fin del programa");
    }
     
    public static String leerLineaOK (Scanner sc) throws BurradaNOException {
        String linea = sc.nextLine();
    	for (String palabra : tpalabros) {
			if (linea.toLowerCase().contains(palabra)) {
				throw new BurradaNOException(palabra);
			}
		}
        return linea;
    }
}

