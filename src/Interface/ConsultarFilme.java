package Interface;

import Classes.Filme;
import DAO.FilmeDAO;
import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 *
 * @author Alaryce/Davy/Pedro Antonio
 */
public class ConsultarFilme extends javax.swing.JFrame {

    private Filme filmeAtual;
    private boolean isEditando = false;
    private String imagemCaminho;

    public ConsultarFilme() {
        initComponents();
        setLocationRelativeTo(null);
        
        carregarIconeBusca();
        desabilitarCampos();
        
        editar.setEnabled(false);
        excluir.setEnabled(false); 
        alterar.setEnabled(false);
        
        adicionarOuvintesDeTexto();
    }

    public ConsultarFilme(Filme filme) {
        initComponents();
        setLocationRelativeTo(null);
        this.filmeAtual = filme;
        
        carregarIconeBusca();
        preencherCampos();
        desabilitarCampos();
        
        editar.setEnabled(true);
        excluir.setEnabled(true);
        alterar.setEnabled(false);
        
        adicionarOuvintesDeTexto();
    }

    private void preencherCampos() {
        if (filmeAtual == null){
            return;
        }

        tituloS.setText(filmeAtual.getTitulo());
        generoS.setText(filmeAtual.getGenero());
        sinopseS.setText(filmeAtual.getSinopse());
        diretorS.setText(filmeAtual.getDiretor());
        codigoS.setText(String.valueOf(filmeAtual.getCodigo()));
        anoS.setText(String.valueOf(filmeAtual.getAno()));
        duracaoS.setText(String.valueOf(filmeAtual.getDuracao()));
        classS.setSelectedItem(filmeAtual.getClasIndicativa());
        
        String caminhoNoBanco = filmeAtual.getCaminhoImagem();
        if (caminhoNoBanco != null && !caminhoNoBanco.isEmpty()) {
            exibirImagemNoPoster(caminhoNoBanco);
        }
    }

    private void desabilitarCampos() {
        tituloS.setEnabled(false);
        generoS.setEnabled(false);
        sinopseS.setEnabled(false);
        diretorS.setEnabled(false);
        codigoS.setEnabled(false); 
        anoS.setEnabled(false);
        duracaoS.setEnabled(false);
        classS.setEnabled(false);
        
        if (filmeAtual == null) {
            excluir.setEnabled(false);
        }
    }

    private void habilitarEdicao() {
        tituloS.setEnabled(true);
        generoS.setEnabled(true);
        sinopseS.setEnabled(true);
        diretorS.setEnabled(true);
        codigoS.setEnabled(false);  // pk
        anoS.setEnabled(true);
        duracaoS.setEnabled(true);
        classS.setEnabled(true);
        
        isEditando = true;
        JOptionPane.showMessageDialog(this, "Edição habilitada.");
    }
    
