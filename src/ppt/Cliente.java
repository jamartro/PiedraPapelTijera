package ppt;

import java.io.IOException;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args){
        try(Socket s = new Socket()){

        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
