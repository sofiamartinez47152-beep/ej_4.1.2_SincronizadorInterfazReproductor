public class WidgetPantallaPrincipal implements ObservadorReproductor {
    //Reacciona automáticamente actualizando el widget de inicio
    @Override
    public void actualizar(String cancionActual, EstadoReproduccion estado){
        System.out.println(" -> [Widget Inicio] Sonando ahora: " +cancionActual+ " (" +estado+ ")");
    }
}