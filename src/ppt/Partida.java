package ppt;

public class Partida {
    private final Jugador a;
    private final Jugador b;
    private boolean terminada;

    public Partida(Jugador a,Jugador b){
        this.a=a;
        this.b=b;
    }

    public synchronized void empezar(){
        a.enviar("PARTIDA "+b.getNombre());
        b.enviar("PARTIDA "+a.getNombre());
        a.enviar("JUGADA");
        b.enviar("JUGADA");
    }

    public synchronized void jugar(Jugador jugador,String jugada){
        if(terminada){
            return;
        }
    }
    public synchronized void revancha(Jugador jugador, boolean quiere){

    }

    private static int comparar(String x, String y){
        if(x.equals(y)){
            return 0;
        }
        if (x.equals("PIEDRA")&&y.equals("TIJERA")
                || x.equals("PAPEL")&&y.equals("PIEDRA")
                || x.equals("TIJERA")&&y.equals("PAPEL")){
            return 1;
        }
        else {
            return 2;
        }
    }

    private static String texto(int ganador,int yo){
        if (ganador==0){
            return "EMPATE";
        }
        if (ganador==yo){
            return "GANAS";
        }
        else {
            return "PIERDES";
        }
    }
}
