import java.util.ArrayList;
import java.util.Scanner;

public class Pessoa {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> pessoas = new ArrayList<>();
        boolean encontrado = false;
        int posicao = 0;

        System.out.println("Informe o número de cadastros que deseja realizar: ");
        int qtdCadastros = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtdCadastros; i++) {
            System.out.println("Informe o nome para o cadastro: ");
            String nome = scanner.nextLine();
            pessoas.add(nome);
        }

        for (int i = 0; i < pessoas.size(); i++) {
            System.out.println(pessoas.get(i));
        }

        System.out.println("Informe o nome que você procura na lista de cadastros: ");
        String nomeProcurado = scanner.nextLine();

        for (int i = 0; i < pessoas.size(); i++) {
            if (nomeProcurado.equals(pessoas.get(i))) {
                encontrado = true;
                posicao = i;
                break;
            }
        }

        if (encontrado) {
            System.out.println("O nome informado foi encontrado na posição " + (posicao + 1));

        } else {
            System.out.println("O nome informado não foi encontrado! ");
        }

        scanner.close();

    }
}
