import java.util.HashMap;

public class hashmap {
    public static void main(String[] args){
        HashMap<Integer, String> cursos = new HashMap<>();

        cursos.put(10, "ADS");
        cursos.put(20, "Engenharia Civil");
        cursos.put(30, "Bioquímica");
        cursos.put(40, "Economia");
        cursos.put(50, "Administração");

        System.out.println("Cursos cadastrados: " + cursos);
        System.out.println("Curso 10: " + cursos.get(10));
        System.out.println("Curso 30: " + cursos.get(30));

        if (cursos.containsKey(99)) {
            System.out.println(cursos.get(99));
        } else {
            System.out.println("Código de curso inválido!");
        }

        cursos.remove(30);

        System.out.println("Mapa atualizado: " + cursos);
    }
}