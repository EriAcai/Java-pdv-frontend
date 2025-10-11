package com.br.pdvfrontend.view;

import com.br.pdvfrontend.model.Pessoa;
import com.br.pdvfrontend.service.PessoaService;
import javax.swing.*;
import java.awt.*;

public class PessoaForm extends JDialog {

    private JTextField txtNome, txtCpf, txtEmail, txtTelefone, txtEndereco;
    private PessoaService pessoaService = new PessoaService();
    private Pessoa pessoa;
    private PessoaList parent;

    public PessoaForm(Pessoa pessoa, PessoaList parent) {
        this.pessoa = pessoa;
        this.parent = parent;

        setTitle(pessoa == null ? "Nova Pessoa" : "Editar Pessoa");
        setSize(450, 300);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 5, 5));

        panelCampos.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelCampos.add(txtNome);

        panelCampos.add(new JLabel("CPF:"));
        txtCpf = new JTextField();
        panelCampos.add(txtCpf);

        panelCampos.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelCampos.add(txtEmail);

        panelCampos.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        panelCampos.add(txtTelefone);

        panelCampos.add(new JLabel("Endereço:"));
        txtEndereco = new JTextField();
        panelCampos.add(txtEndereco);

        add(panelCampos, BorderLayout.CENTER);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());
        JPanel panelBotoes = new JPanel();
        panelBotoes.add(btnSalvar);
        add(panelBotoes, BorderLayout.SOUTH);
        if (pessoa != null) {
            txtNome.setText(pessoa.getNome());
            txtCpf.setText(pessoa.getCpf());
            txtEmail.setText(pessoa.getEmail());
            txtTelefone.setText(pessoa.getTelefone()); // NOVO
            txtEndereco.setText(pessoa.getEndereco()); // NOVO
        }

        setModal(true);
        setVisible(true);
    }

    private void salvar() {
        if (pessoa == null) pessoa = new Pessoa();

        pessoa.setNome(txtNome.getText());
        pessoa.setCpf(txtCpf.getText());
        pessoa.setEmail(txtEmail.getText());
        pessoa.setTelefone(txtTelefone.getText());
        pessoa.setEndereco(txtEndereco.getText());

        if (pessoa.getId() == null)
            pessoaService.salvar(pessoa);
        else
            pessoaService.atualizar(pessoa);

        parent.atualizarTabela();
        dispose();
    }
}