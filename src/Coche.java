



public class Coche extends Thread{

    private String nombre;
    private int distanciaRecorrida;
    private int velocidadMax;
    private int distanciaMeta;
    FinalCarrera carrera;

    public Coche(String nombre, int velocidadMax, int distanciaMeta, FinalCarrera carrera) {
        this.nombre = nombre;
        this.distanciaRecorrida=0;
        this.velocidadMax=velocidadMax;
        this.distanciaMeta=distanciaMeta;
        this.carrera=carrera;

    }
    //carrera de coches que empizan la carrera y van avanzando distancia, pero la distancia es variable entre 0 y velocidadMax,
    // la carrera seguira mientras la distancia recorrida sea menor que la distancia meta. Al final un ranking.

    @Override
    public void run() {

        System.out.println(nombre + " ha arrancado de la salida");
        while (distanciaRecorrida < distanciaMeta) {


            int velocidadVariable = (int)(Math.random() * (velocidadMax + 1)); // distancia aleatorio entre 0 y velocidadMax
            //vamos sumando la velocidad.
            distanciaRecorrida += velocidadVariable;

            // para que no muestre la distancia recorrida
            // superior a la distancia meta.
            if (distanciaRecorrida > distanciaMeta) {
                distanciaRecorrida = distanciaMeta;
            }

            System.out.println(nombre + " lleva " + distanciaRecorrida +" metros " +"de " + distanciaMeta + " metros ");

            try {
                Thread.sleep(500); // pausa para simular tiempo

            } catch (InterruptedException e) {
                e.printStackTrace();
            }


        }

        System.out.println( nombre + " ha llegado a la meta!");
        carrera.mostrarRanking(nombre);





    }


//    public static void mostrarRanking() {
//
//        System.out.println("\n===== RANKING FINAL =====");
//        for (int i = 0; i < ranking.size(); i++) {
//            //ajustar las posiciones, el primero es el 1 y no el 0
//            System.out.println((i+1) + "º " + ranking.get(i));
//        }
//    }


}
