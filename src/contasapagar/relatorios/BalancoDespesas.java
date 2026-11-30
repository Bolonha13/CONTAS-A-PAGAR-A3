package contasapagar.relatorios;

import contasapagar.estrutura.ListaContas;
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
    }
   
}
