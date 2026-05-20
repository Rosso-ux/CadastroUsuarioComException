import java.util.Scanner;

public class CadastroUsuario {
    public static void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 18) {
            throw new IdadeInvalidaException("O usuario precisa ser maior de idade para se cadastrar.");
        }

        System.out.println("Usuario " + nome + ", foi cadastrado com sucesso.");
    }

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite o nome do usuario: ");
            String nome = scanner.nextLine();

            System.out.print("Digite a idade do usuario: ");
            int idade = scanner.nextInt();

            cadastrarUsuario(nome, idade);

        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Processo de cadastro finalizado.");
        }
    }
}