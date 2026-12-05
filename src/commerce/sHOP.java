  package commerce;
   import java.awt.Color;
 import java.awt.Font;
 import java.awt.Point;
 import javax.swing.JLabel;
 import javax.swing.SwingConstants;
 import javax.swing.JLayeredPane;
 import javax.swing.Timer;
 import javax.swing.JOptionPane;
  public class sHOP extends javax.swing.JFrame {
   private int cartCount = 0;
    
    private JLabel cartBadge;
    public sHOP() {
        initComponents();
        setLocationRelativeTo(null);
        setVisible(true);
        database.connect();
        
        cartBadge = new JLabel("0", SwingConstants.CENTER);
        cartBadge.setOpaque(true);
        cartBadge.setBackground(Color.BLACK);
        cartBadge.setForeground(Color.WHITE);
        cartBadge.setFont(new Font("Arial", Font.BOLD, 14));
        cartBadge.setSize(28, 28);
        cartBadge.setVisible(false);

        this.getLayeredPane().add(
            cartBadge,
            JLayeredPane.POPUP_LAYER
        );
    }
         public class ProductDetailForm extends javax.swing.JFrame { 
        }
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane4 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtProduct1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        flyingLabel = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btnAddToCart = new javax.swing.JButton();
        jeansTxt = new javax.swing.JLabel();
        txtProduct = new javax.swing.JLabel();
        txtSeller1 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        txtJeans = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtSeller2 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txtSeller3 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jLabel30 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        txtSeller4 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        txtSeller5 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        btnAddToCart1 = new javax.swing.JButton();
        btnAddToCart3 = new javax.swing.JButton();
        btnAddToCart4 = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        txtSeller6 = new javax.swing.JLabel();
        jButton11 = new javax.swing.JButton();
        btnAddToCart5 = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        txtSeller7 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        btnAddToCart6 = new javax.swing.JButton();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        txtSeller8 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        jLabel44 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        txtSeller9 = new javax.swing.JLabel();
        jButton16 = new javax.swing.JButton();
        btnAddToCart9 = new javax.swing.JButton();
        btnAddToCart10 = new javax.swing.JButton();
        btnAddToCart11 = new javax.swing.JButton();

        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane4.setToolTipText("");
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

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
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, 380, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/JJ.png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 40, 80, 70));

        jLabel1.setBackground(new java.awt.Color(204, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/bags.png"))); // NOI18N
        jLabel1.setText("WELCOME TO OUR SHOP");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 1370, 130));

        txtProduct1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtProduct1.setForeground(new java.awt.Color(255, 255, 255));
        txtProduct1.setText("PRODUCT ID : 1120001");
        jPanel1.add(txtProduct1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 370, -1, -1));

        jButton2.setBackground(new java.awt.Color(0, 0, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("CHECKOUT");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1133, 43, 210, 60));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 0, 1400, 130));

        flyingLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        flyingLabel.setForeground(new java.awt.Color(255, 255, 255));
        flyingLabel.setText("1");
        getContentPane().add(flyingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1066, 12, 30, 30));

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(1321, 4000));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/sirts.jpg"))); // NOI18N
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("PRODUCT NAME : BASKETBALL SHOES");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 180, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("PRODUCT ID : 1160001");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 210, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 240, -1, -1));

        jButton1.setBackground(new java.awt.Color(204, 153, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("ORDER NOW");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrderButtonPerformanced(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 231, 60));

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
        jPanel2.add(btnAddToCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 790, 230, 60));

        jeansTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/jeans1 (2).png"))); // NOI18N
        jPanel2.add(jeansTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 10, -1, -1));

        txtProduct.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtProduct.setForeground(new java.awt.Color(255, 255, 255));
        txtProduct.setText("PRODUCT NAME : T-SHIRT");
        jPanel2.add(txtProduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        txtSeller1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller1.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller1.setText("SELLER NAME : ANNIEL VALLADOLID ");
        jPanel2.add(txtSeller1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 680, -1, -1));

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
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 360, 220, 60));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/cap4.png"))); // NOI18N
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 10, -1, -1));

        txtJeans.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtJeans.setForeground(new java.awt.Color(255, 255, 255));
        txtJeans.setText("PRODUCT NAME : JEANS");
        jPanel2.add(txtJeans, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("PRODUCT ID : 1150001");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 240, -1, -1));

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
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 357, 231, 60));

        jLabel17.setText("jLabel17");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(1184, 78, -1, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/shoes.png"))); // NOI18N
        jLabel18.setText("jLabel18");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 10, -1, 160));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("PRODUCT NAME : CAP");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 180, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("PRODUCT ID : 1150001");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 210, -1, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 240, -1, -1));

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
        jPanel2.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 360, 231, 60));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("PRODUCT ID : 1140001");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 210, -1, -1));

        jLabel10.setText("jLabel10");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 390, -1, -1));

        jLabel11.setText("flyingLabel1");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 390, -1, -1));

        jLabel12.setText("flyingLabel1");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 380, -1, -1));

        jLabel23.setText("jLabel23");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 380, -1, -1));

        jButton9.setBackground(new java.awt.Color(255, 153, 0));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("ORDER NOW ");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jeansActionPerformed(evt);
            }
        });
        jPanel2.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, 230, 60));

        jButton5.setBackground(new java.awt.Color(255, 153, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("ORDER NOW ");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SapatosPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 280, 220, 60));

        jButton3.setBackground(new java.awt.Color(204, 153, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("ORDER NOW ");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CapActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 280, 220, 60));

        jButton7.setBackground(new java.awt.Color(204, 153, 0));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("ORDER NOW ");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 1190, 220, 60));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/medjas.png"))); // NOI18N
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 460, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("PRODUCT NAME : COLORED JEANS ");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(1057, 620, 240, -1));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("PRODUCT ID: 534211222");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 650, -1, -1));
        jPanel2.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 470, -1, -1));

        txtSeller2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller2.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller2.setText("SELLER NAME : JHANJHAN G TORREON");
        jPanel2.add(txtSeller2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/kops (2).png"))); // NOI18N
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 450, 240, 140));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("PRODUCT NAME : ELECTRONIC MOTOR ");
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 1090, -1, -1));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("PRODUCT ID: 23562112345");
        jPanel2.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 1120, -1, -1));

        txtSeller3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller3.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller3.setText("SELLER NAME : SAJOL LEFREY DAWN  ");
        jPanel2.add(txtSeller3, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 1150, -1, -1));

        jButton10.setBackground(new java.awt.Color(204, 153, 0));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("ORDER NOW ");
        jPanel2.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 720, 240, 60));

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/polo3.png"))); // NOI18N
        jPanel2.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 440, 180, 160));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("PRODUCT NAME : SUCKS ");
        jPanel2.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 620, -1, -1));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("PRODUCT ID: 211222");
        jPanel2.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 650, -1, -1));

        txtSeller4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller4.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller4.setText("SELLER NAME : ANNIEL VALLADOLID ");
        jPanel2.add(txtSeller4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 680, -1, -1));

        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/colored2.png"))); // NOI18N
        jPanel2.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 440, 190, 180));

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("PRODUCT NAME : SUCKS ");
        jPanel2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 620, -1, -1));

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("PRODUCT ID: 234211222");
        jPanel2.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 650, -1, -1));

        txtSeller5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller5.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller5.setText("SELLER NAME : ANNIEL VALLADOLID ");
        jPanel2.add(txtSeller5, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 680, -1, -1));

        jButton13.setBackground(new java.awt.Color(204, 153, 0));
        jButton13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton13.setForeground(new java.awt.Color(255, 255, 255));
        jButton13.setText("ORDER NOW ");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kopsBtnActinPerformedo(evt);
            }
        });
        jPanel2.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 720, 230, 60));

        jButton14.setBackground(new java.awt.Color(204, 153, 0));
        jButton14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("ORDER NOW ");
        jPanel2.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 720, 220, 60));

        btnAddToCart1.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart1.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart1.setText("ADD TO CART ");
        btnAddToCart1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart1Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 230, 60));

        btnAddToCart3.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart3.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart3.setText("ADD TO CART ");
        btnAddToCart3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart3Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 790, 230, 60));

        btnAddToCart4.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart4.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart4.setText("ADD TO CART ");
        btnAddToCart4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart4Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 790, 230, 60));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/helmet1.png"))); // NOI18N
        jPanel2.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 900, 180, 160));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("PRODUCT NAME : SUCKS ");
        jPanel2.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 620, -1, -1));

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("PRODUCT ID: 211222");
        jPanel2.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 650, -1, -1));

        txtSeller6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller6.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller6.setText("SELLER NAME : ANNIEL VALLADOLID ");
        jPanel2.add(txtSeller6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 680, -1, -1));

        jButton11.setBackground(new java.awt.Color(204, 153, 0));
        jButton11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton11.setForeground(new java.awt.Color(255, 255, 255));
        jButton11.setText("ORDER NOW ");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SUCKSBTNACTIONPERFORMED(evt);
            }
        });
        jPanel2.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 720, 220, 60));

        btnAddToCart5.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart5.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart5.setText("ADD TO CART ");
        btnAddToCart5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart5Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 790, 230, 60));

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/carbs2.png"))); // NOI18N
        jLabel37.setText("jLabel37");
        jPanel2.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 890, -1, -1));

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setText("PRODUCT NAME : HELMET ");
        jPanel2.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 1090, -1, -1));

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("PRODUCT ID: 22311222");
        jPanel2.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 1120, -1, -1));

        txtSeller7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller7.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller7.setText("SELLER NAME : SAJOL LEFREY DAWN  ");
        jPanel2.add(txtSeller7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1150, -1, -1));

        jButton12.setBackground(new java.awt.Color(204, 153, 0));
        jButton12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("ORDER NOW ");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 1190, 220, 60));

        btnAddToCart6.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart6.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart6.setText("ADD TO CART ");
        btnAddToCart6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart6Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 1260, 220, 60));

        jLabel40.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/chain1.png"))); // NOI18N
        jPanel2.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 890, -1, -1));

        jLabel41.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("PRODUCT NAME : CARBURATOR");
        jPanel2.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 1090, -1, -1));

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("PRODUCT ID: 562311222");
        jPanel2.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 1120, -1, -1));

        txtSeller8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller8.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller8.setText("SELLER NAME : SAJOL LEFREY DAWN  ");
        jPanel2.add(txtSeller8, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 1150, -1, -1));

        jButton15.setBackground(new java.awt.Color(204, 153, 0));
        jButton15.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setText("ORDER NOW ");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 1190, 230, 60));

        jLabel44.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/electronic.png"))); // NOI18N
        jLabel44.setText("jLabel44");
        jPanel2.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 900, -1, -1));

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("PRODUCT NAME : CHAIN OF MOTORCYCLE");
        jPanel2.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 1090, -1, -1));

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setText("PRODUCT ID: 23562");
        jPanel2.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 1120, -1, -1));

        txtSeller9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtSeller9.setForeground(new java.awt.Color(255, 255, 255));
        txtSeller9.setText("SELLER NAME : SAJOL LEFREY DAWN  ");
        jPanel2.add(txtSeller9, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 1150, -1, -1));

        jButton16.setBackground(new java.awt.Color(204, 153, 0));
        jButton16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton16.setForeground(new java.awt.Color(255, 255, 255));
        jButton16.setText("ORDER NOW ");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 1190, 220, 60));

        btnAddToCart9.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart9.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart9.setText("ADD TO CART ");
        btnAddToCart9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart9Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 1260, 220, 60));

        btnAddToCart10.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart10.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart10.setText("ADD TO CART ");
        btnAddToCart10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart10Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart10, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 1260, 220, 60));

        btnAddToCart11.setBackground(new java.awt.Color(51, 51, 255));
        btnAddToCart11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAddToCart11.setForeground(new java.awt.Color(255, 255, 255));
        btnAddToCart11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/CART4 (2).png"))); // NOI18N
        btnAddToCart11.setText("ADD TO CART ");
        btnAddToCart11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCart11Performed(evt);
            }
        });
        jPanel2.add(btnAddToCart11, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 1260, 220, 60));

        jScrollPane2.setViewportView(jPanel2);

        jScrollPane7.setViewportView(jScrollPane2);

        getContentPane().add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 1350, 1680));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddToCart11Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart11Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart11Performed

    private void btnAddToCart10Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart10Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart10Performed

    private void btnAddToCart9Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart9Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart9Performed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void btnAddToCart6Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart6Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart6Performed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void btnAddToCart5Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart5Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart5Performed

    private void SUCKSBTNACTIONPERFORMED(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SUCKSBTNACTIONPERFORMED
   suks suks = new suks("SUCKS", "211222", "ANNIEL VALLADOLID");
    suks.setVisible(true);
 
   
   
    }//GEN-LAST:event_SUCKSBTNACTIONPERFORMED

    private void btnAddToCart4Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart4Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart4Performed

    private void btnAddToCart3Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart3Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart3Performed

    private void btnAddToCart1Performed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCart1Performed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddToCart1Performed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void CapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CapActionPerformed
        Cap Cap = new Cap("Cap", "1150001","JHANJHAN G TORREON");
        Cap.setVisible(true);
    }//GEN-LAST:event_CapActionPerformed

    private void SapatosPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SapatosPerformed
        sapatos sapatos = new sapatos("Shoes", "1160001","JHAN JHAN G TORREON");
        sapatos.setVisible(true);
    }//GEN-LAST:event_SapatosPerformed

    private void jeansActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jeansActionPerformed
        ORDER1 order1 = new ORDER1("JEANS", "1140001", "JHANJHAN G TORREON");
        order1.setVisible(true);
    }//GEN-LAST:event_jeansActionPerformed

    private void btnAddToCartPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCartPerformed
        cartCount++;

        // 1. FLYING NUMBER
        JLabel flyingLabel = new JLabel("1", SwingConstants.CENTER);
        flyingLabel.setOpaque(true);
        flyingLabel.setBackground(new Color(0, 0, 0));
        flyingLabel.setForeground(Color.WHITE);
        flyingLabel.setFont(new Font("Arial", Font.BOLD, 34));
        flyingLabel.setSize(28, 28);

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

    private void OrderButtonPerformanced(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OrderButtonPerformanced

        order form = new order(
            "T-SHIRT",
            "1150001",
            "JHAN JHAN G TORREON"
        );

        form.setLocationRelativeTo(null);
        form.setVisible(true);
    }//GEN-LAST:event_OrderButtonPerformanced

    private void kopsBtnActinPerformedo(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kopsBtnActinPerformedo
         whites whites = new whites("WHITE SHOES", "212222", "ANNIEL VALLADOLID");
         whites.setVisible(true);
         

    }//GEN-LAST:event_kopsBtnActinPerformedo
             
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
    private javax.swing.JButton btnAddToCart1;
    private javax.swing.JButton btnAddToCart10;
    private javax.swing.JButton btnAddToCart11;
    private javax.swing.JButton btnAddToCart3;
    private javax.swing.JButton btnAddToCart4;
    private javax.swing.JButton btnAddToCart5;
    private javax.swing.JButton btnAddToCart6;
    private javax.swing.JButton btnAddToCart9;
    private javax.swing.JLabel flyingLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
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
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JLabel jeansTxt;
    private javax.swing.JLabel txtJeans;
    private javax.swing.JLabel txtProduct;
    private javax.swing.JLabel txtProduct1;
    private javax.swing.JLabel txtSeller1;
    private javax.swing.JLabel txtSeller2;
    private javax.swing.JLabel txtSeller3;
    private javax.swing.JLabel txtSeller4;
    private javax.swing.JLabel txtSeller5;
    private javax.swing.JLabel txtSeller6;
    private javax.swing.JLabel txtSeller7;
    private javax.swing.JLabel txtSeller8;
    private javax.swing.JLabel txtSeller9;
    // End of variables declaration//GEN-END:variables
}
