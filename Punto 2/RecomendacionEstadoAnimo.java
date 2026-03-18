public class RecomendacionEstadoAnimo implements EstrategiaRecomendacion {

    @Override
    public void recomendar(String usuario) {
        System.out.println("Recomendando a " + usuario + " contenido según su estado de animo.");
    }
}
