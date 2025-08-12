public class Oyente extends Usuario{
    public Oyente(String nombre, int edad, String correo, boolean verificacion, String pais) {
        super(nombre, edad, correo, verificacion, pais);
    }

    @Override
    public void mostrarPerfil() {
        return;
    }
}
