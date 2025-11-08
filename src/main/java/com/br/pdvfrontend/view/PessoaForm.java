package com.br.pdvfrontend.view;

import com.br.pdvfrontend.model.Pessoa;
import com.br.pdvfrontend.model.PessoaRequest;
import com.br.pdvfrontend.model.TipoPessoa;
import com.br.pdvfrontend.service.PessoaService;
import org.springframework.stereotype.Component;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Component
public class PessoaForm extends JDialog {

    private JTextField txtNomeCompleto, txtCpfCnpj, txtNumeroCtps, txtDataNascimento;
    private JComboBox<TipoPessoa> cmbTipoPessoa;

    private PessoaService pessoaService;
    private Pessoa pessoa;
    private PessoaList parentFrame;
    public PessoaForm(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
        setupUI();
    }

    private void setupUI() {
        setTitle("Formulário de Pessoa");
        setSize(450, 350);
        setLayout(new BorderLayout(10, 10));
        setModal(true);
        setLocationRelativeTo(null);

        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 5, 5));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelCampos.add(new JLabel("Nome Completo:"));
        txtNomeCompleto = new JTextField();
        panelCampos.add(txtNomeCompleto);

        panelCampos.add(new JLabel("CPF/CNPJ:"));
        txtCpfCnpj = new JTextField();
        panelCampos.add(txtCpfCnpj);

        panelCampos.add(new JLabel("Data Nascimento (dd/MM/yyyy):"));
        txtDataNascimento = new JTextField();
        panelCampos.add(txtDataNascimento);

        panelCampos.add(new JLabel("Número CTPS (Opcional):"));
        txtNumeroCtps = new JTextField();
        panelCampos.add(txtNumeroCtps);

        panelCampos.add(new JLabel("Tipo de Pessoa:"));
        cmbTipoPessoa = new JComboBox<>(TipoPessoa.values());
        panelCampos.add(cmbTipoPessoa);

        add(panelCampos, BorderLayout.CENTER);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelBotoes.add(btnSalvar);
        add(panelBotoes, BorderLayout.SOUTH);
    }

    public void carregar(Pessoa pessoa, PessoaList parentFrame) {
        this.pessoa = pessoa;
        this.parentFrame = parentFrame;

        if (pessoa != null) {
            setTitle("Editar Pessoa (ID: " + pessoa.getId() + ")");
            txtNomeCompleto.setText(pessoa.getNomeCompleto());
            txtCpfCnpj.setText(pessoa.getCpfCnpj());
            if (pessoa.getDataNascimento() != null) {
                txtDataNascimento.setText(pessoa.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            if (pessoa.getNumeroCtps() != null) {
                txtNumeroCtps.setText(pessoa.getNumeroCtps().toString());
            }
            cmbTipoPessoa.setSelectedItem(pessoa.getTipoPessoa());
        } else {
            setTitle("Nova Pessoa");
            txtNomeCompleto.setText("");
            txtCpfCnpj.setText("");
            txtDataNascimento.setText("");
            txtNumeroCtps.setText("");
            cmbTipoPessoa.setSelectedIndex(0);
        }
    }

    private void salvar() {
        String nome = txtNomeCompleto.getText();
        String cpfCnpj = txtCpfCnpj.getText();
        String strData = txtDataNascimento.getText();
        String strCtps = txtNumeroCtps.getText();
        TipoPessoa tipo = (TipoPessoa) cmbTipoPessoa.getSelectedItem();

        if (nome.isEmpty() || cpfCnpj.isEmpty() || strData.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome, CPF/CNPJ e Data de Nascimento são obrigatórios.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate dataNascimento;
        try {
            dataNascimento = LocalDate.parse(strData, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Formato de data inválido. Use dd/MM/yyyy.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Long numeroCtps = null;
        if (strCtps != null && !strCtps.trim().isEmpty()) {
            try {
                numeroCtps = Long.parseLong(strCtps);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Número de CTPS inválido. Use apenas números.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        com.br.pdvfrontend.service.PessoaRequest requestDTO = new PessoaRequest(
                nome,
                cpfCnpj,
                numeroCtps,
                dataNascimento,
                tipo
        );

        try {
            if (pessoa == null || pessoa.getId() == null) {
                pessoaService.salvar(requestDTO);
            } else {
                if (pessoa != null && pessoa.getId() != null) {
                    JOptionPane.showMessageDialog(this, "Funcionalidade 'Editar' ainda não suportada pelo backend (precisa de um endpoint PUT).", "Aviso", JOptionPane.WARNING_MESSAGE);
                    pessoaService.atualizar(pessoa.getId(), requestDTO);

                } else {
                    pessoaService.salvar(requestDTO);
                }
            }
            parentFrame.atualizarTabela();
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage(), "Erro de API", JOptionPane.ERROR_MESSAGE);
        }
    }
}