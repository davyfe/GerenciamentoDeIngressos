package Interface;

import Classes.Sessao;
import Classes.Sala;
import DAO.SessaoDAO;
import DAO.SalaDAO;
import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class ConsultarSessao extends javax.swing.JFrame {

    private Sessao sessaoAtual;
    private boolean isEditando = false;

    public ConsultarSessao() {
        initComponents();
        setLocationRelativeTo(null);
        carregarIconeBusca();
        
        preencherListaSalas(); 
        
        desabilitarCampos();
        editar.setEnabled(false);
        excluir.setEnabled(false);
        alterar.setEnabled(false);
        
        adicionarOuvintes();
    }

    public ConsultarSessao(Sessao sessao) {
        initComponents();
        setLocationRelativeTo(null);
        this.sessaoAtual = sessao;
        
        carregarIconeBusca();
        preencherListaSalas();
        
        preencherCampos();
        desabilitarCampos(); 
        
        editar.setEnabled(true);
        excluir.setEnabled(true);
        alterar.setEnabled(false);
        
        adicionarOuvintes();
    }
    
    private void preencherListaSalas() {
        SalaDAO dao = new SalaDAO();
        ArrayList<Sala> lista = dao.listarTodos();
        
        DefaultListModel<String> model = new DefaultListModel<>();
        
        for (Sala s : lista) {
            model.addElement(String.valueOf(s.getNumero()));
        }
        sala.setModel(model);
    }

    private void preencherCampos() {
        if (sessaoAtual == null){
            return;
        }

        tituloF.setText(sessaoAtual.getFilme().getTitulo());
        generoF.setText(sessaoAtual.getFilme().getGenero());
        sinopseF.setText(sessaoAtual.getFilme().getSinopse());
        diretorF.setText(sessaoAtual.getFilme().getDiretor());
        anoF.setText(String.valueOf(sessaoAtual.getFilme().getAno()));
        duracaoF.setText(String.valueOf(sessaoAtual.getFilme().getDuracao()));
        classF.setSelectedItem(sessaoAtual.getFilme().getClasIndicativa());
        codigoF.setText(String.valueOf(sessaoAtual.getFilme().getCodigo()));
        
        data.setText(sessaoAtual.getData());
        hora.setText(sessaoAtual.getHora());
        codigo.setText(String.valueOf(sessaoAtual.getId()));
        
        String numeroSala = String.valueOf(sessaoAtual.getSala().getNumero());
        sala.setSelectedValue(numeroSala, true);

        String caminho = sessaoAtual.getFilme().getCaminhoImagem();
        if (caminho != null && !caminho.isEmpty()) {
            exibirImagem(caminho);
        }
    }

    private void desabilitarCampos() {
        tituloF.setEnabled(false);
        generoF.setEnabled(false);
        sinopseF.setEnabled(false);
        diretorF.setEnabled(false);
        anoF.setEnabled(false);
        duracaoF.setEnabled(false);
        classF.setEnabled(false);
        codigoF.setEnabled(false);
        
        sala.setEnabled(false); 
        data.setEnabled(false);
        hora.setEnabled(false);
        codigo.setEnabled(false);
        
        if (sessaoAtual == null){
            excluir.setEnabled(false);
        }
    }

    private void habilitarEdicao() {
        tituloF.setEnabled(false);
        generoF.setEnabled(false);
        sinopseF.setEnabled(false);
        diretorF.setEnabled(false);
        anoF.setEnabled(false);
        duracaoF.setEnabled(false);
        classF.setEnabled(false);
        codigoF.setEnabled(false);
        
        sala.setEnabled(true); 
        data.setEnabled(true);
        hora.setEnabled(true);
        
        codigo.setEnabled(false);

        isEditando = true;
        JOptionPane.showMessageDialog(this, "Edição habilitada para Sala, Data e Hora.");
    }

    private void verificarAlteracoes() {
        if (isEditando){
            alterar.setEnabled(true);
        }
    }

    private void adicionarOuvintes() {
        DocumentListener dl = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { verificarAlteracoes(); }
            public void removeUpdate(DocumentEvent e) { verificarAlteracoes(); }
            public void changedUpdate(DocumentEvent e) { verificarAlteracoes(); }
        };
        
        data.getDocument().addDocumentListener(dl);
        hora.getDocument().addDocumentListener(dl);
        
        sala.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && isEditando) {
                verificarAlteracoes();
            }
        });
    }
    
    private void exibirImagem(String caminho) {
        try {
            File f = new File(caminho);
            if (f.exists()) {
                ImageIcon icon = new ImageIcon(caminho);
                int w = (posterF.getWidth() > 0) ? posterF.getWidth() : 100;
                int h = (posterF.getHeight() > 0) ? posterF.getHeight() : 137;
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                
                posterF.removeAll();
                posterF.setLayout(new BorderLayout());
                posterF.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);
                posterF.revalidate();
                posterF.repaint();
            }
        } catch (Exception e) {}
    }

    private void carregarIconeBusca() {
        try {
            java.net.URL imgUrl = getClass().getResource("/Imagens/lupa.png");
            if (imgUrl != null) {
                BufferedImage bi = ImageIO.read(imgUrl);
                busca.setIcon(new ImageIcon(bi.getScaledInstance(25, 25, Image.SCALE_SMOOTH)));
                busca.setText("Buscar Sessão");
                busca.setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                busca.setText("Buscar");
            }
        } catch (IOException e) {
            busca.setText("Buscar");
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        titulo1 = new javax.swing.JLabel();
        posterF = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        tituloF = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        generoF = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        anoF = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        diretorF = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        classF = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        duracaoF = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        codigoF = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        alterar = new javax.swing.JButton();
        cancelar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        sinopseF = new javax.swing.JEditorPane();
        excluir = new javax.swing.JButton();
        editar = new javax.swing.JButton();
        busca = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        sala = new javax.swing.JList<>();
        jLabel24 = new javax.swing.JLabel();
        hora = new javax.swing.JFormattedTextField();
        jLabel25 = new javax.swing.JLabel();
        data = new javax.swing.JFormattedTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        codigo = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));

        jPanel3.setBackground(new java.awt.Color(204, 204, 255));

        titulo1.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        titulo1.setText("Consultar Sessão");

        javax.swing.GroupLayout posterFLayout = new javax.swing.GroupLayout(posterF);
        posterF.setLayout(posterFLayout);
        posterFLayout.setHorizontalGroup(
            posterFLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        posterFLayout.setVerticalGroup(
            posterFLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 137, Short.MAX_VALUE)
        );

        jLabel11.setText("Título:");

        jLabel12.setText("Gênero:");

        jLabel13.setText("Ano:");

        jLabel14.setText("Pôster:");

        jLabel15.setText("Classificação:");

        jLabel16.setText("Diretor:");

        classF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Livre", "10", "12", "14", "16", "18" }));
        classF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                classFActionPerformed(evt);
            }
        });

        jLabel17.setText("Duração (minutos):");

        jLabel18.setText("Código:");

        jLabel19.setText("Sinopse:");

        alterar.setBackground(new java.awt.Color(0, 204, 102));
        alterar.setText("Alterar");
        alterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                alterarActionPerformed(evt);
            }
        });

        cancelar.setBackground(new java.awt.Color(102, 102, 255));
        cancelar.setText("Cancelar");
        cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarActionPerformed(evt);
            }
        });

        jScrollPane3.setViewportView(sinopseF);

        excluir.setBackground(new java.awt.Color(255, 102, 102));
        excluir.setText("Excluir");
        excluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excluirActionPerformed(evt);
            }
        });

        editar.setBackground(new java.awt.Color(102, 102, 255));
        editar.setText("Editar");
        editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editarActionPerformed(evt);
            }
        });

        busca.setText("jLabel11");
        busca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buscaMouseClicked(evt);
            }
        });

        jLabel23.setText("Sala:");

        sala.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane5.setViewportView(sala);

        jLabel24.setText("Horário (HH:mm):");

        try {
            hora.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##:##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel25.setText("Data:");

        try {
            data.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        jLabel1.setText("Código:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(hora, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel25)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(data, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(codigo)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(cancelar)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(editar))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(posterF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel14))
                                        .addGap(41, 41, 41)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(generoF, javax.swing.GroupLayout.DEFAULT_SIZE, 255, Short.MAX_VALUE)
                                            .addComponent(anoF)
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel11)
                                                    .addComponent(jLabel12)
                                                    .addComponent(jLabel13))
                                                .addGap(0, 0, Short.MAX_VALUE))
                                            .addComponent(tituloF)))
                                    .addComponent(jLabel19)
                                    .addComponent(titulo1))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(diretorF)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(busca)
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel15)
                                                .addComponent(classF, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel16)
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                        .addComponent(duracaoF, javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                    .addGap(18, 18, 18)
                                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel18)
                                                        .addComponent(codigoF)))))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(alterar)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(excluir))))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(20, 20, 20))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(titulo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jLabel14))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(posterF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(busca)
                        .addGap(19, 19, 19)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(tituloF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(classF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(generoF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(diretorF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(9, 9, 9)
                                .addComponent(anoF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel17)
                                    .addComponent(jLabel18))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(duracaoF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(codigoF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel24)
                                .addComponent(hora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel23))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel25)
                            .addComponent(data, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(alterar)
                    .addComponent(cancelar)
                    .addComponent(excluir)
                    .addComponent(editar))
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 706, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void classFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_classFActionPerformed
        if (isEditando) {
            alterar.setEnabled(true);
        }
    }//GEN-LAST:event_classFActionPerformed

    private void alterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarActionPerformed
        if (sessaoAtual == null) return;

        try {
            String numeroSalaTexto = sala.getSelectedValue();
            
            if (numeroSalaTexto == null) {
                JOptionPane.showMessageDialog(this, "Selecione uma sala na lista!");
                return;
            }
            
            int numeroSala = Integer.parseInt(numeroSalaTexto);
            
            sessaoAtual.getSala().setNumero(numeroSala);
            sessaoAtual.setData(data.getText());
            sessaoAtual.setHora(hora.getText());

            SessaoDAO dao = new SessaoDAO();
            if (dao.atualizar(sessaoAtual)) {
                JOptionPane.showMessageDialog(this, "Sessão atualizada!");
                desabilitarCampos();
                alterar.setEnabled(false);
                isEditando = false;
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro nos dados: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_alterarActionPerformed

    private void cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarActionPerformed
        new MenuAdministrador().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_cancelarActionPerformed

    private void excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excluirActionPerformed
        if (sessaoAtual != null) {
            int op = JOptionPane.showConfirmDialog(this, "Excluir esta sessão?", "Atenção", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                SessaoDAO dao = new SessaoDAO();
                if (dao.remover(sessaoAtual.getId())) {
                    JOptionPane.showMessageDialog(this, "Sessão excluída.");
                    sessaoAtual = null;
                    
                    tituloF.setText(""); generoF.setText("");
                    data.setText(""); hora.setText("");
                    codigo.setText(""); codigoF.setText("");
                    anoF.setText(""); diretorF.setText(""); 
                    duracaoF.setText(""); sinopseF.setText("");
                    
                    sala.clearSelection();
                    posterF.removeAll(); posterF.repaint();
                    
                    desabilitarCampos();
                    editar.setEnabled(false);
                    excluir.setEnabled(false);
                }
            }
        }
    }//GEN-LAST:event_excluirActionPerformed

    private void editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editarActionPerformed
        habilitarEdicao();
    }//GEN-LAST:event_editarActionPerformed

    private void buscaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buscaMouseClicked
        new PesquisarSessao().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_buscaMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ConsultarSessao.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultarSessao.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultarSessao.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultarSessao.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConsultarSessao().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterar;
    private javax.swing.JTextField anoF;
    private javax.swing.JLabel busca;
    private javax.swing.JButton cancelar;
    private javax.swing.JComboBox<String> classF;
    private javax.swing.JTextField codigo;
    private javax.swing.JTextField codigoF;
    private javax.swing.JFormattedTextField data;
    private javax.swing.JTextField diretorF;
    private javax.swing.JTextField duracaoF;
    private javax.swing.JButton editar;
    private javax.swing.JButton excluir;
    private javax.swing.JTextField generoF;
    private javax.swing.JFormattedTextField hora;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel posterF;
    private javax.swing.JList<String> sala;
    private javax.swing.JEditorPane sinopseF;
    private javax.swing.JLabel titulo1;
    private javax.swing.JTextField tituloF;
    // End of variables declaration//GEN-END:variables
}
