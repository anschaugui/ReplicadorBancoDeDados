package view;

import database.model.TB_REPLICACAO_DIRECAO;

import javax.swing.*;

public class TelaReplicacaoDirecaoView extends JFrame  {
    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_DIRECAO> cbProcesso;

    private JTextField txfOrigem;
    private JTextField txfDestino;
    private JTextField txfUsuarioOrigem;
    private JTextField txfUsuarioDestino;
    private JTextField txfSenhaOrigem;
    private JTextField txfSenhaDestino;
    private JCheckBox chkHabilitado;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    public TelaReplicacaoDirecaoView() {
        setTitle("Cadastro de tabelas");
        setSize(720, 460);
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

        JLabel lblOrigem = new JLabel("Origem: ");
        lblOrigem.setBounds(10, 140, 140, 25);
        getContentPane().add(lblOrigem);
        
        txfOrigem = new JTextField();
        txfOrigem.setBounds(160, 140, 520, 25);
        getContentPane().add(txfOrigem);

        JLabel lblDestino = new JLabel("Destino: ");
        lblDestino.setBounds(10, 175, 140, 25);
        getContentPane().add(lblDestino);

        txfDestino = new JTextField();
        txfDestino.setBounds(160, 175, 520, 25);
        getContentPane().add(txfDestino);

        JLabel lblUsuarioOrigem = new JLabel("Usuário Origem: ");
        lblUsuarioOrigem.setBounds(10, 210, 140, 25);
        getContentPane().add(lblUsuarioOrigem);

        txfUsuarioOrigem = new JTextField();
        txfUsuarioOrigem.setBounds(160, 210, 520, 25);
        getContentPane().add(txfUsuarioOrigem);

        JLabel lblUsuarioDestino = new JLabel("Usuário Destino: ");
        lblUsuarioDestino.setBounds(10, 245, 140, 25);
        getContentPane().add(lblUsuarioDestino);

        txfUsuarioDestino = new JTextField();
        txfUsuarioDestino.setBounds(160, 245, 520, 25);
        getContentPane().add(txfUsuarioDestino);

        JLabel lblSenhaOrigem = new JLabel("Senha Origem: ");
        lblSenhaOrigem.setBounds(10, 280, 140, 25);
        getContentPane().add(lblSenhaOrigem);

        txfSenhaOrigem = new JTextField();
        txfSenhaOrigem.setBounds(160, 280, 520, 25);
        getContentPane().add(txfSenhaOrigem);

        JLabel lblSenhaDestino = new JLabel("Senha Destino: ");
        lblSenhaDestino.setBounds(10, 315, 140, 25);
        getContentPane().add(lblSenhaDestino);

        txfSenhaDestino = new JTextField();
        txfSenhaDestino.setBounds(160, 315, 520, 25);
        getContentPane().add(txfSenhaDestino);

        chkHabilitado = new JCheckBox("Habilitado");
        chkHabilitado.setBounds(160, 350, 100, 25);
        getContentPane().add(chkHabilitado);

    }

    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaReplicacaoDirecaoView tela = new TelaReplicacaoDirecaoView();
            tela.setVisible(true);
        });
    }

}
