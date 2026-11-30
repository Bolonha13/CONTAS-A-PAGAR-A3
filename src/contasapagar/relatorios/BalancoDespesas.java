package contasapagar.relatorios;

import contasapagar.estrutura.ListaContas;
import contasapagar.modelo.Conta;
import javax.swing.JOptionPane;

public class BalancoDespesas {

    private String[] meses = {
        "JANEIRO", "FEVEREIRO", "MARÇO", "ABRIL",
        "MAIO", "JUNHO", "JULHO", "AGOSTO",
        "SETEMBRO", "OUTUBRO", "NOVEMBRO", "DEZEMBRO"
    };

    public void balancoPorPeriodo(ListaContas lista) {

        String periodoInicial = JOptionPane.showInputDialog(
                "Informe o mês inicial (mm/aaaa):");

        if (periodoInicial == null) {
            return;
        }

        String periodoFinal = JOptionPane.showInputDialog(
                "Informe o mês final (mm/aaaa):");

        if (periodoFinal == null) {
            return;
        }

        String[] partesInicial = periodoInicial.split("/");
        String[] partesFinal = periodoFinal.split("/");

        if (partesInicial.length != 2 || partesFinal.length != 2) {
            JOptionPane.showMessageDialog(null,
                    "Informe o período no formato mm/aaaa.");
            return;
        }

         int mesInicial;
        int anoInicial;
        int mesFinal;
        int anoFinal;

        try {
            mesInicial = Integer.parseInt(partesInicial[0].trim());
            anoInicial = Integer.parseInt(partesInicial[1].trim());
            mesFinal = Integer.parseInt(partesFinal[0].trim());
            anoFinal = Integer.parseInt(partesFinal[1].trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Período inválido. Use apenas números no formato mm/aaaa.");
            return;
        }

        if (mesInicial < 1 || mesInicial > 12
                || mesFinal < 1 || mesFinal > 12
                || anoInicial < 1900 || anoFinal < 1900) {

            JOptionPane.showMessageDialog(null,
                    "Período inválido.");
            return;
        }

        if (anoInicial * 100 + mesInicial
                > anoFinal * 100 + mesFinal) {

            JOptionPane.showMessageDialog(null,
                    "O mês inicial não pode ser maior que o final.");
            return;
        }

        String resultado = "BALANÇO DE DESPESAS\n\n";

        int mes = mesInicial;
        int ano = anoInicial;

        while (ano < anoFinal || (ano == anoFinal && mes <= mesFinal)) {

            double total = calcularTotal(lista, mes, ano);
            String beneficiario = encontrarMaiorBeneficiario(lista, mes, ano);

            resultado = resultado + meses[mes - 1] + "/" + ano
                    + " | Total: R$ " + String.format("%.2f", total)
                    + " | Maior beneficiário: " + beneficiario + "\n";

            mes++;

            if (mes > 12) {
                mes = 1;
                ano++;
            }
        }

        JOptionPane.showMessageDialog(null, resultado);
    }

    public double calcularTotal(ListaContas lista, int mes, int ano) {

        double total = 0;

        for (int i = 0; i < lista.getQuantidade(); i++) {

            Conta conta = lista.getConta(i);
            String[] data = conta.getDataVencimento().split("/");

            int mesVencimento = Integer.parseInt(data[1]);
            int anoVencimento = Integer.parseInt(data[2]);

            if (mesVencimento == mes && anoVencimento == ano) {
                total = total + conta.getValor();
            }
        }

        return total;
    }

    public String encontrarMaiorBeneficiario(
            ListaContas lista, int mes, int ano) {

        String maiorBeneficiario = "-";
        double maiorValor = 0;

        for (int i = 0; i < lista.getQuantidade(); i++) {

            Conta conta = lista.getConta(i);
            String[] data = conta.getDataVencimento().split("/");

            int mesVencimento = Integer.parseInt(data[1]);
            int anoVencimento = Integer.parseInt(data[2]);

            if (mesVencimento == mes && anoVencimento == ano) {

                double soma = 0;

                for (int j = 0; j < lista.getQuantidade(); j++) {

                    Conta outraConta = lista.getConta(j);
                    String[] outraData = outraConta.getDataVencimento().split("/");

                    int outroMes = Integer.parseInt(outraData[1]);
                    int outroAno = Integer.parseInt(outraData[2]);

                    if (outroMes == mes && outroAno == ano
                            && conta.getBeneficiario().equalsIgnoreCase(
                                    outraConta.getBeneficiario())) {

                        soma = soma + outraConta.getValor();
                    }
                }

                if (soma > maiorValor) {
                    maiorValor = soma;
                    maiorBeneficiario = conta.getBeneficiario();
                }
            }
        }

        return maiorBeneficiario;
    }
}


   
