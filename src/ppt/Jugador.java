package ppt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Jugador implements Runnable{
    private final Socket s;
    private final BufferedReader br;
    private final PrintWriter pw;
    private String nombre;

    public String getNombre(){
        return this.nombre;
    }

    public Jugador(Socket s) throws IOException {
        this.s=s;
        this.br=new BufferedReader(new InputStreamReader(s.getInputStream()));
        this.pw=new PrintWriter(s.getOutputStream(),true);
    }

    public synchronized void enviar(String mensaje){
        pw.println(mensaje);
    }

    @Override
    public void run() {
        try {
            String nombre = br.readLine();
            if (nombre==null){
                return;
            }
            this.nombre=nombre.trim();

            Servidor.emparejar(this);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
