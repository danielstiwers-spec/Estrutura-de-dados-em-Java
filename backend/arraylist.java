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