//Contrato común: todas las vistas deben implementar este metodo
public interface ObservadorReproductor{
    void actualizar(String cancionActual, EstadoReproduccion estado);
}