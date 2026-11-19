public class Main {
    public static void main(String[] args) {
        //Creamos el motor de reproducción (Notificador)
        ReproductorMultimedia reproductor = new ReproductorMultimedia();
        //Creamos las tres vistas de la interfaz (Suscriptores)
        ObservadorReproductor barraInferior = new BarraControlInferior();
        ObservadorReproductor miniatura = new VentanaMiniatura();
        ObservadorReproductor widget = new WidgetPantallaPrincipal();
        //Suscribimos las tres vistas al reproductor
        reproductor.suscribir(barraInferior);
        reproductor.suscribir(miniatura);
        reproductor.suscribir(widget);
        //Simulamos acciones del usuario: todas las vistas se actualizan al instante
        reproductor.reproducir("De Música Ligera - Soda Stereo");
        reproductor.pausar();
        reproductor.reproducir("Crimen - Gustavo Cerati");
        //Simulamos que el usuario cierra la ventana flotante de miniatura
        System.out.println("\nCerrando Ventana Miniatura (desuscribiendo)...");
        reproductor.desuscribir(miniatura);
        //Detenemos la reproducción: solo se actualizan las 2 vistas activas
        reproductor.detener();
    }
}