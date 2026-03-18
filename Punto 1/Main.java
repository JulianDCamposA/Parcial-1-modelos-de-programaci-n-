public class Main {
    public static void main(String[] args) {

        Metromovil sistema = new Metromovil();

        Observer carolina = new CarolinaNino();
        Observer samuel = new SamuelPerez();
        Observer roberto = new RobertoMena();

        sistema.agregarObserver(carolina);
        sistema.agregarObserver(samuel);
        sistema.agregarObserver(roberto);

        sistema.nuevoEvento("Bus electrico disponible");
        

        sistema.nuevoEvento("Cambio de ruta por mantenimiento");
        

        sistema.nuevoEvento("Congestion en estacion central");
    }
}
