public class SamuelPerez implements Observer {

    @Override
    public void actualizar(String evento) {
        System.out.println("Samuel : publica en redes sociales el boletin sobre  " + evento);
    }
}
