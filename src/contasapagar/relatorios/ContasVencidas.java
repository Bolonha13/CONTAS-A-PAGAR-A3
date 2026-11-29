
package contasapagar.relatorios;

import contasapagar.estrutura.ListaContas;
import contasapagar.modelo.Conta;
import javax.swing.JOptionPane;

public class ContasVencidas {

    public void contasVencidasPorPeriodo(ListaContas lista) {

        String dataInicial = JOptionPane.showInputDialog("Informe a data inicial (dd/mm/aaaa):");

        if (dataInicial == null) {
            return;
        }

        while (validarData(dataInicial) == false) {
            JOptionPane.showMessageDialog(null, "Data invalida.");
            dataInicial = JOptionPane.showInputDialog("Informe novamente a data inicial:");

            if (dataInicial == null) {
                return;
            }
        }

        String dataFinal = JOptionPane.showInputDialog("Informe a data final (dd/mm/aaaa):");

        if (dataFinal == null) {
            return;
        }

        while (validarData(dataFinal) == false) {
            JOptionPane.showMessageDialog(null, "Data invalida.");
            dataFinal = JOptionPane.showInputDialog("Informe novamente a data final:");

            if (dataFinal == null) {
                return;
            }
        }

        int inicio = converterData(dataInicial);
        int fim = converterData(dataFinal);

        String dataAtual = JOptionPane.showInputDialog("Informe a data atual (dd/mm/aaaa):");

        if (dataAtual == null) {
            return;
        }

        while (validarData(dataAtual) == false) {
            JOptionPane.showMessageDialog(null, "Data invalida.");
            dataAtual = JOptionPane.showInputDialog("Informe novamente a data atual:");

            if (dataAtual == null) {
                return;
            }
        }

        int hoje = converterData(dataAtual);

        Conta[] contasVencidas = new Conta[lista.getQuantidade()];
        int quantidadeVencidas = 0;

        for (int i = 0; i < lista.getQuantidade(); i++) {

            Conta conta = lista.getConta(i);
            int vencimento = converterData(conta.getDataVencimento());

            if (vencimento >= inicio && vencimento <= fim
                    && vencimento < hoje && conta.getSaldo() > 0) {

                contasVencidas[quantidadeVencidas] = conta;
                quantidadeVencidas++;
            }
        }

        for (int i = 0; i < quantidadeVencidas - 1; i++) {

            for (int j = i + 1; j < quantidadeVencidas; j++) {

                int data1 = converterData(contasVencidas[i].getDataVencimento());
                int data2 = converterData(contasVencidas[j].getDataVencimento());

                if (data1 > data2) {

                    Conta auxiliar = contasVencidas[i];
                    contasVencidas[i] = contasVencidas[j];
                    contasVencidas[j] = auxiliar;
                }
            }
        }

       if (quantidadeVencidas == 0) {

    JOptionPane.showMessageDialog(null,
            "Nenhuma conta vencida encontrada nesse periodo.");

} else {

    JOptionPane.showMessageDialog(null, "RELATORIO DE CONTAS VENCIDAS");

    for (int i = 0; i < quantidadeVencidas; i++) {

        Conta conta = contasVencidas[i];

        String relatorio = "Vencimento: " + conta.getDataVencimento()
                + " | Valor: R$ " + conta.getSaldo()
                + " | Documento: " + conta.getDocumento()
                + " | Descricao: " + conta.getDescricao()
                + " | Beneficiario: " + conta.getBeneficiario();

        JOptionPane.showMessageDialog(null, relatorio);
    }
}

        if (quantidadeVencidas == 0) {

            System.out.println("Nenhuma conta vencida encontrada nesse periodo.");

        } else {

            System.out.printf("%-12s %-12s %-12s %-20s %-20s%n",
                    "Vencimento", "Valor", "Documento", "Descricao", "Beneficiario");

            for (int i = 0; i < quantidadeVencidas; i++) {

                Conta conta = contasVencidas[i];

                System.out.printf("%-12s %-12.2f %-12d %-20s %-20s%n",
                        conta.getDataVencimento(),
                        conta.getSaldo(),
                        conta.getDocumento(),
                        conta.getDescricao(),
                        conta.getBeneficiario());
            }
        }

        System.out.println("--------------------------------------------------------------------------");
    }

    private int converterData(String data) {

        String[] partes = data.split("/");

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);

        return ano * 10000 + mes * 100 + dia;
    }

    private boolean validarData(String data) {

        if (data.length() != 10) {
            return false;
        }

        if (data.charAt(2) != '/' || data.charAt(5) != '/') {
            return false;
        }

        for (int i = 0; i < data.length(); i++) {

            if (i != 2 && i != 5) {

                if (data.charAt(i) < '0' || data.charAt(i) > '9') {
                    return false;
                }
            }
        }

        String[] partes = data.split("/");

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);

        if (dia < 1 || dia > 31) {
            return false;
        }

        if (mes < 1 || mes > 12) {
            return false;
        }

        if (ano < 1) {
            return false;
        }

        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {

            if (dia > 30) {
                return false;
            }
        }

        if (mes == 2) {

            if (ano % 400 == 0 || (ano % 4 == 0 && ano % 100 != 0)) {

                if (dia > 29) {
                    return false;
                }

            } else {

                if (dia > 28) {
                    return false;
                }
            }
        }

        return true;
    }
}
