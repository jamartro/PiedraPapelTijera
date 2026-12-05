package ppt;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {
    protected static final int puerto = 6666;
    private static Jugador esperando;
    public static void main(String[] args){
        ExecutorService pool = Executors.newCachedThreadPool();
        try(ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor de piedra, papel o tijera en el puerto "+puerto);
            while (true){
                try (Socket cliente = ss.accept()){
                    pool.execute(new Jugador(cliente));
                }
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    public static synchronized void emparejar(Jugador jugador){
        if(esperando==null){
            esperando=jugador;
            jugador.enviar("ESPERANDO");
        } else {
            Jugador rival = esperando;
            esperando=null;
            Partida partida = new Partida(jugador,rival);

        }
    }
}
