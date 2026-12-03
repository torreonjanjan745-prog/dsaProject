  package commerce;
   import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JLayeredPane;
import javax.swing.Timer;
       public class sHOP extends javax.swing.JFrame {
           private int cartCount = 0;
    
    private JLabel cartBadge;
    
    
    
    public sHOP() {
        initComponents();
        setLocationRelativeTo(null);
        setVisible(true);
        
        cartBadge = new JLabel("0", SwingConstants.CENTER);
        cartBadge.setOpaque(true);
        cartBadge.setBackground(Color.BLACK);
        cartBadge.setForeground(Color.WHITE);
        cartBadge.setFont(new Font("Arial", Font.BOLD, 14));
        cartBadge.setSize(50, 50);
        cartBadge.setVisible(false);

        this.getLayeredPane().add(
            cartBadge,
            JLayeredPane.POPUP_LAYER
        );
    


    
    
        
    
        public class ProductDetailForm extends javax.swing.JFrame {
          
        }
        
        
        
        
        
        
        
        
        
        
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtProduct1 = new javax.swing.JLabel();
        flyingLabel = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btnAddToCart = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        txtProduct = new javax.swing.JLabel();
        txtSeller1 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel1.setBackground(new java.awt.Color(255, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/cart2 (2).png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 290, 110, 80));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 102));
        jLabel3.setText("Everything You Need Is Here To Our Shop");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 80, 380, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/cart2 (2).png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 20, -1, 100));

        jLabel1.setBackground(new java.awt.Color(204, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/bags.png"))); // NOI18N
        jLabel1.setText("WELCOME TO OUR SHOP");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 130));

        txtProduct1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtProduct1.setForeground(new java.awt.Color(255, 255, 255));
        txtProduct1.setText("PRODUCT ID : 1120001");
        jPanel1.add(txtProduct1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 370, -1, -1));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 0, 1400, 130));

        flyingLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        flyingLabel.setForeground(new java.awt.Color(255, 255, 255));
        flyingLabel.setText("1");
        getContentPane().add(flyingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 12, 30, 30));

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/sirts.jpg"))); // NOI18N
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(39, 31, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("PRODUCT NAME : BASKETBALL SHOES");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 200, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("PRODUCT ID : 1160001");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 230, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 260, -1, -1));

        jButton1.setBackground(new java.awt.Color(255, 51, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("ORDER NOW");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrderButtonPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 299, 231, 57));

        btnAddToCart.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart.setText("ADD TO CART ");
        btnAddToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartPerformed(evt);
            }
        });
        jPanel2.add(btnAddToCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 367, 230, 60));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/jeans1 (2).png"))); // NOI18N
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(404, 45, -1, -1));

        txtProduct.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtProduct.setForeground(new java.awt.Color(255, 255, 255));
        txtProduct.setText("PRODUCT NAME : T-SHIRT");
        jPanel2.add(txtProduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(37, 206, -1, -1));

        txtSeller1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller1.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller1.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(txtSeller1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 258, -1, -1));

        jButton3.setBackground(new java.awt.Color(255, 51, 51));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("ORDER NOW");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrderButtonPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 300, 231, 57));

        jButton4.setBackground(new java.awt.Color(51, 51, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        jButton4.setText("ADD TO CART ");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 370, 231, 57));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/cap4.png"))); // NOI18N
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 40, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("PRODUCT NAME : JEANS");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(404, 206, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("PRODUCT ID : 1150001");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(372, 258, -1, -1));

        jButton5.setBackground(new java.awt.Color(255, 51, 51));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("ORDER NOW");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrderButtonPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(372, 299, 231, 57));

        jButton6.setBackground(new java.awt.Color(51, 51, 255));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        jButton6.setText("ADD TO CART ");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(372, 367, 231, 57));

        jLabel17.setText("jLabel17");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(1184, 78, -1, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/shoes.png"))); // NOI18N
        jLabel18.setText("jLabel18");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 20, -1, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("PRODUCT NAME : CAP");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 200, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("PRODUCT ID : 1150001");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 230, -1, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 260, -1, -1));

        jButton7.setBackground(new java.awt.Color(255, 51, 51));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("ORDER NOW");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrderButtonPerformed(evt);
            }
        });
        jPanel2.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 300, 231, 57));

        jButton8.setBackground(new java.awt.Color(51, 51, 255));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        jButton8.setText("ADD TO CART ");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartPerformed(evt);
            }
        });
        jPanel2.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 370, 231, 57));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("PRODUCT ID : 1140001");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(404, 232, -1, -1));

        jLabel10.setText("jLabel10");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 390, -1, -1));

        jLabel11.setText("flyingLabel1");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 390, -1, -1));

        jLabel12.setText("flyingLabel1");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 380, -1, -1));

        jLabel23.setText("jLabel23");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 380, -1, -1));

        jScrollPane2.setViewportView(jPanel2);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 1350, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void OrderButtonPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OrderButtonPerformed
     order order = new order(
            "T-SHIRT",
            "1120001",
            "JHANJHAN G TORREON"
        );

        order.setVisible(true);
    


    

        

    }//GEN-LAST:event_OrderButtonPerformed
 
    private void btnAddToCartPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCartPerformed
   cartCount++;

        // 1. FLYING NUMBER
        JLabel flyingLabel = new JLabel("1", SwingConstants.CENTER);
        flyingLabel.setOpaque(true);
        flyingLabel.setBackground(new Color(0, 0, 0));
        flyingLabel.setForeground(Color.WHITE);
        flyingLabel.setFont(new Font("Arial", Font.BOLD, 34));
        flyingLabel.setSize(50, 58);

        // START POSITION
        Point start = btnAddToCart.getLocationOnScreen();
        Point frameLoc = this.getLocationOnScreen();

        int startX = start.x - frameLoc.x;
        int startY = start.y - frameLoc.y;

        // CART ICON POSITION
        Point end = jLabel4.getLocationOnScreen();

        int endX = end.x - frameLoc.x + 20;
        int endY = end.y - frameLoc.y - 10;

        flyingLabel.setLocation(startX, startY);

        this.getLayeredPane().add(
            flyingLabel,
            JLayeredPane.POPUP_LAYER
        );

        // 2. FLYING ANIMATION
        javax.swing.Timer timer = new javax.swing.Timer(10, null);

        final int[] step = {0};
        final int totalSteps = 40;

        timer.addActionListener(e -> {

            step[0]++;

            double progress = (double) step[0] / totalSteps;

            int x = (int) (
                startX + (endX - startX) * progress
            );

            int y = (int) (
                startY + (endY - startY) * progress
                - Math.sin(progress * Math.PI) * 100
            );

            flyingLabel.setLocation(x, y);

            // 3. ARRIVED AT CART
            if (step[0] >= totalSteps) {

                timer.stop();

                // REMOVE FLYING NUMBER
                this.getLayeredPane().remove(flyingLabel);

                // UPDATE SAME CART BADGE
                cartBadge.setText(String.valueOf(cartCount));

                cartBadge.setLocation(endX, endY);
                cartBadge.setVisible(true);

                this.getLayeredPane().setLayer(
                    cartBadge,
                    JLayeredPane.POPUP_LAYER
                );

                this.getLayeredPane().repaint();
            }
        });

        timer.start();
    

     
 
  

       
  
  
    }//GEN-LAST:event_btnAddToCartPerformed
       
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
            java.util.logging.Logger.getLogger(sHOP.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(sHOP.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(sHOP.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(sHOP.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new sHOP().setVisible(true);
            }
        });
       }
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JLabel flyingLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel txtProduct;
    private javax.swing.JLabel txtProduct1;
    private javax.swing.JLabel txtSeller1;
    // End of variables declaration//GEN-END:variables
}