    private void exibirImagemNoPoster(String caminho) {
        try {
            File f = new File(caminho);
            if (f.exists()) {
                ImageIcon iconOriginal = new ImageIcon(caminho);
                int panelW = (poster.getWidth() > 0) ? poster.getWidth() : 100;
                int panelH = (poster.getHeight() > 0) ? poster.getHeight() : 137;

                Image imgEscalada = iconOriginal.getImage().getScaledInstance(panelW, panelH, Image.SCALE_SMOOTH);
                JLabel lbl = new JLabel(new ImageIcon(imgEscalada));
                
                poster.removeAll();
                poster.setLayout(new BorderLayout());
                poster.add(lbl, BorderLayout.CENTER);
                poster.revalidate();
                poster.repaint();
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar imagem: " + e.getMessage());
        }
    }

    private void carregarIconeBusca() {
        try {
            java.net.URL imgUrl = getClass().getResource("/Imagens/lupa.png");
            if (imgUrl != null) {
                BufferedImage bi = ImageIO.read(imgUrl);
                busca.setIcon(new ImageIcon(bi.getScaledInstance(25, 25, Image.SCALE_SMOOTH)));
                busca.setText("Buscar Filmes");
                busca.setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                busca.setText("Buscar [Lupa]");
            }
        } catch (IOException e) {
            busca.setText("Buscar");
        }
    }

    private void verificarAlteracoes() {
        if (isEditando) {
            alterar.setEnabled(true);
        }
    }

    private void adicionarOuvintesDeTexto() {
        DocumentListener dl = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { verificarAlteracoes(); }
            public void removeUpdate(DocumentEvent e) { verificarAlteracoes(); }
            public void changedUpdate(DocumentEvent e) { verificarAlteracoes(); }
        };

        tituloS.getDocument().addDocumentListener(dl);
        generoS.getDocument().addDocumentListener(dl);
        sinopseS.getDocument().addDocumentListener(dl); 
        diretorS.getDocument().addDocumentListener(dl);
        anoS.getDocument().addDocumentListener(dl);
        duracaoS.getDocument().addDocumentListener(dl);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBoxMenuItem1 = new javax.swing.JCheckBoxMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        titulo = new javax.swing.JLabel();
        poster = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        tituloS = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        generoS = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        anoS = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        diretorS = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        classS = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        duracaoS = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        codigoS = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        alterar = new javax.swing.JButton();
        cancelar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        sinopseS = new javax.swing.JEditorPane();
        excluir = new javax.swing.JButton();
        editar = new javax.swing.JButton();
        busca = new javax.swing.JLabel();

        jCheckBoxMenuItem1.setSelected(true);
        jCheckBoxMenuItem1.setText("jCheckBoxMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));

        titulo.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        titulo.setText("Consultar Filme");

        poster.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                posterMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout posterLayout = new javax.swing.GroupLayout(poster);
        poster.setLayout(posterLayout);
        posterLayout.setHorizontalGroup(
            posterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        posterLayout.setVerticalGroup(
            posterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 137, Short.MAX_VALUE)
        );

        jLabel3.setText("Título:");

        jLabel4.setText("Gênero:");

        jLabel5.setText("Ano:");

        jLabel2.setText("Pôster:");

        jLabel6.setText("Classificação:");

        jLabel7.setText("Diretor:");

        classS.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Livre", "10", "12", "14", "16", "18" }));
        classS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                classSActionPerformed(evt);
            }
        });

        jLabel8.setText("Duração (minutos):");

        jLabel9.setText("Código:");

        jLabel10.setText("Sinopse:");

        alterar.setBackground(new java.awt.Color(0, 153, 102));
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

        jScrollPane2.setViewportView(sinopseS);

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cancelar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(editar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                        .addComponent(alterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(excluir))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(poster, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2)
                                .addComponent(classS, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8)
                                .addComponent(duracaoS, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(generoS)
                            .addComponent(anoS)
                            .addComponent(diretorS)
                            .addComponent(codigoS)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(tituloS)))
                    .addComponent(jLabel10)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(titulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(busca)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titulo)
                    .addComponent(busca))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(tituloS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(generoS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addGap(9, 9, 9)
                        .addComponent(anoS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(poster, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(diretorS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(classS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(codigoS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(duracaoS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(alterar)
                    .addComponent(cancelar)
                    .addComponent(excluir)
                    .addComponent(editar))
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void posterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_posterMouseClicked
        if (!isEditando) {
             JOptionPane.showMessageDialog(this, "Clique em 'Editar' primeiro para alterar a imagem.");
             return;
        }
        
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            imagemCaminho = file.getAbsolutePath();
            exibirImagemNoPoster(imagemCaminho);
            
            if (isEditando){
                alterar.setEnabled(true);
            }
        }
    }//GEN-LAST:event_posterMouseClicked

    private void classSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_classSActionPerformed
        if (isEditando) {
            alterar.setEnabled(true);
        }
    }//GEN-LAST:event_classSActionPerformed

    private void cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarActionPerformed
        new MenuAdministrador().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_cancelarActionPerformed

    private void alterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alterarActionPerformed
        if (filmeAtual == null) return;

        try {
            filmeAtual.setTitulo(tituloS.getText());
            filmeAtual.setGenero(generoS.getText());
            filmeAtual.setSinopse(sinopseS.getText());
            filmeAtual.setDiretor(diretorS.getText());
            filmeAtual.setClasIndicativa(classS.getSelectedItem().toString());
            filmeAtual.setAno(Integer.parseInt(anoS.getText()));
            filmeAtual.setDuracao(Integer.parseInt(duracaoS.getText()));
            
            if (imagemCaminho != null) {
                filmeAtual.setCaminhoImagem(imagemCaminho);
            }

            FilmeDAO dao = new FilmeDAO();
            if(dao.atualizar(filmeAtual)) {
                JOptionPane.showMessageDialog(this, "Filme atualizado com sucesso!");
                desabilitarCampos();
                alterar.setEnabled(false);
                isEditando = false;
                imagemCaminho = null;
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar no banco de dados.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Erro: 'Ano' e 'Duração' devem ser números inteiros.", "Erro de input", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_alterarActionPerformed

    private void buscaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buscaMouseClicked
        new PesquisaFilme().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_buscaMouseClicked

    private void editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editarActionPerformed
        habilitarEdicao();
    }//GEN-LAST:event_editarActionPerformed

    private void excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excluirActionPerformed
        if (filmeAtual != null) {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Tem certeza que deseja excluir o filme '" + filmeAtual.getTitulo() + "'?", 
                "Excluir Filme", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                FilmeDAO dao = new FilmeDAO();
                if (dao.excluir(filmeAtual.getCodigo())) {
                    JOptionPane.showMessageDialog(this, "Filme excluído.");
                    
                    filmeAtual = null;
                    poster.removeAll();
                    poster.repaint();
                    tituloS.setText("");
                    generoS.setText("");
                    sinopseS.setText("");
                    diretorS.setText("");
                    codigoS.setText("");
                    anoS.setText("");
                    duracaoS.setText("");
                    
                    desabilitarCampos();
                    editar.setEnabled(false);
                    excluir.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao excluir filme.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
         }
    }//GEN-LAST:event_excluirActionPerformed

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
            java.util.logging.Logger.getLogger(ConsultarFilme.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultarFilme.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultarFilme.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultarFilme.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConsultarFilme().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton alterar;
    private javax.swing.JTextField anoS;
    private javax.swing.JLabel busca;
    private javax.swing.JButton cancelar;
    private javax.swing.JComboBox<String> classS;
    private javax.swing.JTextField codigoS;
    private javax.swing.JTextField diretorS;
    private javax.swing.JTextField duracaoS;
    private javax.swing.JButton editar;
    private javax.swing.JButton excluir;
    private javax.swing.JTextField generoS;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel poster;
    private javax.swing.JEditorPane sinopseS;
    private javax.swing.JLabel titulo;
    private javax.swing.JTextField tituloS;
    // End of variables declaration//GEN-END:variables
}
