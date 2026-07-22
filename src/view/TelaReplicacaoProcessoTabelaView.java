package view;

import database.model.TB_REPLICACAO_DIRECAO;

import javax.swing.*;

public class TelaReplicacaoProcessoTabelaView extends JFrame {

    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_DIRECAO> cbProcesso;
    private JTextField txfTabelaOrigem;
    private JTextField txfTabelaDestino;
    private JTextField txfOrdem;
    private JCheckBox chkHabilitado;
    private JTextArea txtWhere;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    public TelaReplicacaoProcessoTabelaView() {
        setTitle("Cadastro de tabelas");
        setSize(720, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        btnBuscar = new JButton("Buscar");
        btnAdicionar = new JButton("Adicionar");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");

        add(btnBuscar);
        add(btnAdicionar);
        add(btnSalvar);
        add(btnExcluir);

        btnBuscar.setBounds(20, 20, 130, 30);
        // 130 + 10 + (folga de 10) = 150
        btnAdicionar.setBounds(170, 20, 130, 30);
        btnSalvar.setBounds(310, 20, 130, 30);
        btnExcluir.setBounds(450, 20, 130, 30);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(10, 70, 100, 30);
        getContentPane().add(lblId);

        txfId = new JTextField();
        txfId.setBounds(160, 70, 100, 30);
        getContentPane().add(txfId);

        JLabel lblProcesso = new JLabel("Processo: ");
        lblProcesso.setBounds(10, 105, 140, 25);
        getContentPane().add(lblProcesso);

        cbProcesso = new JComboBox<>();
        cbProcesso.setBounds(160,105,520,25);
        getContentPane().add(cbProcesso);

        JLabel lblTabelaOrigem = new JLabel("Tabela Origem: ");
        lblTabelaOrigem.setBounds(10, 140, 140, 25);
        getContentPane().add(lblTabelaOrigem);

        txfTabelaOrigem = new JTextField();
        txfTabelaOrigem.setBounds(160, 140, 520, 25);
        getContentPane().add(txfTabelaOrigem);

        JLabel lblTabelaDestino = new JLabel("Tabela Destino: ");
        lblTabelaDestino.setBounds(10, 175, 140, 25);
        getContentPane().add(lblTabelaDestino);

        txfTabelaDestino = new JTextField();
        txfTabelaDestino.setBounds(160, 175, 520, 25);
        getContentPane().add(txfTabelaDestino);

        JLabel lblOrdem = new JLabel("Ordem: ");
        lblOrdem.setBounds(10, 210, 140, 25);
        getContentPane().add(lblOrdem);

        txfOrdem = new JTextField();
        txfOrdem.setBounds(160, 210, 100, 25);
        getContentPane().add(txfOrdem);

        chkHabilitado = new JCheckBox("Habilitado");
        chkHabilitado.setBounds(160, 245, 100, 25);
        getContentPane().add(chkHabilitado);

        JLabel lblWhere = new JLabel("Where: ");
        lblWhere.setBounds(10, 280, 140, 25);
        getContentPane().add(lblWhere);

        txtWhere = new JTextArea();
        txtWhere.setBounds(160, 280, 520, 80);
        getContentPane().add(txtWhere);


    }

    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaReplicacaoProcessoTabelaView().setVisible(true);
        });
    }
}
