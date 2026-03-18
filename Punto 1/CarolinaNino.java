public class CarolinaNino implements Observer {

    @Override
    public void actualizar(String evento) {
        System.out.println("Carolina : Ajustando rutas con base en: " + evento);
    }
}
