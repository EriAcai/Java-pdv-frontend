package com.br.pdvfrontend.view;

import com.br.pdvfrontend.model.Pessoa;
import com.br.pdvfrontend.service.PessoaService;
import org.springframework.stereotype.Component;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

@Component
public class PessoaList extends JFrame {
    private final PessoaService pessoaService;
    private final PessoaForm pessoaForm; // 2. Injeta o formulário
    private JTable table;
    private DefaultTableModel tableModel;
    public PessoaList(PessoaService pessoaService, PessoaForm pessoaForm) {
        this.pessoaService = pessoaService;
        this.pessoaForm = pessoaForm;
        setupUI();
        atualizarTabela();
    }

    private void setupUI() {
        setTitle("Cadastro de Pessoas (Frontend Swing)");
        setSize(1000, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnNovo = new JButton("Novo");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        btnNovo.addActionListener(e -> abrirFormulario(null));
        btnEditar.addActionListener(e -> editarPessoa());
        btnExcluir.addActionListener(e -> excluirPessoa());

        JPanel botoes = new JPanel();
        botoes.add(btnNovo);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nome Completo", "CPF/CNPJ", "Nascimento", "Tipo", "CTPS"}, 0);
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
    }

    public void atualizarTabela() {
        tableModel.setRowCount(0);

        List<Pessoa> pessoas = pessoaService.listar();
        for (Pessoa p : pessoas) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getNomeCompleto(),
                    p.getCpfCnpj(),
                    p.getDataNascimento(),
                    p.getTipoPessoa(),
                    p.getNumeroCtps()
            });
        }
    }

    private void abrirFormulario(Pessoa pessoa) {
        pessoaForm.carregar(pessoa, this);
        pessoaForm.setVisible(true);
    }

    private void editarPessoa() {
        int linha = table.getSelectedRow();
        if (linha != -1) {
            Long id = (Long) table.getValueAt(linha, 0);
            Pessoa pessoa = pessoaService.buscarPorId(id);
            if (pessoa != null) {
                abrirFormulario(pessoa);
            } else {
                JOptionPane.showMessageDialog(this, "Pessoa não existe!(ID: " + id + ")", "Error!", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione pessoa para editar.");
        }
    }

    private void excluirPessoa() {
        int linha = table.getSelectedRow();
        if (linha != -1) {
            Long id = (Long) table.getValueAt(linha, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja excluir esta pessoa (ID: " + id + ")?????", "Confirmação", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                pessoaService.deletar(id);
                atualizarTabela();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma pessoa para excluir.");
        }
    }
}