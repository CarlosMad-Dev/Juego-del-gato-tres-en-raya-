package TicTacToe;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class TicTacToe extends javax.swing.JFrame {

    player player1, player2, enTurno;
    
    public TicTacToe() {
        
        this.player1 = new player("NickName 1", 'X');
        this.player2 = new player("NickName 2", 'O');
        this.enTurno = this.player1;
        
        initComponents();
        this.setLocationRelativeTo(null);
    }
    
    public TicTacToe(player player1, player player2, char turno, player enTurno){
        
        this.player1 = player1;
        this.player2 = player2;
        this.enTurno = enTurno;
        
        initComponents();
        this.setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblTurno = new javax.swing.JLabel();
        btnReset = new javax.swing.JButton();
        lblStatusGame = new javax.swing.JLabel();
        pnlTabla = new javax.swing.JPanel();
        sqA1 = new javax.swing.JLabel();
        sqA2 = new javax.swing.JLabel();
        sqA3 = new javax.swing.JLabel();
        sqB1 = new javax.swing.JLabel();
        sqB2 = new javax.swing.JLabel();
        sqB3 = new javax.swing.JLabel();
        sqC1 = new javax.swing.JLabel();
        sqC2 = new javax.swing.JLabel();
        sqC3 = new javax.swing.JLabel();
        lblPlayer1 = new javax.swing.JLabel();
        lblPlayer2 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("The Game:  Tic Tac Toe  X  /  O");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 204, 0));

        lblTurno.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTurno.setForeground(new java.awt.Color(255, 255, 255));
        lblTurno.setText("Turno:  "+enTurno.getNick()+" ("+enTurno.getFig()+")");

        btnReset.setBackground(new java.awt.Color(153, 153, 153));
        btnReset.setFont(new java.awt.Font("Lucida Console", 1, 14)); // NOI18N
        btnReset.setForeground(new java.awt.Color(0, 0, 0));
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblStatusGame.setBackground(jPanel1.getBackground());
        lblStatusGame.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lblStatusGame.setForeground(new java.awt.Color(0, 0, 0));
        lblStatusGame.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatusGame.setText(" ");

        pnlTabla.setBackground(new java.awt.Color(255, 153, 51));
        pnlTabla.setEnabled(false);

        sqA1.setBackground(getColorFondo());
        sqA1.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqA1.setForeground(new java.awt.Color(0, 0, 0));
        sqA1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqA1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqA1.setOpaque(true);
        sqA1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqA1MousePressed(evt);
            }
        });

        sqA2.setBackground(getColorFondo());
        sqA2.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqA2.setForeground(new java.awt.Color(0, 0, 0));
        sqA2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqA2.setText(" ");
        sqA2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqA2.setOpaque(true);
        sqA2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqA2MousePressed(evt);
            }
        });

        sqA3.setBackground(getColorFondo());
        sqA3.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqA3.setForeground(new java.awt.Color(0, 0, 0));
        sqA3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqA3.setText(" ");
        sqA3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqA3.setOpaque(true);
        sqA3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqA3MousePressed(evt);
            }
        });

        sqB1.setBackground(getColorFondo());
        sqB1.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqB1.setForeground(new java.awt.Color(0, 0, 0));
        sqB1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqB1.setText(" ");
        sqB1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqB1.setOpaque(true);
        sqB1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqB1MousePressed(evt);
            }
        });

        sqB2.setBackground(getColorFondo());
        sqB2.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqB2.setForeground(new java.awt.Color(0, 0, 0));
        sqB2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqB2.setText(" ");
        sqB2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqB2.setOpaque(true);
        sqB2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqB2MousePressed(evt);
            }
        });

        sqB3.setBackground(getColorFondo());
        sqB3.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqB3.setForeground(new java.awt.Color(0, 0, 0));
        sqB3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqB3.setText(" ");
        sqB3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqB3.setOpaque(true);
        sqB3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqB3MousePressed(evt);
            }
        });

        sqC1.setBackground(getColorFondo());
        sqC1.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqC1.setForeground(new java.awt.Color(0, 0, 0));
        sqC1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqC1.setText(" ");
        sqC1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqC1.setOpaque(true);
        sqC1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqC1MousePressed(evt);
            }
        });

        sqC2.setBackground(getColorFondo());
        sqC2.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqC2.setForeground(new java.awt.Color(255, 0, 255));
        sqC2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqC2.setText(" ");
        sqC2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqC2.setOpaque(true);
        sqC2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqC2MousePressed(evt);
            }
        });

        sqC3.setBackground(getColorFondo());
        sqC3.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        sqC3.setForeground(new java.awt.Color(0, 0, 0));
        sqC3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sqC3.setText(" ");
        sqC3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        sqC3.setOpaque(true);
        sqC3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                sqC3MousePressed(evt);
            }
        });

        javax.swing.GroupLayout pnlTablaLayout = new javax.swing.GroupLayout(pnlTabla);
        pnlTabla.setLayout(pnlTablaLayout);
        pnlTablaLayout.setHorizontalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addComponent(sqC1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(sqC2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(sqB1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sqA1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sqA2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sqB2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sqC3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sqA3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sqB3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTablaLayout.setVerticalGroup(
            pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTablaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(sqA2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sqA1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(sqB1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sqB2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlTablaLayout.createSequentialGroup()
                        .addComponent(sqA3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(sqB3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(sqC2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(sqC1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(sqC3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblPlayer1.setForeground(new java.awt.Color(204, 0, 0));
        lblPlayer1.setText("Jugador 1:  "+player1.getNick());

        lblPlayer2.setForeground(new java.awt.Color(0, 0, 153));
        lblPlayer2.setText("Jugador 2:  "+player2.getNick());

        btnMenu.setBackground(new java.awt.Color(153, 153, 153));
        btnMenu.setFont(new java.awt.Font("Lucida Console", 1, 12)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(0, 0, 0));
        btnMenu.setText("Menu");
        btnMenu.setNextFocusableComponent(jPanel1);
        btnMenu.setRequestFocusEnabled(false);
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblPlayer1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblPlayer2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnReset)
                                .addGap(96, 96, 96)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addComponent(lblTurno))
                            .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnMenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblStatusGame, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(lblTurno))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblPlayer1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlTabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblPlayer2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 154, Short.MAX_VALUE)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatusGame, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMenu))
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean esVacio(JLabel cuadro){
        return (cuadro.getText().trim()).equals("");
    }
    
    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        reset();
    }//GEN-LAST:event_btnResetActionPerformed

    private void sqC3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqC3MousePressed
        if(esVacio(sqC3)){
            juego [2][2] = enTurno.getFig();
            clickCuadro(sqC3);
        }
        
    }//GEN-LAST:event_sqC3MousePressed

    private void sqC2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqC2MousePressed

        if(esVacio(sqC2)){
            juego [2][1] = enTurno.getFig();
            clickCuadro(sqC2);
        }
        
    }//GEN-LAST:event_sqC2MousePressed

    private void sqC1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqC1MousePressed

        if(esVacio(sqC1)){
            juego [2][0] = enTurno.getFig();
            clickCuadro(sqC1);
        }
        
    }//GEN-LAST:event_sqC1MousePressed

    private void sqB3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqB3MousePressed

        if(esVacio(sqB3)){
            juego [1][2] = enTurno.getFig();
            clickCuadro(sqB3);
        }
        
    }//GEN-LAST:event_sqB3MousePressed

    private void sqB2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqB2MousePressed

        if(esVacio(sqB2)){
            juego [1][1] = enTurno.getFig();
            clickCuadro(sqB2);
        }
        
    }//GEN-LAST:event_sqB2MousePressed

    private void sqB1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqB1MousePressed

        if(esVacio(sqB1)){
            juego [1][0] = enTurno.getFig();
            clickCuadro(sqB1);
        }
        
    }//GEN-LAST:event_sqB1MousePressed

    private void sqA3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqA3MousePressed

        if(esVacio(sqA3)){
            juego [0][2] = enTurno.getFig();
            clickCuadro(sqA3);
        }
        
    }//GEN-LAST:event_sqA3MousePressed

    private void sqA2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqA2MousePressed

        if(esVacio(sqA2)){
            juego [0][1] = enTurno.getFig();
            clickCuadro(sqA2);
        }
        
    }//GEN-LAST:event_sqA2MousePressed

    private void sqA1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sqA1MousePressed
        
        if(esVacio(sqA1)){
            juego[0][0] = enTurno.getFig();
            clickCuadro(sqA1);
        }
        
    }//GEN-LAST:event_sqA1MousePressed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        this.setVisible(false);
        new Menu().setVisible(true);
    }//GEN-LAST:event_btnMenuActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new TicTacToe().setVisible(true);
        });
    }
    
    char juego[][] = new char[3][3];
    
    //REALIZA LAS ACCIONES CORRESPONDIENTES AL CLICKEAR LOS RECUADROS
    public void clickCuadro(JLabel label){
        label.setText(""+enTurno.getFig());
        lblStatusGame.setText("");
        evaluarGanador();
        cambioTurno();
        lblTurno.setText("Turno:  "+enTurno.getNick()+" ("+enTurno.getFig()+")");
    }
    
    
    //CAMBIA DE JUGADOR EN TURNO DESPUES DE CADA MOVIMIENTO
    public void cambioTurno(){
        
        if(enTurno == player1){
            enTurno = player2;
            fondo = new Color(0,173,133);
        }else if(enTurno == player2){
            enTurno = player1;
            fondo = new Color(184,214,12);
        }
        cambiarColor();
    }
    
    
    //OBTENER EL NOMBRE DEL GANADOR
    public void evaluarGanador() {
        boolean hayGanador = false;
        String ganador = "   ";
        
        //HORIZONTAL
        for(int i = 0; i<3; i++){
            if((juego[i][0] == juego[i][1] && juego[i][1]==juego[i][2]) && juego [i][0]!=0){
            hayGanador = true;
            ganador += enTurno.getNick();
            }
        }
        
        //VERTICAL
        for(int i = 0; i<3; i++){
            if((juego[0][i] == juego[1][i] && juego[1][i]==juego[2][i]) && juego [0][i] != 0){
            hayGanador = true;
            ganador += enTurno.getNick();
            }
        }
        
        //DIAGONAL
        
        if((juego[0][0] == juego[1][1] && juego[1][1]==juego[2][2]) && juego [0][0] != 0){
            hayGanador = true;
            ganador += enTurno.getNick();
        }
        
        if((juego[2][0] == juego[1][1] && juego[1][1]==juego[0][2]) && juego [2][0] != 0){
            hayGanador = true;
            ganador += enTurno.getNick();
        }
        
        if(hayGanador){
            ganador(ganador);
            reset();
        }
        
        if(tablaCompleta()){
            lblStatusGame.setText("JUEGO REINICIADO");
            reset();
        }
        
    }
    
    
    //MOSTRAR MENSAJE EN PANTALLA CON EL NOMBRE DEL GANADOR
    public void ganador(String ganador){
        String Options[] = {"Menú Principal","Reiniciar", "Salir"};
        
        int op = JOptionPane.showOptionDialog(null, "GANADOR:  "+ganador, "JUEGO TERMINADO!!", 0, 1, null, Options, null);
        
        switch(op){
            case -1 -> System.exit(0);
            case 0 -> {
                this.setVisible(false);
                new Menu().setVisible(true);
            }
            case 1 -> reset();
            case 2 -> System.exit(0);
        }
    }
    
    
    //RETORNA TRUE OR FALSE SI LA TABLA ESTA LLENA
    public boolean tablaCompleta(){
        boolean full = true;
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                if(juego[i][j]==0){
                    full = false;
                }
            }
        }
        return full;
    }
    
    
    //REINICIA LOS VALORES DEL TABLERO
    public void reset(){
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3; j++){
                juego[i][j] = 0;
            }
        }
        
        sqA1.setText("");
        sqA2.setText("");
        sqA3.setText("");
        sqB1.setText("");
        sqB2.setText("");
        sqB3.setText("");
        sqC1.setText("");
        sqC2.setText("");
        sqC3.setText("");
        fondo = new Color(0,173,133);
        cambiarColor();
        
        int turno = (int)(Math.random()*2);
        
        if(turno == 1){
            enTurno = player1;
        }else if(turno == 0){
            enTurno = player2;
        }
        lblTurno.setText("Turno:  "+enTurno.getNick()+" ("+enTurno.getFig()+")");
        
    }
    
    public void imprimirJuego(){
        for(int i = 0; i<3; i++){
            for(int j = 0; j<3;j++){
                System.out.print("["+juego[i][j]+"]  ");
            }
            System.out.println("");
        }
        System.out.println("\n");
    }
    
    
    //CAMBIA LOS COLORES DE LOS RECUADROS DEL TABLERO
    public void cambiarColor(){
        sqA1.setBackground(fondo);
        sqA2.setBackground(fondo);
        sqA3.setBackground(fondo);
        sqB1.setBackground(fondo);
        sqB2.setBackground(fondo);
        sqB3.setBackground(fondo);
        sqC1.setBackground(fondo);
        sqC2.setBackground(fondo);
        sqC3.setBackground(fondo);
    }

    public Color getColorFondo(){
        return fondo;
    }
    Color fondo = new Color(0,173,133);

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReset;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblPlayer1;
    private javax.swing.JLabel lblPlayer2;
    private javax.swing.JLabel lblStatusGame;
    private javax.swing.JLabel lblTurno;
    private javax.swing.JPanel pnlTabla;
    private javax.swing.JLabel sqA1;
    private javax.swing.JLabel sqA2;
    private javax.swing.JLabel sqA3;
    private javax.swing.JLabel sqB1;
    private javax.swing.JLabel sqB2;
    private javax.swing.JLabel sqB3;
    private javax.swing.JLabel sqC1;
    private javax.swing.JLabel sqC2;
    private javax.swing.JLabel sqC3;
    // End of variables declaration//GEN-END:variables
}
