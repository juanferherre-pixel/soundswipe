import java.util.List;

public class HipHop implements genero {
    public String getname(){
        return "HipHop";
    }

    @Override
    public List<String> getinfluencia() {
        return List.of("Jazz","Funk","soul","Rap");
    }

    @Override
    public boolean matchmood(String mood) {
        return mood.equalsIgnoreCase("energetica") || mood.equalsIgnoreCase("agresivo")||mood.equalsIgnoreCase("triste")||mood.equalsIgnoreCase("conciencia");
    }
}
