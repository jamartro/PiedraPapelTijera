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
    private Partida partida;

    public String getNombre(){
        return this.nombre;
    }
    public Partida getPartida(){
        return this.partida;
    }
    public void setPartida(Partida partida){
        this.partida=partida;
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

            String linea;
            while((linea=br.readLine())!=null){
                linea=linea.trim();
                if (linea.equals("PIEDRA") || linea.equals("PAPEL") || linea.equals("TIJERA")){
                    Partida p = partida;
                    if(p==null){
                        enviar("ERROR");
                    }
                    else {
                        p.jugar(this,linea);
                    }
                }
                else if (linea.equals("SI") || linea.equals("NO")) {
                    Partida p = partida;
                    if (p == null) {
                        enviar("ERROR");
                    } else {
                        p.revancha(this, linea.equals("SI"));
                    }
                } else {
                    enviar("Comando no valido");
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
