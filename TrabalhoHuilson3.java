import java.util.ArrayList;
import java.util.List;

class Pessoa {
    private int id;
    private String nome;

    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome;
    }
}

public class App3 {
    // "Banco de dados" em memória
    private static List<Pessoa> pessoas = new ArrayList<>();

    // Função de busca (simulando SELECT com filtro LIKE)
    public static List<Pessoa> buscarPorNome(String filtro) {
        List<Pessoa> resultado = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p.getNome().toLowerCase().contains(filtro.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        // Inserindo dados simulados
        pessoas.add(new Pessoa(1, "Ana"));
        pessoas.add(new Pessoa(2, "Carlos"));
        pessoas.add(new Pessoa(3, "Beatriz"));
        pessoas.add(new Pessoa(4, "João"));
        pessoas.add(new Pessoa(5, "Mariana"));

        // Exemplo de filtro
        String filtro = "a"; // como se fosse o parâmetro da busca
        List<Pessoa> encontrados = buscarPorNome(filtro);

        if (encontrados.isEmpty()) {
            System.out.println("Nenhuma pessoa encontrada com '" + filtro + "'");
        } else {
            System.out.println("Pessoas encontradas com '" + filtro + "':");
            for (Pessoa p : encontrados) {
                System.out.println(p);
            }
        }
    }
}


// Aluno : Paulo José Veroneze