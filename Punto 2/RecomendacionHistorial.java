public class RecomendacionHistorial implements EstrategiaRecomendacion {

    @Override
    public void recomendar(String usuario) {
        System.out.println("Recomendando a " + usuario + " basado en su historial de consumo.");
    }
}
