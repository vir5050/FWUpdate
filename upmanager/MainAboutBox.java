/*     */ package upmanager;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.LayoutStyle;
/*     */ import org.jdesktop.application.Application;
/*     */ import org.jdesktop.application.ApplicationActionMap;
/*     */ import org.jdesktop.application.ResourceMap;
/*     */ 
/*     */ public class MainAboutBox extends JDialog {
/*     */   public MainAboutBox(Frame parent) {
/*  12 */     super(parent);
/*  13 */     initComponents();
/*  14 */     getRootPane().setDefaultButton(this.closeButton);
/*     */   } private JButton closeButton;
/*     */   @Action
/*     */   public void closeAboutBox() {
/*  18 */     dispose();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initComponents() {
/*  29 */     this.closeButton = new JButton();
/*  30 */     JLabel appTitleLabel = new JLabel();
/*  31 */     JLabel versionLabel = new JLabel();
/*  32 */     JLabel appVersionLabel = new JLabel();
/*  33 */     JLabel vendorLabel = new JLabel();
/*  34 */     JLabel appVendorLabel = new JLabel();
/*  35 */     JLabel homepageLabel = new JLabel();
/*  36 */     JLabel appHomepageLabel = new JLabel();
/*  37 */     JLabel appDescLabel = new JLabel();
/*  38 */     JLabel imageLabel = new JLabel();
/*     */     
/*  40 */     setDefaultCloseOperation(2);
/*  41 */     ResourceMap resourceMap = ((Main)Application.getInstance(Main.class)).getContext().getResourceMap(MainAboutBox.class);
/*  42 */     setTitle(resourceMap.getString("title", new Object[0]));
/*  43 */     setModal(true);
/*  44 */     setName("aboutBox");
/*  45 */     setResizable(false);
/*     */     
/*  47 */     ApplicationActionMap applicationActionMap = ((Main)Application.getInstance(Main.class)).getContext().getActionMap(MainAboutBox.class, this);
/*  48 */     this.closeButton.setAction(applicationActionMap.get("closeAboutBox"));
/*  49 */     this.closeButton.setText(resourceMap.getString("closeButton.text", new Object[0]));
/*  50 */     this.closeButton.setName("closeButton");
/*     */     
/*  52 */     appTitleLabel.setFont(appTitleLabel.getFont().deriveFont(appTitleLabel.getFont().getStyle() | 0x1, (appTitleLabel.getFont().getSize() + 4)));
/*  53 */     appTitleLabel.setText(resourceMap.getString("Application.title", new Object[0]));
/*  54 */     appTitleLabel.setName("appTitleLabel");
/*     */     
/*  56 */     versionLabel.setFont(versionLabel.getFont().deriveFont(versionLabel.getFont().getStyle() | 0x1));
/*  57 */     versionLabel.setText(resourceMap.getString("versionLabel.text", new Object[0]));
/*  58 */     versionLabel.setName("versionLabel");
/*     */     
/*  60 */     appVersionLabel.setText(resourceMap.getString("Application.version", new Object[0]));
/*  61 */     appVersionLabel.setName("appVersionLabel");
/*     */     
/*  63 */     vendorLabel.setFont(vendorLabel.getFont().deriveFont(vendorLabel.getFont().getStyle() | 0x1));
/*  64 */     vendorLabel.setText(resourceMap.getString("vendorLabel.text", new Object[0]));
/*  65 */     vendorLabel.setName("vendorLabel");
/*     */     
/*  67 */     appVendorLabel.setText(resourceMap.getString("Application.vendor", new Object[0]));
/*  68 */     appVendorLabel.setName("appVendorLabel");
/*     */     
/*  70 */     homepageLabel.setFont(homepageLabel.getFont().deriveFont(homepageLabel.getFont().getStyle() | 0x1));
/*  71 */     homepageLabel.setText(resourceMap.getString("homepageLabel.text", new Object[0]));
/*  72 */     homepageLabel.setName("homepageLabel");
/*     */     
/*  74 */     appHomepageLabel.setText(resourceMap.getString("Application.homepage", new Object[0]));
/*  75 */     appHomepageLabel.setName("appHomepageLabel");
/*     */     
/*  77 */     appDescLabel.setText(resourceMap.getString("appDescLabel.text", new Object[0]));
/*  78 */     appDescLabel.setName("appDescLabel");
/*     */     
/*  80 */     imageLabel.setIcon(resourceMap.getIcon("imageLabel.icon"));
/*  81 */     imageLabel.setName("imageLabel");
/*     */     
/*  83 */     GroupLayout layout = new GroupLayout(getContentPane());
/*  84 */     getContentPane().setLayout(layout);
/*  85 */     layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(imageLabel).addGap(18, 18, 18).addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, layout.createSequentialGroup().addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(versionLabel).addComponent(vendorLabel).addComponent(homepageLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(appVersionLabel).addComponent(appVendorLabel).addComponent(appHomepageLabel))).addComponent(appTitleLabel, GroupLayout.Alignment.LEADING).addComponent(appDescLabel, GroupLayout.Alignment.LEADING, -1, 266, 32767).addComponent(this.closeButton)).addContainerGap()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(imageLabel, -2, -1, 32767).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(appTitleLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(appDescLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(versionLabel).addComponent(appVersionLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(vendorLabel).addComponent(appVendorLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(homepageLabel).addComponent(appHomepageLabel)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 19, 32767).addComponent(this.closeButton).addContainerGap()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     pack();
/*     */   }
/*     */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\MainAboutBox.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */