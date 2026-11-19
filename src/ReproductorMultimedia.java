import java.util.ArrayList;
import java.util.List;

public class ReproductorMultimedia {
    //Lista privada: encapsula los observadores de forma segura para que nadie afuera la modifique directo
    private final List<ObservadorReproductor> suscriptores;
    private String cancionActual;
    private EstadoReproduccion estadoActual;

    public ReproductorMultimedia() {
        this.suscriptores = new ArrayList<>();
        this.cancionActual = "Ninguna";
        this.estadoActual = EstadoReproduccion.DETENIDO;
    }
    //Agrega una vista a la lista, validando que no sea nula ni esté repetida
    public void suscribir(ObservadorReproductor suscriptor){
        if(suscriptor != null && !suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    //Quita una vista de la lista para que deje de recibir notificaciones
    public void desuscribir(ObservadorReproductor suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Recorre una copia segura de la lista y avisa a todas las vistas al mismo tiempo
    private void notificarSuscriptores(){
        for(ObservadorReproductor suscriptor : new ArrayList<>(suscriptores)){
            suscriptor.actualizar(cancionActual, estadoActual);
        }
    }
    //Lógica de negocio: cada cambio de estado dispara la notificación automática
    public void reproducir(String cancion){
        this.cancionActual = cancion;
        this.estadoActual = EstadoReproduccion.REPRODUCIENDO;
        System.out.println("\n[Reproductor] Cambió a REPRODUCIENDO: " +cancionActual);
        notificarSuscriptores();
    }
    public void pausar(){
        this.estadoActual = EstadoReproduccion.PAUSADO;
        System.out.println("\n[Reproductor] Cambió a PAUSADO: " +cancionActual);
        notificarSuscriptores();
    }
    public void detener(){
        this.estadoActual = EstadoReproduccion.DETENIDO;
        System.out.println("\n[Reproductor] Cambió a DETENIDO");
        notificarSuscriptores();
    }
}