public abstract class Disqueras {
    String nombredisquera;
    String descripcion;
    int numeroartistas;
    Void verificaccion;

    public Disqueras(String nombredisquera, String descripcion, int numeroartistas, Void verificaccion) {
        this.nombredisquera = nombredisquera;
        this.descripcion = descripcion;
        this.numeroartistas = numeroartistas;
        this.verificaccion = verificaccion;
    }
}
