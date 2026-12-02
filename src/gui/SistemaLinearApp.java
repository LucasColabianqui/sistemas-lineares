package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import calculos.GaussJacob;
import calculos.GaussSeidel;
import calculos.Cramer; // Importa o método de Cramer

public class SistemaLinearApp extends JFrame {

    private JTextField[][] matrizFields;
    private JTextField[] vetorBFields;
    private JTextField[] chuteInicialFields;
    private JTextField maxIteracoesField;
    private JTextField toleranciaField;
    private JButton calcularButton;
    private JTextArea resultadoArea;
    private int n;
    private JComboBox<String> metodoComboBox;

    public SistemaLinearApp() {
        setTitle("Sistema de Equações Lineares - Métodos Iterativos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal com layout BorderLayout
        setLayout(new BorderLayout(10, 10));

        // Painel para configurar o número de variáveis
        JPanel painelConfig = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelConfig.add(new JLabel("Número de Variáveis:"));

        JTextField variaveisField = new JTextField("2", 5);
        painelConfig.add(variaveisField);

        JButton gerarCamposButton = new JButton("Gerar Campos");
        painelConfig.add(gerarCamposButton);

        // Adicionar painel de configuração ao JFrame
        add(painelConfig, BorderLayout.NORTH);

        // Painel para a matriz, vetor B e chute inicial
        JPanel painelMatriz = new JPanel();
        painelMatriz.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JScrollPane scrollPane = new JScrollPane(painelMatriz);
        add(scrollPane, BorderLayout.CENTER);

        // Campo de texto para exibir o resultado
        resultadoArea = new JTextArea(8, 40);
        resultadoArea.setEditable(false);
        resultadoArea.setBorder(BorderFactory.createTitledBorder("Resultado"));
        add(new JScrollPane(resultadoArea), BorderLayout.SOUTH);

        // Ação do botão para gerar os campos
        gerarCamposButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    n = Integer.parseInt(variaveisField.getText());
                    painelMatriz.removeAll(); // Limpa o painel anterior

                    matrizFields = new JTextField[n][n];
                    vetorBFields = new JTextField[n];
                    chuteInicialFields = new JTextField[n];  // Campos para o chute inicial

                    // Adiciona rótulo de cabeçalho para a matriz
                    gbc.gridx = 0;
                    gbc.gridy = 0;
                    painelMatriz.add(new JLabel("Matriz A:"), gbc);

                    gbc.gridx = n;
                    painelMatriz.add(new JLabel("Vetor B:"), gbc);

                    // Adiciona campos para a matriz A e o vetor B
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n; j++) {
                            matrizFields[i][j] = new JTextField(3);
                            gbc.gridx = j;
                            gbc.gridy = i + 1;
                            painelMatriz.add(matrizFields[i][j], gbc);
                        }
                        vetorBFields[i] = new JTextField(3);
                        gbc.gridx = n;
                        painelMatriz.add(vetorBFields[i], gbc);
                    }

                    // Campos para o chute inicial
                    gbc.gridx = 0;
                    gbc.gridy = n + 2;
                    painelMatriz.add(new JLabel("Chute Inicial (x0):"), gbc);

                    for (int i = 0; i < n; i++) {
                        chuteInicialFields[i] = new JTextField("0", 3); // Chute inicial padrão = 0
                        gbc.gridx = i;
                        gbc.gridy = n + 3;
                        painelMatriz.add(chuteInicialFields[i], gbc);
                    }

                    // Campos para Máx Iterações e Tolerância
                    gbc.gridy = n + 4;
                    gbc.gridx = 0;
                    painelMatriz.add(new JLabel("Máx Iterações:"), gbc);
                    maxIteracoesField = new JTextField("100", 5);
                    gbc.gridx = 1;
                    painelMatriz.add(maxIteracoesField, gbc);

                    gbc.gridx = 2;
                    painelMatriz.add(new JLabel("Tolerância:"), gbc);
                    toleranciaField = new JTextField("0.001", 5);
                    gbc.gridx = 3;
                    painelMatriz.add(toleranciaField, gbc);

                    // ComboBox para selecionar o método, agora incluindo "Cramer"
                    gbc.gridy = n + 5;
                    gbc.gridx = 0;
                    painelMatriz.add(new JLabel("Método:"), gbc);
                    metodoComboBox = new JComboBox<>(new String[]{"Gauss-Jacobi", "Gauss-Seidel", "Cramer"});
                    gbc.gridx = 1;
                    painelMatriz.add(metodoComboBox, gbc);

                    // Botão para calcular
                    calcularButton = new JButton("Calcular");
                    gbc.gridx = 2;
                    painelMatriz.add(calcularButton, gbc);

                    // Adiciona ação ao botão de calcular
                    calcularButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            calcularIterativo();
                        }
                    });

                    painelMatriz.revalidate();
                    painelMatriz.repaint();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(SistemaLinearApp.this, "Por favor, insira um número válido.");
                }
            }
        });
    }

    private void calcularIterativo() {
        try {
            double[][] matriz = new double[n][n];
            double[] vetorB = new double[n];
            double[] chuteInicial = new double[n]; // Chute inicial
            int maxIteracoes = Integer.parseInt(maxIteracoesField.getText());
            double tolerancia = Double.parseDouble(toleranciaField.getText());

            // Preenche a matriz e o vetor B
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matriz[i][j] = Double.parseDouble(matrizFields[i][j].getText());
                }
                vetorB[i] = Double.parseDouble(vetorBFields[i].getText());
                chuteInicial[i] = Double.parseDouble(chuteInicialFields[i].getText());
            }

            String metodoSelecionado = (String) metodoComboBox.getSelectedItem();
            double[] solucao = null;

            // Solução pelo método selecionado
            if (metodoSelecionado.equals("Gauss-Jacobi")) {
                solucao = GaussJacob.solucao(matriz, vetorB, chuteInicial, maxIteracoes, tolerancia);
            } else if (metodoSelecionado.equals("Gauss-Seidel")) {
                solucao = GaussSeidel.solucao(matriz, vetorB, chuteInicial, maxIteracoes, tolerancia);
            } else if (metodoSelecionado.equals("Cramer")) {
                solucao = Cramer.solucao(matriz, vetorB); // Adiciona o Método de Cramer
            }

            // Exibe o resultado
            StringBuilder resultado = new StringBuilder("Solução:\n");
            for (int i = 0; i < solucao.length; i++) {
                resultado.append("x").append(i + 1).append(" = ").append(solucao[i]).append("\n");
            }

            resultadoArea.setText(resultado.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, insira valores numéricos válidos.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaLinearApp().setVisible(true);
        });
    }
}
