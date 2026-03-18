public class RobertoMena implements Observer {

    @Override
    public void actualizar(String evento) {

        if (evento.toLowerCase().contains("mantenimiento")) {

            System.out.println("Roberto: atiende alerta por " + evento);

        } else if (evento.toLowerCase().contains("congestion")) {

            System.out.println("Roberto: atiende alerta en la estación " + evento);
        }
    }
}

