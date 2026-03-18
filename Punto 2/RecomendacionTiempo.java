public class RecomendacionTiempo implements EstrategiaRecomendacion {

    @Override
    public void recomendar(String usuario) {
        System.out.println("Recomendando a " + usuario + " contenido segun la duracion del contenido.");
    }
}
