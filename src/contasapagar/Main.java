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

public class Main {

    public static void main(String[] args) {

        ListaContas lista = new ListaContas();

        int opcao;

        do {

            String entrada = JOptionPane.showInputDialog(
                    "===== SISTEMA DE CONTAS A PAGAR =====\n\n"
                    + "1 - Cadastrar conta\n"
                    + "2 - Alterar conta\n"
                    + "3 - Consultar conta\n"
                    + "4 - Excluir conta\n"
                    + "5 - Dar baixa em conta\n"
                    + "6 - Relatórios\n"
                    + "7 - Sair\n\n"
                    + "Escolha uma opção:");

            if (entrada == null) {
                opcao = 7;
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
                    new Cadastro().alterar(lista);
                    break;  

                case 3:
                    new Consulta().consultar(lista);
                    break;

                case 4:
                    new Exclusao().excluir(lista);
                    break;

                case 5:
                    new Baixa().realizarBaixa(lista);
                    break;

                case 6: {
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
                                new BalancoDespesas().balancoPorPeriodo(lista);
                                break;

                            case 3:
                                new ContasVencidas().contasVencidasPorPeriodo(lista);
                                break;

                            case 4:
                                break;

                            default:
                                JOptionPane.showMessageDialog(
                                        null, "Opção inválida!");
                        }

                    } while (opcaoRelatorio != 4);

                    break;
                }

                case 7:
                    JOptionPane.showMessageDialog(
                            null, "Encerrando sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null, "Opção inválida!");
            }

        } while (opcao != 7);
    }
}
