import java.io.*;
import java.util.*;

class Contatinho {
    private String nome;
    private String email;
    private String telefone;
    private String categoria;

    public Contatinho(String nome, String email, String telefone, String categoria) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public String toString() {
        return nome + "#" + email + "#" + telefone + "#" + categoria;
    }
}

class Agenda {
    private List<Contatinho> lista = new ArrayList<>();

    // ---------- QUESTÃO 3 ----------
    public void addContatinho(Contatinho c) {
        lista.add(c);
    }

    public void ordenarLista() {
        Collections.sort(lista, (c1, c2) -> c1.getNome().compareToIgnoreCase(c2.getNome()));
    }

    public void salvarLista() {
        ordenarLista();

        try {
            FileWriter fw = new FileWriter("contatinhos.txt");
            for (Contatinho c : lista) {
                fw.write(c.toString() + "\n");
            }
            fw.close();
            System.out.println("Arquivo contatinhos.txt salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }

    // ---------- QUESTÃO 4 ----------
    public Contatinho buscarContatinhoPorNome(String nomeBuscado) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("contatinhos.txt"));
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split("#");

                String nome = partes[0];
                String email = partes[1];
                String telefone = partes[2];
                String categoria = partes[3];

                if (nome.equalsIgnoreCase(nomeBuscado)) {
                    br.close();
                    return new Contatinho(nome, email, telefone, categoria);
                }
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo.");
        }

        return null; // não achou
    }
}

public class questao3e4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Salvar contatinhos (Questão 3)");
        System.out.println("2 - Buscar contatinho (Questão 4)");
        System.out.print("Escolha: ");
        int opc = sc.nextInt();
        sc.nextLine(); // limpar buffer

        Agenda agenda = new Agenda();

        if (opc == 1) {
            // QUESTÃO 3
            agenda.addContatinho(new Contatinho("Nick Ferreira", "nick@gmail.com", "83988888", "Professor"));
            agenda.addContatinho(new Contatinho("Ana Costa", "ana@gmail.com", "11999999", "Amiga"));
            agenda.addContatinho(new Contatinho("Carlos Silva", "carlos@gmail.com", "81988888", "Trabalho"));

            agenda.salvarLista();

        } else if (opc == 2) {
            // QUESTÃO 4
            System.out.print("Nome do contatinho para buscar: ");
            String nome = sc.nextLine();

            Contatinho c = agenda.buscarContatinhoPorNome(nome);

            if (c != null) {
                System.out.println("Contatinho encontrado:");
                System.out.println(c.toString());
            } else {
                System.out.println("Contatinho não encontrado.");
            }
        } else {
            System.out.println("Opção inválida.");
        }

        sc.close();
    }
}
