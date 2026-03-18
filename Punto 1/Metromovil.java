import java.util.ArrayList;
import java.util.List;

public class Metromovil implements Subject {

    private List<Observer> observers;
    private String evento;

    public Metromovil() {
        observers = new ArrayList<>();
    }

    @Override
    public void agregarObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void eliminarObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notificarObservers() {
        for (Observer o : observers) {
            o.actualizar(evento);
        }
    }

    public void nuevoEvento(String evento) {
        this.evento = evento;
        notificarObservers();
    }
}
