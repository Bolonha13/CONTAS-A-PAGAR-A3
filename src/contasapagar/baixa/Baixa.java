package contasapagar.baixa;

import contasapagar.estrutura.ListaContas;
import contasapagar.modelo.Conta;
import javax.swing.JOptionPane;

public class Baixa {

    public void realizarBaixa(ListaContas lista) {
        String novaBaixa;

        do {
            String texto = JOptionPane.showInputDialog("Informe o documento:");

            if (texto == null) {
                return;
            }
            boolean valido;

            do {
                valido = true;
                if (texto.length() == 0 || texto.length() > 9) {
                    valido = false;
                }

                for (int i = 0; i < texto.length(); i++) {
                    if (texto.charAt(i) < '0' || texto.charAt(i) > '9') {
                        valido = false;
                    }
                }
                if (valido == false) {
                    JOptionPane.showMessageDialog(null, "Documento invalido.");
                    texto = JOptionPane.showInputDialog("Informe novamente o documento:");

                    if (texto == null) {
                        return;
                    }
                }

            } while (valido == false);
            int documento = Integer.parseInt(texto);

            Conta conta = lista.consultar(documento);

            if (conta == null) {
                JOptionPane.showMessageDialog(null, "Conta nao encontrada.");

            } else if (conta.getSaldo() <= 0) {
                JOptionPane.showMessageDialog(null, "Conta ja quitada.");

            } else {
                int doc = conta.getDocumento();
                String descricao = conta.getDescricao();
                String beneficiario = conta.getBeneficiario();
                double valor = conta.getSaldo();

                JOptionPane.showMessageDialog(null, "Documento: " + doc);
                JOptionPane.showMessageDialog(null, "Descricao: " + descricao);
                JOptionPane.showMessageDialog(null, "Beneficiario: " + beneficiario);
                JOptionPane.showMessageDialog(null, "Valor atual: R$ " + valor);
                String pagamento = JOptionPane.showInputDialog("Informe o valor do pagamento:");

                if (pagamento == null) {
                    return;
                }
                while (validarPagamento(pagamento) == false) {

                    JOptionPane.showMessageDialog(null, "Valor de pagamento invalido.");

                    pagamento = JOptionPane.showInputDialog("Informe novamente o valor:");

                    if (pagamento == null) {
                        return;
                    }
                }
                double valorPago = Double.parseDouble(pagamento);
                while (valorPago <= 0 || valorPago > valor) {

                    JOptionPane.showMessageDialog(null, "Valor de pagamento invalido.");

                    pagamento = JOptionPane.showInputDialog("Informe novamente o valor:");

                    if (pagamento == null) {
                        return;
                    }
                    while (validarPagamento(pagamento) == false) {

                        JOptionPane.showMessageDialog(null, "Valor de pagamento invalido.");

                        pagamento = JOptionPane.showInputDialog("Informe novamente o valor:");

                        if (pagamento == null) {
                            return;
                        }
                    }
                    valorPago = Double.parseDouble(pagamento);
                }
                double valorFinal = valor - valorPago;

                JOptionPane.showMessageDialog(null, "Valor final: R$ " + valorFinal);
                String confirma = JOptionPane.showInputDialog("Confirma baixa? (S/N)");
                while (confirma != null && !"S".equalsIgnoreCase(confirma) && !"N".equalsIgnoreCase(confirma)) {
                    JOptionPane.showMessageDialog(null, "Resposta invalida.");
                    confirma = JOptionPane.showInputDialog("Digite S ou N:");
                }
                if ("S".equalsIgnoreCase(confirma)) {
                    conta.setSaldo(valorFinal);
                    JOptionPane.showMessageDialog(null, "Baixa realizada com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Baixa cancelada.");

                }

            }
            novaBaixa = JOptionPane.showInputDialog("Deseja realizar outra baixa? (S/N)");

            while (novaBaixa != null && !"S".equalsIgnoreCase(novaBaixa) && !"N".equalsIgnoreCase(novaBaixa)) {
                JOptionPane.showMessageDialog(null, "Resposta invalida.");
                novaBaixa = JOptionPane.showInputDialog("Digite S ou N:");
            }

        } while ("S".equalsIgnoreCase(novaBaixa));
    }

    private boolean validarPagamento(String pagamento) {

        if (pagamento.length() == 0) {
            return false;
        }

        int pontos = 0;
        int numeros = 0;

        for (int i = 0; i < pagamento.length(); i++) {

            if (pagamento.charAt(i) == '.') {
                pontos++;
            } else if (pagamento.charAt(i) >= '0'
                    && pagamento.charAt(i) <= '9') {
                numeros++;
            } else {
                return false;
            }
        }

        if (pontos > 1 || numeros == 0) {
            return false;
        }

        return true;
    }
    }