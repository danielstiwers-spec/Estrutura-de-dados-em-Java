import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args){
        ArrayList<String> fila = new ArrayList<>();

        fila.add("Lucas");
        fila.add("João");
        fila.add("Gabriel");
        fila.add("Mateus");
        fila.add("Marcos");

        System.out.println("Fila completa: " + fila);
        System.out.println("Primeiro aluno: " + fila.get(0));
        System.out.println("Último aluno: " + fila.get(fila.size() - 1));
        System.out.println("Quantidade aguardando: " + fila.size());

        fila.remove(0);
        fila.remove("Gabriel");

        System.out.println("Fila atualizada: " + fila);
        System.out.println("Novo total aguardando: " + fila.size());
    }
}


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