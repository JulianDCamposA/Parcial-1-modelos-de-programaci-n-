public class RecomendacionPopularidad implements EstrategiaRecomendacion {

    @Override
    public void recomendar(String usuario) {
        System.out.println("Recomendando a " + usuario + " contenido popular en la plataforma.");
    }
}
