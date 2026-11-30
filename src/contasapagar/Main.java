package contasapagar;

import javax.swing.JOptionPane;
import contasapagar.estrutura.ListaContas;
import contasapagar.cadastro.Cadastro;
import contasapagar.cadastro.Consulta;
import contasapagar.cadastro.Exclusao;
import contasapagar.baixa.Baixa;
import contasapagar.relatorios.BalancoDespesas;
import contasapagar.relatorios.ContasVencidas;
import contasapagar.relatorios.Relatorios;
import contasapagar.modelo.Conta;

public class Main {

    public static void main(String[] args) {

        ListaContas lista = new ListaContas();

        int opcao;

        do {

            String entrada = JOptionPane.showInputDialog(
                    "===== SISTEMA DE CONTAS A PAGAR =====\n\n"
                    + "1 - Cadastrar conta\n"
                    + "2 - Consultar conta\n"
                    + "3 - Excluir conta\n"
                    + "4 - Dar baixa em conta\n"
                    + "5 - Relatórios\n"
                    + "6 - Sair\n\n"
                    + "Escolha uma opção:");

            if (entrada == null) {
                opcao = 6;
            } else {
                try {
                    opcao = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    opcao = 0;
                }
            }

            switch (opcao) {

                case 1:
                    new Cadastro().incluir(lista);
                    break;

                case 2:
                    new BalancoDespesas().balancoPorPeriodo(lista);
                    break;

                case 3:
                    new Exclusao().excluir(lista);
                    break;

                case 4:
                    new Baixa().realizarBaixa(lista);
                    break;

                case 5: {
                    int opcaoRelatorio;

                    do {
                        String menuRelatorios = JOptionPane.showInputDialog(
                                "===== RELATÓRIOS =====\n\n"
                                + "1 - Contas por período\n"
                                + "2 - Balanço de despesas\n"
                                + "3 - Contas vencidas\n"
                                + "4 - Voltar ao menu principal\n\n"
                                + "Escolha uma opção:");

                        if (menuRelatorios == null) {
                            opcaoRelatorio = 4;
                        } else {
                            try {
                                opcaoRelatorio = Integer.parseInt(menuRelatorios);
                            } catch (NumberFormatException e) {
                                opcaoRelatorio = 0;
                            }
                        }

                        switch (opcaoRelatorio) {

                            case 1:
                                new Relatorios().contasPorPeriodo(lista);
                                break;

                            case 2:
                                if (lista.getQuantidade() == 0) {
                                    JOptionPane.showMessageDialog(null, "Nenhuma conta cadastrada.");
                                } else {
                                    Conta[] contas = new Conta[lista.getQuantidade()];

                                    for (int i = 0; i < lista.getQuantidade(); i++) {
                                        contas[i] = lista.getConta(i);
                                    }

                                    BalancoDespesas balanco = new BalancoDespesas();

                                    double total = balanco.calcularTotal(contas, lista.getQuantidade());
                                    String beneficiario = balanco.encontrarMaiorBeneficiario(contas, lista.getQuantidade());
                                    double valorMaior = balanco.calcularValorMaiorBeneficiario(contas, lista.getQuantidade());

                                    JOptionPane.showMessageDialog(null,
                                            "BALANÇO DE DESPESAS\n\n"
                                            + "Total de despesas: R$ " + String.format("%.2f", total)
                                            + "\nBeneficiário com maior valor acumulado: " + beneficiario
                                            + "\nValor acumulado: R$ " + String.format("%.2f", valorMaior));
                                }
                                break;

                            case 3:
                                new ContasVencidas().contasVencidasPorPeriodo(lista);
                                break;

                            case 4:
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida!");
                        }

                    } while (opcaoRelatorio != 4);

                    break;
                }

                case 6:
                    JOptionPane.showMessageDialog(null, "Encerrando sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }

        } while (opcao != 6);
    }
}
