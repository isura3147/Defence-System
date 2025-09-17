package defencesystem;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class Tank extends javax.swing.JFrame implements SuperDefence {

    private MainController mainController;
    private Communications communication;
    private int soldierCount;
    private int ammoCount;
    private int fuelAmount = 100;

    public Tank(MainController mainController) {
        initComponents();
        this.mainController = mainController;
        this.communication = new Communications(mainController);
        setVisible(true);
        timer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        spnnerSoldierCount = new javax.swing.JSpinner();
        checkbxPosition = new javax.swing.JCheckBox();
        spnnerAmmoAmount = new javax.swing.JSpinner();
        slderFuelAmount = new javax.swing.JSlider();
        jLabel4 = new javax.swing.JLabel();
        btnRotate = new javax.swing.JButton();
        btnMachineGun = new javax.swing.JButton();
        btnMissile = new javax.swing.JButton();
        lblHeader = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaMessage = new javax.swing.JTextArea();
        lblAreaCleared = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtSendMessage = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btnSend = new javax.swing.JButton();
        btnRadar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        spnnerSoldierCount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spnnerSoldierCount.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        spnnerSoldierCount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnnerSoldierCountStateChanged(evt);
            }
        });

        checkbxPosition.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        checkbxPosition.setText("POSITION");

        spnnerAmmoAmount.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spnnerAmmoAmount.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        spnnerAmmoAmount.setMinimumSize(new java.awt.Dimension(61, 23));
        spnnerAmmoAmount.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnnerAmmoAmountStateChanged(evt);
            }
        });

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

        jLabel4.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel4.setText("Soldier Count");

        btnRotate.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnRotate.setText("ROTATE");
        btnRotate.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRotate.setEnabled(false);

        btnMachineGun.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnMachineGun.setText("MACHINE GUN");
        btnMachineGun.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnMachineGun.setEnabled(false);

        btnMissile.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnMissile.setText("MISSLE");
        btnMissile.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnMissile.setEnabled(false);

        lblHeader.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 18)); // NOI18N
        lblHeader.setText("TANK");

        txtAreaMessage.setEditable(false);
        txtAreaMessage.setColumns(20);
        txtAreaMessage.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        txtAreaMessage.setRows(5);
        jScrollPane1.setViewportView(txtAreaMessage);

        lblAreaCleared.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        lblAreaCleared.setText("Area Not Cleared");

        jLabel2.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel2.setText("Ammo Amount");

        txtSendMessage.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        jLabel3.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        jLabel3.setText("Fuel Amount");

        btnSend.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnSend.setText("SEND");
        btnSend.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        btnRadar.setFont(new java.awt.Font("WinCC_flexible_smart", 1, 14)); // NOI18N
        btnRadar.setText("RADAR");
        btnRadar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRadar.setEnabled(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnRotate, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnMachineGun, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnMissile, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addComponent(lblAreaCleared, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(btnRadar, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(129, 129, 129)
                                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(txtSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 483, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(slderFuelAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(71, 71, 71))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))))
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
                        .addComponent(btnMissile, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(slderFuelAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(181, 181, 181)
                                        .addComponent(btnRadar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                                .addComponent(btnRotate, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtSendMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(20, Short.MAX_VALUE))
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMachineGun;
    private javax.swing.JButton btnMissile;
    private javax.swing.JButton btnRadar;
    private javax.swing.JButton btnRotate;
    private javax.swing.JButton btnSend;
    private javax.swing.JCheckBox checkbxPosition;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAreaCleared;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JSlider slderFuelAmount;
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
        btnMissile.setEnabled(position >= 20);
        btnRadar.setEnabled(position >= 40);
        btnRotate.setEnabled(position > 80);
    }
}
