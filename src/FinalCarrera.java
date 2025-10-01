import java.util.ArrayList;
import java.util.List;

public class FinalCarrera {

    private static List<String> ranking = new ArrayList<>();

    public static void mostrarRanking(String nombre) {
        ranking.add(nombre);

        if (ranking.size() == 5){
            System.out.println("\n===== RANKING =====");
            for (int i = 0; i < ranking.size(); i++) {
                //ajustar las posiciones, el primero es el 1 y no el 0
                System.out.println((i+1) + "º " + ranking.get(i));
            }
        }else{

        }
    }
}
