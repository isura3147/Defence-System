package defencesystem;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MainController extends javax.swing.JFrame {

    private MainControllerObservable mainControllerObservable;

    public MainController(MainControllerObservable mainControllerObservable) {
        initComponents();
        this.mainControllerObservable = mainControllerObservable;
        setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbbxSelectDefence = new javax.swing.JComboBox<>();
        btnCollectInformation = new javax.swing.JButton();
        chckbxAreaClear = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtSoldierCount = new javax.swing.JTextField();
        txtFuelAmount = new javax.swing.JTextField();
        txtAmmoAmount = new javax.swing.JTextField();
        slderPosition = new javax.swing.JSlider();
        jLabel4 = new javax.swing.JLabel();
        lblHeader = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaSendMessage = new javax.swing.JTextArea();
        chckbxSendPrivate = new javax.swing.JCheckBox();
        btnSendMessage = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtAreaHelicopter = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtAreaSubmarine = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtAreaTank = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cmbbxSelectDefence.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        cmbbxSelectDefence.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Defence", "Helicopter", "Tank", "Submarine", " " }));
        cmbbxSelectDefence.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnCollectInformation.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnCollectInformation.setText("Collect Information");
        btnCollectInformation.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCollectInformation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCollectInformationActionPerformed(evt);
            }
        });

        chckbxAreaClear.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        chckbxAreaClear.setText("Area Clear");
        chckbxAreaClear.setBorder(null);
        chckbxAreaClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chckbxAreaClearActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel1.setText("Ammo Amount");

        jLabel2.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel2.setText("Soldier Count");

        jLabel3.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel3.setText("Fuel Amount");

        txtSoldierCount.setEditable(false);
        txtSoldierCount.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        txtFuelAmount.setEditable(false);
        txtFuelAmount.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        txtAmmoAmount.setEditable(false);
        txtAmmoAmount.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        slderPosition.setMajorTickSpacing(20);
        slderPosition.setMinorTickSpacing(10);
        slderPosition.setPaintLabels(true);
        slderPosition.setPaintTicks(true);
        slderPosition.setSnapToTicks(true);
        slderPosition.setValue(0);
        slderPosition.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                slderPositionStateChanged(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel4.setText("Position");

        lblHeader.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 18)); // NOI18N
        lblHeader.setText("Main Controller");

        txtAreaSendMessage.setColumns(20);
        txtAreaSendMessage.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtAreaSendMessage.setRows(5);
        jScrollPane1.setViewportView(txtAreaSendMessage);

        chckbxSendPrivate.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        chckbxSendPrivate.setText("Send Private");

        btnSendMessage.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnSendMessage.setText("SEND");
        btnSendMessage.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSendMessage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendMessageActionPerformed(evt);
            }
        });

        txtAreaHelicopter.setEditable(false);
        txtAreaHelicopter.setColumns(20);
        txtAreaHelicopter.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtAreaHelicopter.setRows(5);
        jScrollPane2.setViewportView(txtAreaHelicopter);

        txtAreaSubmarine.setEditable(false);
        txtAreaSubmarine.setColumns(20);
        txtAreaSubmarine.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtAreaSubmarine.setRows(5);
        jScrollPane3.setViewportView(txtAreaSubmarine);

        txtAreaTank.setEditable(false);
        txtAreaTank.setColumns(20);
        txtAreaTank.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtAreaTank.setRows(5);
        jScrollPane4.setViewportView(txtAreaTank);

        jLabel6.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 12)); // NOI18N
        jLabel6.setText("HELICOPTER");

        jLabel7.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 12)); // NOI18N
        jLabel7.setText("TANK");

        jLabel8.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 12)); // NOI18N
        jLabel8.setText("SUBMARINE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(366, 366, 366)
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(slderPosition, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cmbbxSelectDefence, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(43, 43, 43)
                                        .addComponent(btnCollectInformation, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtFuelAmount))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtSoldierCount))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtAmmoAmount))
                                    .addComponent(jLabel4))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(82, 82, 82)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(chckbxSendPrivate)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(chckbxAreaClear, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(134, 134, 134)))))))
                .addContainerGap(28, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(233, 233, 233)
                .addComponent(jLabel8)
                .addGap(127, 127, 127))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbbxSelectDefence, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCollectInformation, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chckbxAreaClear, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(63, 63, 63)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSoldierCount, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFuelAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAmmoAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(chckbxSendPrivate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slderPosition, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6))))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCollectInformationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCollectInformationActionPerformed
        String selection = cmbbxSelectDefence.getSelectedItem().toString();
        if (selection.equals("Select Defence")) {
            JOptionPane.showMessageDialog(this, "Please Select Defence");
        } else {
            int[] defenceInfoArray = mainControllerObservable.getDefenceInfo(selection);
            txtAmmoAmount.setText(String.valueOf(defenceInfoArray[0]));
            txtFuelAmount.setText(String.valueOf(defenceInfoArray[1]));
            txtSoldierCount.setText(String.valueOf(defenceInfoArray[2]));
        }
    }//GEN-LAST:event_btnCollectInformationActionPerformed

    private void chckbxAreaClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chckbxAreaClearActionPerformed
        mainControllerObservable.updateArea(chckbxAreaClear.isSelected());
        if (chckbxAreaClear.isSelected()) {
            mainControllerObservable.enableArtillery(slderPosition.getValue());
        }
        else {
            mainControllerObservable.enableArtillery(0);
        }
    }//GEN-LAST:event_chckbxAreaClearActionPerformed

    private void btnSendMessageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendMessageActionPerformed
        if (chckbxSendPrivate.isSelected()) {
            String selection = cmbbxSelectDefence.getSelectedItem().toString();
            if (selection.equals("Select Defence")) {
                mainControllerObservable.sendMessage(lblHeader.getText(), txtAreaSendMessage.getText());
                txtAreaHelicopter.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
                txtAreaSubmarine.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
                txtAreaTank.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
            } else {
                mainControllerObservable.sendMessagePrivate(selection, txtAreaSendMessage.getText());
                if (selection.equals("Helicopter")) {
                    txtAreaHelicopter.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
                } else if (selection.equals("Tank")) {
                    txtAreaTank.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
                } else {
                    txtAreaSubmarine.append(lblHeader.getText() + " : " + txtAreaSendMessage.getText() + "\n");
                }
            }
        }
    }//GEN-LAST:event_btnSendMessageActionPerformed

    private void slderPositionStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_slderPositionStateChanged
        if (chckbxAreaClear.isSelected()) {
            mainControllerObservable.enableArtillery(slderPosition.getValue());
        }
    }//GEN-LAST:event_slderPositionStateChanged

    public void recieveMessage(String header, String message) {
        if (header.equals("HELICOPTER")) {
            txtAreaHelicopter.append(header + " : " + message + "\n");
        } else if (header.equals("TANK")) {
            txtAreaTank.append(header + " : " + message + "\n");
        } else {
            txtAreaSubmarine.append(header + " : " + message + "\n");
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCollectInformation;
    private javax.swing.JButton btnSendMessage;
    private javax.swing.JCheckBox chckbxAreaClear;
    private javax.swing.JCheckBox chckbxSendPrivate;
    private javax.swing.JComboBox<String> cmbbxSelectDefence;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JSlider slderPosition;
    private javax.swing.JTextField txtAmmoAmount;
    private javax.swing.JTextArea txtAreaHelicopter;
    private javax.swing.JTextArea txtAreaSendMessage;
    private javax.swing.JTextArea txtAreaSubmarine;
    private javax.swing.JTextArea txtAreaTank;
    private javax.swing.JTextField txtFuelAmount;
    private javax.swing.JTextField txtSoldierCount;
    // End of variables declaration//GEN-END:variables
}
