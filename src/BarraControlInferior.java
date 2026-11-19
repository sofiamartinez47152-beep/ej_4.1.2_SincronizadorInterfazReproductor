public class BarraControlInferior implements ObservadorReproductor {
    //Reacciona automáticamente al aviso del reproductor
    @Override
    public void actualizar(String cancionActual, EstadoReproduccion estado){
        System.out.println(" -> [Barra Inferior] Mostrando: '" +cancionActual+ "' | Estado: " +estado);
    }
}