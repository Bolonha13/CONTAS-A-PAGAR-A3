package contasapagar.cadastro;

import contasapagar.estrutura.ListaContas;
import contasapagar.modelo.Conta;
import javax.swing.JOptionPane;

// Cadastro de contas: inclusão e alteração (telas 1.1.1 e 1.1.2 do enunciado)
public class Cadastro {

    // Lê um documento novo (número maior que zero e ainda não cadastrado); devolve 0 se cancelar
    private int lerDocumento(ListaContas lista) {
        int documento = 0;
        boolean valido;
        do {
            valido = true;

            String texto = JOptionPane.showInputDialog("Informe o documento: ");
            if (texto == null) {
                return 0;
            }
            try {
                documento = Integer.parseInt(texto);
                if (documento <= 0) {
                    JOptionPane.showMessageDialog(null, "Erro: o documento deve ser maior que zero.");
                    valido = false;
                } else if (lista.consultar(documento) != null) {
                    JOptionPane.showMessageDialog(null, "Erro: documento já cadastrado.");
                    valido = false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro: digite apenas números.");
                valido = false;
            }
        } while (!valido);
        return documento;
    }

    // Lê um texto que não pode ficar vazio (descrição ou beneficiário); devolve null se cancelar
    private String lerTexto(String pergunta) {
        String texto;
        boolean valido;
        do {
            valido = true;
            texto = JOptionPane.showInputDialog(pergunta);
            if (texto == null) {
                return null;
            }
            if (texto.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Erro: este campo não pode ficar vazio.");
                valido = false;
            }
        } while (!valido);
        return texto.trim();
    }

    // Lê o valor da conta (aceita vírgula ou ponto); devolve 0 se cancelar
    private double lerValor() {
        double valor = 0;
        boolean valido;
        do {
            valido = true;
            String texto = JOptionPane.showInputDialog("Informe o valor: ");
            if (texto == null) {
                return 0;
            }
            try {
                valor = Double.parseDouble(texto.replace(",", "."));
                if (valor <= 0) {
                    JOptionPane.showMessageDialog(null, "Erro: o valor deve ser maior que zero.");
                    valido = false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro: digite um valor numérico. Ex: 150,50");
                valido = false;
            }
        } while (!valido);
        return valor;
    }

    // Lê a data de vencimento (dd/mm/aaaa) e confere se ela existe; devolve null se cancelar
    private String lerData() {
        String data;
        boolean valido;
        do {
            valido = true;
            data = JOptionPane.showInputDialog("Informe a data de vencimento (dd/mm/aaaa): ");
            if (data == null) {
                return null;
            }
            String[] partes = data.split("/");
            if (partes.length != 3) {
                JOptionPane.showMessageDialog(null, "Erro: use o formato dd/mm/aaaa.");
                valido = false;
            } else {
                try {
                    int dia = Integer.parseInt(partes[0]);
                    int mes = Integer.parseInt(partes[1]);
                    int ano = Integer.parseInt(partes[2]);

                    if (mes < 1 || mes > 12 || ano < 2000 || ano > 2100) {
                        JOptionPane.showMessageDialog(null, "Erro: mês ou ano inválido.");
                        valido = false;
                    } else {
                        // Descobre quantos dias tem o mês
                        int diasDoMes;
                        if (mes == 2) {
                            if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0) {
                                diasDoMes = 29; // ano bissexto
                            } else {
                                diasDoMes = 28; // ano não bissexto
                            }
                        } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
                            diasDoMes = 30;
                        } else {
                            diasDoMes = 31;
                        }

                        if (dia < 1 || dia > diasDoMes) {
                            JOptionPane.showMessageDialog(null, "Erro: dia inválido para este mês.");
                            valido = false;
                        }
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Erro: a data deve ter apenas números e barras.");
                    valido = false;
                }
            }
        } while (!valido);
        return data;
    }

    // Pede um documento e devolve a conta encontrada; devolve null se cancelar
    private Conta buscarConta(ListaContas lista) {
        Conta conta = null;
        boolean valido;
        do {
            valido = true;
            String texto = JOptionPane.showInputDialog("Informe o documento da conta:");
            if (texto == null) {
                return null;
            }
            try {
                int documento = Integer.parseInt(texto);
                conta = lista.consultar(documento);
                if (conta == null) {
                    JOptionPane.showMessageDialog(null, "Erro: documento não cadastrado.");
                    valido = false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Erro: digite apenas números.");
                valido = false;
            }
        } while (!valido);
        return conta;
    }

    // Cadastra novas contas, com confirmação, até o usuário não querer mais
    public void incluir(ListaContas lista) {
        int novaInclusao;
        do {
            // Lê os dados; se a pessoa cancelar em qualquer um, volta ao menu
            int documento = lerDocumento(lista);
            if (documento == 0) {
                return;
            }
            String descricao = lerTexto("Informe a descrição:");
            if (descricao == null) {
                return;
            }
            String beneficiario = lerTexto("Informe o beneficiário:");
            if (beneficiario == null) {
                return;
            }
            double valor = lerValor();
            if (valor == 0) {
                return;
            }
            String vencimento = lerData();
            if (vencimento == null) {
                return;
            }

            // Mostra o resumo e pede confirmação
            String resumo = "DOCUMENTO: " + documento
                    + "\nDESCRIÇÃO: " + descricao
                    + "\nBENEFICIÁRIO: " + beneficiario
                    + "\nVALOR: R$ " + String.format("%.2f", valor)
                    + "\nVENCIMENTO: " + vencimento;

            int resposta = JOptionPane.showConfirmDialog(null, resumo + "\n\nConfirma inclusão?",
                    "Inclusão de conta", JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                lista.adicionar(new Conta(documento, descricao, beneficiario, valor, vencimento));
                JOptionPane.showMessageDialog(null, "Conta incluída com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Inclusão cancelada.");
            }
            novaInclusao = JOptionPane.showConfirmDialog(null, "Nova inclusão?",
                    "Inclusão de conta", JOptionPane.YES_NO_OPTION);
        } while (novaInclusao == JOptionPane.YES_OPTION);
    }

    // Altera os dados de uma conta (menos o documento), com confirmação, até o usuário não querer mais
    public void alterar(ListaContas lista) {
        int novaAlteracao;
        do {
            // Busca a conta; se cancelar, volta ao menu
            Conta conta = buscarConta(lista);
            if (conta == null) {
                return;
            }

            // Mostra os dados atuais

            String atuais = "DADOS ATUAIS"
                    + "\n\nDOCUMENTO: " + conta.getDocumento()
                    + "\nDESCRIÇÃO: " + conta.getDescricao()
                    + "\nBENEFICIÁRIO: " + conta.getBeneficiario()
                    + "\nVALOR: R$ " + String.format("%.2f", conta.getValor())
                    + "\nVENCIMENTO: " + conta.getDataVencimento();
            JOptionPane.showMessageDialog(null, atuais);

            // Lê os novos dados (o documento não pode ser alterado)
            String descricao = lerTexto("Informe a nova descrição:");
            if (descricao == null) {
                return;
            }
            String beneficiario = lerTexto("Informe o novo beneficiário:");
            if (beneficiario == null) {
                return;
            }
            double valor = lerValor();
            if (valor == 0) {
                return;
            }
            String vencimento = lerData();
            if (vencimento == null) {
                return;
            }
            // Calcula quanto já foi pago, para ajustar o saldo
            double jaPago = conta.getValor() - conta.getSaldo();
            if (valor < jaPago) {
                JOptionPane.showMessageDialog(null, "Erro: o novo valor não pode ser menor que o já pago (R$ "
                        + String.format("%.2f", jaPago) + ").");
            } else {
                // Mostra o resumo e pede confirmação
                String resumo = "DOCUMENTO: " + conta.getDocumento()
                        + "\nDESCRIÇÃO: " + descricao
                        + "\nBENEFICIÁRIO: " + beneficiario
                        + "\nVALOR: R$ " + String.format("%.2f", valor)
                        + "\nVENCIMENTO: " + vencimento;
                int resposta = JOptionPane.showConfirmDialog(null, resumo + "\n\nConfirma alteração?",
                        "Alteração de conta", JOptionPane.YES_NO_OPTION);

                if (resposta == JOptionPane.YES_OPTION) {
                    conta.setDescricao(descricao);
                    conta.setBeneficiario(beneficiario);
                    conta.setValor(valor);
                    conta.setSaldo(valor - jaPago);
                    conta.setDataVencimento(vencimento);
                    JOptionPane.showMessageDialog(null, "Conta alterada com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Alteração cancelada.");
                }
            }
            novaAlteracao = JOptionPane.showConfirmDialog(null, "Nova alteração?",
                    "Alteração de conta", JOptionPane.YES_NO_OPTION);
        } while (novaAlteracao == JOptionPane.YES_OPTION);
    }
}
