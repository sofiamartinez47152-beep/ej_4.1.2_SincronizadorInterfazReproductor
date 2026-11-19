public class VentanaMiniatura implements ObservadorReproductor {
    //Reacciona automáticamente adaptando el formato a una vista compacta
    @Override
    public void actualizar(String cancionActual, EstadoReproduccion estado){
        String icono = (estado == EstadoReproduccion.REPRODUCIENDO) ? "⏸" : (estado == EstadoReproduccion.PAUSADO ? "▶" : "⏹");
        System.out.println(" -> [Ventana Miniatura] " +icono+ " " +cancionActual);
    }
}