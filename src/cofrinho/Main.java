package cofrinho;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        while (true) {
            System.out.println("\n==== MENU COFRINHO ====");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total em reais");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao;
            try {
                if (!sc.hasNextLine()) return;
                opcao = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida!");
                continue;
            }

            switch (opcao) {
                case 1:
                case 2:
                    try {
                        Moeda moeda = lerMoeda(sc);
                        if (opcao == 1) {
                            cofrinho.adicionar(moeda);
                        } else {
                            cofrinho.remover(moeda);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Moeda ou valor inválido.");
                    }
                    break;
                case 3:
                    cofrinho.listar();
                    break;
                case 4:
                    cofrinho.totalConvertido();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
    private static Moeda lerMoeda(Scanner sc) {
        System.out.println("Escolha a moeda: 1-Real 2-Dólar 3-Euro");
        if (!sc.hasNextLine()) throw new IllegalArgumentException();
        int tipo = Integer.parseInt(sc.nextLine().trim());
        if (tipo < 1 || tipo > 3) throw new IllegalArgumentException();
        System.out.print("Valor: ");
        if (!sc.hasNextLine()) throw new IllegalArgumentException();
        double valor = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
        if (!Double.isFinite(valor) || valor <= 0) throw new IllegalArgumentException();
        switch (tipo) {
            case 1: return new Real(valor);
            case 2: return new Dolar(valor);
            default: return new Euro(valor);
        }
    }
}
