package ppt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el host:");
        String host = sc.nextLine();
        System.out.println("Introduce tu nombre:");
        String nombre = sc.nextLine();
        try(Socket s = new Socket(host,Servidor.puerto);
            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter pw = new PrintWriter(s.getOutputStream(),true)){
            pw.println(nombre);
            String linea;
            while ((linea=br.readLine())!=null){
                String[] p = linea.split(" ",2);
                String tipo = p[0];
                if (tipo.equals("ESPERANDO")){
                    System.out.println("Esperando a que se conecte un rival");
                }
                else if(tipo.equals("PARTIDA")){
                    System.out.println("Empieza la partida");
                }
                else if(tipo.equals("JUGADA")){
                    pw.println(jugada(sc));
                }
                else if(tipo.equals("ESPERA")){
                    System.out.println("Esperando la jugada del rival");
                }
                else if(tipo.equals("RESULTADO")){
                    String[] r = linea.split(" ");
                    System.out.println("Tú: "+r[1]+"  -  Rival: "+r[2]);
                    if (r[3].equals("EMPATE")) {
                        System.out.println("Empate");
                    }
                    else if(r[3].equals("GANAS")){
                        System.out.println("Has ganado");
                    }
                    else{
                        System.out.println("Has perdido");
                    }
                    System.out.println("Fin de la partida. Vuelve a ejecutar el cliente para jugar otra.");
                    return;
                } else if (tipo.equals("ABANDONO")) {
                    System.out.println("Tu rival se ha desconectado. Fin de la partida.");
                    return;
                } else if (tipo.equals("ERROR")) {
                    System.out.println("Error: " + p[1]);
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    private static String jugada(Scanner sc){
        while (true){
            System.out.print("1 = Piedra, 2 = Papel, 3 = Tijera: ");
            String s = sc.nextLine();
            if(s==null){
                return "SALIR";
            }
            s=s.trim();
            if(s.equals("1")){
                return "PIEDRA";
            }
            else if(s.equals("2")){
                return "PAPEL";
            }
            else if(s.equals("3")){
                return "TIJERA";
            }
            System.out.println("Escribe 1, 2 o 3");
        }
    }
}