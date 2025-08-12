public abstract class Usuario {
    protected String nombre;
    protected int edad;
    protected String correo;
    protected boolean verificacion;
    protected String pais;

    public Usuario(String nombre, int edad, String correo, boolean verificacion, String pais) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.verificacion = verificacion;
        this.pais = pais;
    }
    public abstract void mostrarPerfil();
}
