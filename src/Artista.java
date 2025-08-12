public class Artista extends Usuario{
    String generoprincipal;
    String nombreartisitco;
    String descripcion;

    public Artista(String nombre, int edad, String correo, boolean verificacion, String pais, String generoprincipal, String nombreartisitco, String descripcion) {
        super(nombre, edad, correo, verificacion, pais);
        this.generoprincipal = generoprincipal;
        this.nombreartisitco = nombreartisitco;
        this.descripcion = descripcion;
    }

    @Override
    public void mostrarPerfil() {
        System.out.println("Artista: "+ nombreartisitco + ", " +
                            "Edad: " + edad + ", "+
                            "Pais: "+ pais + ", " +
                            "generoprincipal: "+ generoprincipal + ", " +
                            "descripcion: " + descripcion + ", "+
                             verificacion);
    }
}
