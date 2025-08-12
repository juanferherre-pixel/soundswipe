public class DisquerasOficiales extends Disqueras{
    String redes;
    String directivos;


    public DisquerasOficiales(String nombredisquera, String descripcion, int numeroartistas, Void verificaccion, String redes, String directivos) {
        super(nombredisquera, descripcion, numeroartistas, verificaccion);
        this.redes = redes;
        this.directivos = directivos;
    }
}
