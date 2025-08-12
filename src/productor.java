public class productor extends Usuario{

    String nombreartistico;
    String descripcion;

    public productor(String nombre, int edad, String correo, boolean verificacion, String pais, String nombreartistico, String descripcion) {
        super(nombre, edad, correo, verificacion, pais);
        this.nombreartistico = nombreartistico;
        this.descripcion = descripcion;
    }

    @Override
        public void mostrarPerfil() {
            System.out.println("Artista: "+ nombreartistico+ ", " +
                    "Edad: " + edad + ", "+
                    "Pais: "+ pais + ", " +
                    "descripcion: " + descripcion + ", "+
                    verificacion);
        }
}
