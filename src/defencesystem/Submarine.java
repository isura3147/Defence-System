package defencesystem;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class Submarine extends javax.swing.JFrame implements SuperDefence {

    private MainController mainController;
    private Communications communication;
    private int soldierCount;
    private int ammoCount;
    private int fuelAmount = 100;
    private int oxygenAmount = 100;

    public Submarine(MainController mainController) {
        initComponents();
        this.mainController = mainController;
        this.communication = new Communications(mainController);
        setVisible(true);
        timer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnSend = new javax.swing.JButton();
        btnTrident2 = new javax.swing.JButton();
        btnTomahawk = new javax.swing.JButton();
        btnMachineGun = new javax.swing.JButton();
        btnSonar = new javax.swing.JButton();
        lblHeader = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaMessage = new javax.swing.JTextArea();
        spnnerSoldierCount = new javax.swing.JSpinner();
        lblAreaCleared = new javax.swing.JLabel();
        checkbxPosition = new javax.swing.JCheckBox();
        jLabel2 = new javax.swing.JLabel();
        spnnerAmmoAmount = new javax.swing.JSpinner();
        txtSendMessage = new javax.swing.JTextField();
        slderOxygenAmount = new javax.swing.JSlider();
        jLabel6 = new javax.swing.JLabel();
        slderFuelAmount = new javax.swing.JSlider();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel3.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel3.setText("Fuel Amount");

        jLabel4.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel4.setText("Soldier Count");

        btnSend.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnSend.setText("SEND");
        btnSend.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        btnTrident2.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnTrident2.setText("TRIDENT-2");
        btnTrident2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnTrident2.setEnabled(false);

        btnTomahawk.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnTomahawk.setText("TOMAHAWK");
        btnTomahawk.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnTomahawk.setEnabled(false);

        btnMachineGun.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnMachineGun.setText("MACHINE GUN");
        btnMachineGun.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnMachineGun.setEnabled(false);

        btnSonar.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnSonar.setText("SONAR");
        btnSonar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSonar.setEnabled(false);

        lblHeader.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 18)); // NOI18N
        lblHeader.setText("SUBMARINE");

        txtAreaMessage.setEditable(false);
        txtAreaMessage.setColumns(20);
        txtAreaMessage.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        txtAreaMessage.setRows(5);
        jScrollPane1.setViewportView(txtAreaMessage);

        spnnerSoldierCount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spnnerSoldierCount.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        spnnerSoldierCount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnnerSoldierCountStateChanged(evt);
            }
        });

        lblAreaCleared.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        lblAreaCleared.setText("Area Not Cleared");

        checkbxPosition.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        checkbxPosition.setText("POSITION");

        jLabel2.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel2.setText("Ammo Amount");

        spnnerAmmoAmount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spnnerAmmoAmount.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        spnnerAmmoAmount.setMinimumSize(new java.awt.Dimension(61, 23));
        spnnerAmmoAmount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnnerAmmoAmountStateChanged(evt);
            }
        });

        txtSendMessage.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        slderOxygenAmount.setMajorTickSpacing(20);
        slderOxygenAmount.setMinorTickSpacing(10);
        slderOxygenAmount.setOrientation(javax.swing.JSlider.VERTICAL);
        slderOxygenAmount.setPaintLabels(true);
        slderOxygenAmount.setPaintTicks(true);
        slderOxygenAmount.setValue(100);
        slderOxygenAmount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                slderOxygenAmountStateChanged(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel6.setText("Oxygen Amount");

        slderFuelAmount.setMajorTickSpacing(20);
        slderFuelAmount.setMinorTickSpacing(10);
        slderFuelAmount.setOrientation(javax.swing.JSlider.VERTICAL);
        slderFuelAmount.setPaintLabels(true);
        slderFuelAmount.setPaintTicks(true);
        slderFuelAmount.setValue(100);
        slderFuelAmount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                slderFuelAmountStateChanged(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnTrident2, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMachineGun, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSonar, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(lblAreaCleared, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnTomahawk, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(110, 110, 110)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(spnnerSoldierCount, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(spnnerAmmoAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(151, 151, 151)
                                .addComponent(checkbxPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 483, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(26, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(slderFuelAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(76, 76, 76)
                        .addComponent(slderOxygenAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(361, 361, 361))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(lblAreaCleared, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnMachineGun, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSonar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(slderOxygenAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(slderFuelAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(181, 181, 181)
                                        .addComponent(btnTomahawk, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(spnnerSoldierCount, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(spnnerAmmoAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(110, 110, 110)
                                                .addComponent(checkbxPosition, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(18, 18, 18)
                                .addComponent(btnTrident2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
        communication.sendMessage(lblHeader.getText(), txtSendMessage.getText());
        txtAreaMessage.append(lblHeader.getText() + " : " + txtSendMessage.getText());
    }//GEN-LAST:event_btnSendActionPerformed

    private void spnnerSoldierCountStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnnerSoldierCountStateChanged
        this.soldierCount = (Integer) spnnerSoldierCount.getValue();
    }//GEN-LAST:event_spnnerSoldierCountStateChanged

    private void spnnerAmmoAmountStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnnerAmmoAmountStateChanged
        this.ammoCount = (Integer) spnnerAmmoAmount.getValue();
    }//GEN-LAST:event_spnnerAmmoAmountStateChanged

    private void slderFuelAmountStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_slderFuelAmountStateChanged
        this.fuelAmount = (Integer) slderFuelAmount.getValue();
    }//GEN-LAST:event_slderFuelAmountStateChanged

    private void slderOxygenAmountStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_slderOxygenAmountStateChanged
        this.oxygenAmount = (Integer) slderOxygenAmount.getValue();
    }//GEN-LAST:event_slderOxygenAmountStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMachineGun;
    private javax.swing.JButton btnSend;
    private javax.swing.JButton btnSonar;
    private javax.swing.JButton btnTomahawk;
    private javax.swing.JButton btnTrident2;
    private javax.swing.JCheckBox checkbxPosition;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAreaCleared;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JSlider slderFuelAmount;
    private javax.swing.JSlider slderOxygenAmount;
    private javax.swing.JSpinner spnnerAmmoAmount;
    private javax.swing.JSpinner spnnerSoldierCount;
    private javax.swing.JTextArea txtAreaMessage;
    private javax.swing.JTextField txtSendMessage;
    // End of variables declaration//GEN-END:variables

    Timer timer = new Timer(10000, new ActionListener() {
        int i = 1;
        @Override
        public void actionPerformed(ActionEvent e) {
            slderFuelAmount.setValue(slderFuelAmount.getValue() - i);
            slderOxygenAmount.setValue(slderOxygenAmount.getValue() - i);
            i++;
        }
    });
    
    @Override
    public void updateArea(boolean areaClear) {
        if (areaClear) {
            lblAreaCleared.setText("Area Clear");
        } else {
            lblAreaCleared.setText("Area Not Cleared");
        }
    }

    @Override
    public void recieveMessage(String header, String message) {
        txtAreaMessage.append(header + " : " + message + "\n");
    }

    @Override
    public String getHeader() {
        return lblHeader.getText();
    }

    @Override
    public int getAmmoCount() {
        return ammoCount;
    }

    @Override
    public int getFuelAmount() {
        return fuelAmount;
    }

    @Override
    public int getSoldierCount() {
        return soldierCount;
    }

    @Override
    public void enableArtillery(int position) {
        btnMachineGun.setEnabled(position > 0);
        btnSonar.setEnabled(position >= 20);
        btnTomahawk.setEnabled(position >= 40);
        btnTrident2.setEnabled(position > 80);
    }
}
