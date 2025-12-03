import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class App {

    private static List<Pessoa> bancoDeDados = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    
    private static Pessoa pessoaEmEdicao = null;

    public static void main(String[] args) {
        bancoDeDados.add(new Pessoa("João", "123", "Salvador", "BA"));
        bancoDeDados.add(new Pessoa("Maria", "456", "São Paulo", "SP"));
        bancoDeDados.add(new Pessoa("Pedro", "789", "Campinas", "SP"));

        tela01(); 
    }

    private static void tela01() {
        System.out.println("\nTELA 01");
        System.out.println("1. CADASTRAR");
        System.out.println("2. LISTAR");
        System.out.println("3. Sair");
        System.out.print("Escolha uma opção: ");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                pessoaEmEdicao = null; 
                tela02();
                break;
            case 2:
                tela03();
                break;
            case 3:
                System.out.println("Saindo da aplicação.");
                scanner.close();
                return;
            default:
                System.out.println("Opção inválida. Tente novamente.");
                tela01();
                break;
        }
    }
    private static void tela02() {
        System.out.println("\n TELA 02 (Formulário)");
        
        String nome = (pessoaEmEdicao != null) ? pessoaEmEdicao.getNome() : "";
        String numero = (pessoaEmEdicao != null) ? pessoaEmEdicao.getNumero() : "";
        String cidade = (pessoaEmEdicao != null) ? pessoaEmEdicao.getCidade() : "";
        String uf = (pessoaEmEdicao != null) ? pessoaEmEdicao.getUf() : "";

        System.out.print("Nome (" + nome + "): ");
        String novoNome = scanner.nextLine();
        if (!novoNome.isEmpty()) nome = novoNome;

        System.out.print("Número (" + numero + "): ");
        String novoNumero = scanner.nextLine();
        if (!novoNumero.isEmpty()) numero = novoNumero;

        System.out.print("Cidade (" + cidade + "): ");
        String novaCidade = scanner.nextLine();
        if (!novaCidade.isEmpty()) cidade = novaCidade;

        System.out.print("UF (" + uf + "): ");
        String novaUf = scanner.nextLine().toUpperCase();
        if (!novaUf.isEmpty()) uf = novaUf;

        if (pessoaEmEdicao == null) {
            pessoaEmEdicao = new Pessoa(nome, numero, cidade, uf);
        } else {
            pessoaEmEdicao = new Pessoa(nome, numero, cidade, uf); 
        }
        tela02Acoes();
    }
    
    private static void tela02Acoes() {
        System.out.println("\nTELA 02' (Ações)");
        System.out.println("Dados a serem salvos: " + pessoaEmEdicao);
        System.out.println("1. SALVAR");
        System.out.println("2. CANCELAR (Voltar ao menu principal)");
        System.out.println("3. EDITAR (Voltar ao formulário)");
        System.out.print("Escolha uma opção: ");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                if (bancoDeDados.contains(pessoaEmEdicao)) {
                    int index = bancoDeDados.indexOf(pessoaEmEdicao);
                    if (index != -1) {
                        bancoDeDados.remove(index);
                        bancoDeDados.add(index, pessoaEmEdicao); 
                    }
                    System.out.println("Registro atualizado com sucesso!");
                } else {
                    bancoDeDados.add(pessoaEmEdicao);
                    System.out.println("Registro salvo com sucesso!");
                }
                pessoaEmEdicao = null;
                tela01();
                break;
            case 2:
                pessoaEmEdicao = null;
                tela01();
                break;
            case 3:
                tela02();
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
                tela02Acoes();
                break;
        }
    }

    private static void tela03() {
        System.out.println("\nTELA 03 (Opções de Listagem)");
        System.out.println("1. TODOS");
        System.out.println("2. POR UF");
        System.out.println("3. Voltar (para TELA 01)");
        System.out.print("Escolha uma opção: ");

        int opcao = lerOpcao();

        switch (opcao) {
            case 1:
                tela04(bancoDeDados);
                break;
            case 2:
                tela05();
                break;
            case 3:
                tela01();
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
                tela03();
                break;
        }
    }

    private static void tela04(List<Pessoa> lista) {
        System.out.println("\nTELA 04 (Lista de Registros)");
        System.out.printf("| %-20s | %-10s | %-15s | %-5s |%n", "NOME", "NÚMERO", "CIDADE", "UF");
        System.out.println("------------------------------------------------------------------");

        for (Pessoa p : lista) {
            System.out.printf("| %-20s | %-10s | %-15s | %-5s |%n", p.getNome(), p.getNumero(), p.getCidade(), p.getUf());
        }
        System.out.println("------------------------------------------------------------------");
        
        System.out.println("Aperte ENTER para voltar...");
        scanner.nextLine(); 
        tela03(); 
    }

    private static void tela05() {
        System.out.println("\nTELA 05 (Filtro por UF)");
        System.out.print("Digite a UF para filtrar (Ex: SP, BA): ");
        String ufFiltro = scanner.nextLine().toUpperCase();
        List<Pessoa> listaFiltrada = bancoDeDados.stream()
                .filter(p -> p.getUf().equals(ufFiltro))
                .collect(Collectors.toList());

        if (listaFiltrada.isEmpty()) {
            System.out.println("Nenhum registro encontrado para a UF: " + ufFiltro);
            System.out.println("1. Tentar novamente");
            System.out.println("2. Voltar para TELA 03");
            System.out.print("Escolha uma opção: ");
            int opcao = lerOpcao();

            if (opcao == 1) {
                tela05();
            } else {
                tela03();
            }

        } else {
            tela04(listaFiltrada); 
        }
    }
    
    private static int lerOpcao() {
        try {
            String linha = scanner.nextLine();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}