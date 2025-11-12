public class Main  {
    public static void main(String[] args){

        int distanciaMeta = 100;

        FinalCarrera carrera = new FinalCarrera();

        Coche coche1= new Coche("coche1", 20, distanciaMeta, carrera);
        Coche coche2= new Coche("coche2", 20,distanciaMeta,carrera );
        Coche coche3= new Coche("coche3", 20,distanciaMeta, carrera);
        Coche coche4= new Coche("coche4", 20,distanciaMeta,carrera);
        Coche coche5= new Coche("coche5", 30,distanciaMeta,carrera);

        coche1.start();
        coche2.start();
        coche3.start();
        coche4.start();
        coche5.start();
        //adsasdasdaaaa
    }
}
