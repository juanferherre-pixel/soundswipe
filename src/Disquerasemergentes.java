public class Disquerasemergentes extends Disqueras{
    String redes;
    String directivos;
    int añodeinicio;
    String colaboraciones;

    public Disquerasemergentes(String nombredisquera, String descripcion, int numeroartistas, Void verificaccion, String redes, String directivos, int añodeinicio, String colaboraciones) {
        super(nombredisquera, descripcion, numeroartistas, verificaccion);
        this.redes = redes;
        this.directivos = directivos;
        this.añodeinicio = añodeinicio;
        this.colaboraciones = colaboraciones;
    }
}
