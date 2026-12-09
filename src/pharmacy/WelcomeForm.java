package pharmacy;

public class WelcomeForm extends javax.swing.JFrame {
    public WelcomeForm() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        caption = new javax.swing.JLabel();
        openButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Зимняя аптека");
        getContentPane().setLayout(new java.awt.FlowLayout());
        caption.setText("Рабочее место аптеки");
        getContentPane().add(caption);
        openButton.setText("Открыть калькулятор");
        openButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                openButtonActionPerformed(evt);
            }
        });
        getContentPane().add(openButton);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void openButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openButtonActionPerformed
        PharmacyApp.main(new String[0]);
        dispose();
    }//GEN-LAST:event_openButtonActionPerformed

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new WelcomeForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel caption;
    private javax.swing.JButton openButton;
    // End of variables declaration//GEN-END:variables
}
