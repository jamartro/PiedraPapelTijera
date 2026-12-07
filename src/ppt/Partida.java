package ppt;

public class Partida {
    private final Jugador a;
    private final Jugador b;
    private boolean terminada;
    private String jugadaA;
    private String jugadaB;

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
        if (jugador == a) {
            if (jugadaA != null) {
                jugador.enviar("ERROR Ya has jugado en esta ronda");
                return;
            }
            jugadaA = jugada;
        } else {
            if (jugadaB != null) {
                jugador.enviar("ERROR Ya has jugado en esta ronda");
                return;
            }
            jugadaB = jugada;
        }
        if (jugadaA == null || jugadaB == null){
            jugador.enviar("ESPERA");
            return;
        }
        int ganador = comparar(jugadaA, jugadaB);
        a.enviar("RESULTADO " + jugadaA + " " + jugadaB + " " + texto(ganador, 1));
        b.enviar("RESULTADO " + jugadaB + " " + jugadaA + " " + texto(ganador, 2));
        terminada = true;
    }
    public synchronized void abandono(Jugador jugador){
        if(terminada){
            return;
        }
        terminada=true;
        Jugador rival;
        if (jugador == a) {
            rival = b;
        } else {
            rival = a;
        }
        rival.enviar("ABANDONO");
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
