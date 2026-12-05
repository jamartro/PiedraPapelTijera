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

            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}