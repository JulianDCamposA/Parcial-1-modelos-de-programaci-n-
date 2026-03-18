public class User {

    private String nombre;
    private EstrategiaRecomendacion estrategia;

    public User(String nombre, EstrategiaRecomendacion estrategia) {
        this.nombre = nombre;
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaRecomendacion estrategia) {
        this.estrategia = estrategia;
    }

    public void generarRecomendacion() {
        if (estrategia == null) {
            System.out.println(nombre + " no tiene estrategia asignada.");
        } else {
            estrategia.recomendar(nombre);
        }
    }

    public String getNombre() {
        return nombre;
    }
}