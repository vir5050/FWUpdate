/*      */ package upmanager;
/*      */ import java.awt.Color;
/*      */ import java.awt.Dimension;
/*      */ import java.awt.event.ActionEvent;
/*      */ import java.awt.event.ActionListener;
/*      */ import java.beans.PropertyChangeEvent;
/*      */ import java.beans.PropertyChangeListener;
/*      */ import java.io.File;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.FileOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.util.ArrayList;
/*      */ import javax.swing.GroupLayout;
/*      */ import javax.swing.Icon;
/*      */ import javax.swing.JButton;
/*      */ import javax.swing.JFileChooser;
/*      */ import javax.swing.JFrame;
/*      */ import javax.swing.JLabel;
/*      */ import javax.swing.JMenu;
/*      */ import javax.swing.JMenuBar;
/*      */ import javax.swing.JMenuItem;
/*      */ import javax.swing.JPanel;
/*      */ import javax.swing.JProgressBar;
/*      */ import javax.swing.JScrollPane;
/*      */ import javax.swing.JSeparator;
/*      */ import javax.swing.JTabbedPane;
/*      */ import javax.swing.JTable;
/*      */ import javax.swing.JTextField;
/*      */ import javax.swing.JToggleButton;
/*      */ import javax.swing.LayoutStyle;
/*      */ import javax.swing.Timer;
/*      */ import javax.swing.UIManager;
/*      */ import javax.swing.table.DefaultTableModel;
/*      */ import org.jdesktop.application.Action;
/*      */ import org.jdesktop.application.Application;
/*      */ import org.jdesktop.application.ApplicationActionMap;
/*      */ import org.jdesktop.application.ResourceMap;
/*      */ import org.jdesktop.application.TaskMonitor;
/*      */ import upmanager.keygen.KeyGen;
/*      */ import upmanager.listgen.FullListGen;
/*      */ import upmanager.listgen.FullListGen2;
/*      */ import upmanager.listgen.PatchListGen;
/*      */ 
/*      */ public class MainView extends FrameView {
/*      */   public class MyComponents {
/*      */     public final Timer messageTimer;
/*   49 */     public int busyIconIndex = 0; public final Timer busyIconTimer; public final Icon idleIcon; public final Icon[] busyIcons; public JProgressBar progressBar; public JLabel statusAnimationLabel;
/*      */     public JLabel statusMessageLabel;
/*      */     
/*      */     public MyComponents(Timer message, Timer icon, Icon idle, Icon[] busy, JProgressBar progress, JLabel alabel, JLabel mlabel, int index) {
/*   53 */       this.messageTimer = message;
/*   54 */       this.busyIconTimer = icon;
/*   55 */       this.idleIcon = idle;
/*   56 */       this.busyIcons = busy;
/*   57 */       this.progressBar = progress;
/*   58 */       this.statusAnimationLabel = alabel;
/*   59 */       this.statusMessageLabel = mlabel;
/*   60 */       this.busyIconIndex = index;
/*      */     }
/*      */   }
/*      */   
/*   64 */   public MyComponents mc = null; private ArrayList<String> temp; private String parent; private JPanel FullTabPanel; private JPanel FullTabPanel2; private JButton GenKeyButton; private JButton GenListButton; private JButton GenListButton1; private JButton GenListButton2; private JPanel MainPanel; private JScrollPane MainScroll;
/*      */   private JScrollPane MainScroll1;
/*      */   
/*      */   public MainView(SingleFrameApplication app) {
/*   68 */     super((Application)app);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  470 */     this.temp = new ArrayList<String>();
/*  471 */     this.parent = "";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1185 */     this.busyIcons = new Icon[15];
/* 1186 */     this.busyIconIndex = 0;
/*      */     initComponents();
/*      */     ResourceMap resourceMap = getResourceMap();
/*      */     int messageTimeout = resourceMap.getInteger("StatusBar.messageTimeout").intValue();
/*      */     this.messageTimer = new Timer(messageTimeout, new ActionListener() {
/*      */           public void actionPerformed(ActionEvent e) {
/*      */             MainView.this.statusMessageLabel.setText("");
/*      */           }
/*      */         });
/*      */     this.messageTimer.setRepeats(false);
/*      */     int busyAnimationRate = resourceMap.getInteger("StatusBar.busyAnimationRate").intValue();
/*      */     for (int i = 0; i < this.busyIcons.length; i++)
/*      */       this.busyIcons[i] = resourceMap.getIcon("StatusBar.busyIcons[" + i + "]"); 
/*      */     this.busyIconTimer = new Timer(busyAnimationRate, new ActionListener() {
/*      */           public void actionPerformed(ActionEvent e) {
/*      */             MainView.this.busyIconIndex = (MainView.this.busyIconIndex + 1) % MainView.this.busyIcons.length;
/*      */             MainView.this.statusAnimationLabel.setIcon(MainView.this.busyIcons[MainView.this.busyIconIndex]);
/*      */             MainView.this.checkParams();
/*      */           }
/*      */         });
/*      */     this.idleIcon = resourceMap.getIcon("StatusBar.idleIcon");
/*      */     this.statusAnimationLabel.setIcon(this.idleIcon);
/*      */     this.progressBar.setVisible(false);
/*      */     TaskMonitor taskMonitor = new TaskMonitor(getApplication().getContext());
/*      */     taskMonitor.addPropertyChangeListener(new PropertyChangeListener() {
/*      */           public void propertyChange(PropertyChangeEvent evt) {
/*      */             String propertyName = evt.getPropertyName();
/*      */             if ("started".equals(propertyName)) {
/*      */               if (!MainView.this.busyIconTimer.isRunning()) {
/*      */                 MainView.this.statusAnimationLabel.setIcon(MainView.this.busyIcons[0]);
/*      */                 MainView.this.busyIconIndex = 0;
/*      */                 MainView.this.busyIconTimer.start();
/*      */               } 
/*      */               MainView.this.progressBar.setVisible(true);
/*      */               MainView.this.progressBar.setIndeterminate(true);
/*      */             } else if ("done".equals(propertyName)) {
/*      */               MainView.this.busyIconTimer.stop();
/*      */               MainView.this.statusAnimationLabel.setIcon(MainView.this.idleIcon);
/*      */               MainView.this.progressBar.setVisible(false);
/*      */               MainView.this.progressBar.setValue(0);
/*      */             } else if ("message".equals(propertyName)) {
/*      */               String text = (String)evt.getNewValue();
/*      */               MainView.this.statusMessageLabel.setText((text == null) ? "" : text);
/*      */               MainView.this.messageTimer.restart();
/*      */             } else if ("progress".equals(propertyName)) {
/*      */               int value = ((Integer)evt.getNewValue()).intValue();
/*      */               MainView.this.progressBar.setVisible(true);
/*      */               MainView.this.progressBar.setIndeterminate(false);
/*      */               MainView.this.progressBar.setValue(value);
/*      */             } 
/*      */           }
/*      */         });
/*      */     getFrame().setMinimumSize(new Dimension(730, 570));
/*      */     this.mc = new MyComponents(this.messageTimer, this.busyIconTimer, this.idleIcon, this.busyIcons, this.progressBar, this.statusAnimationLabel, this.statusMessageLabel, this.busyIconIndex);
/*      */     UIManager.put("FileChooser.openButtonText", "Открыть");
/*      */     UIManager.put("FileChooser.openButtonToolTipText", "Открыть выделенный файл");
/*      */     UIManager.put("FileChooser.saveButtonText", "Сохранить");
/*      */     UIManager.put("FileChooser.saveButtonToolTipText", "Сохранить в выделенный файл");
/*      */     UIManager.put("FileChooser.cancelButtonText", "Отмена");
/*      */     UIManager.put("FileChooser.cancelButtonToolTipText", "Отменить выбор файла");
/*      */     UIManager.put("FileChooser.updateButtonText", "Обновить");
/*      */     UIManager.put("FileChooser.updateButtonToolTipText", "Обновить");
/*      */     UIManager.put("FileChooser.directoryOpenButtonText", "Открыть");
/*      */     UIManager.put("FileChooser.directoryOpenButtonToolTipText", "Открыть выделенную папку");
/*      */     UIManager.put("FileChooser.helpButtonText", "Помощь");
/*      */     UIManager.put("FileChooser.helpButtonToolTipText", "Помощь");
/*      */     UIManager.put("FileChooser.filesOfTypeLabelText", "Тип файла");
/*      */     UIManager.put("FileChooser.openDialogTitleText", "Открыть");
/*      */     UIManager.put("FileChooser.saveDialogTitleText", "Сохранить");
/*      */     UIManager.put("FileChooser.lookInLabelText", "Папка:");
/*      */     UIManager.put("FileChooser.saveInLabelText", "Папка:");
/*      */     UIManager.put("FileChooser.upFolderToolTipText", "Вверх на один уровень");
/*      */     UIManager.put("FileChooser.homeFolderToolTipText", "Рабочий стол");
/*      */     UIManager.put("FileChooser.newFolderToolTipText", "Создание новой папки");
/*      */     UIManager.put("FileChooser.listViewButtonToolTipText", "Список");
/*      */     UIManager.put("FileChooser.detailsViewButtonToolTipText", "Таблица");
/*      */     UIManager.put("FileChooser.fileNameHeaderText", "Имя");
/*      */     UIManager.put("FileChooser.fileSizeHeaderText", "Размер");
/*      */     UIManager.put("FileChooser.fileTypeHeaderText", "Тип");
/*      */     UIManager.put("FileChooser.fileDateHeaderText", "Дата модификации");
/*      */     UIManager.put("FileChooser.fileAttrHeaderText", "Аттрибуты");
/*      */     UIManager.put("FileChooser.fileNameLabelText", "Имя файла:");
/*      */     UIManager.put("FileChooser.newFolderErrorText", "Ошибка при создании новой папки");
/*      */     UIManager.put("FileChooser.acceptAllFileFilterText", "Все файлы");
/*      */     UIManager.put("OptionPane.yesButtonText", "Да");
/*      */     UIManager.put("OptionPane.noButtonText", "Нет");
/*      */     UIManager.put("OptionPane.cancelButtonText", "Отмена");
/*      */     UIManager.put("ProgressMonitor.progressText", "Пожалуйста подождите...");
/*      */     this.GenListButton.setEnabled(false);
/*      */     this.GenListButton2.setEnabled(false);
/*      */     checkParams();
/*      */   }
/*      */   
/*      */   private JTabbedPane MainTab;
/*      */   private JTable MainTable;
/*      */   private JTable MainTable1;
/*      */   private JButton OpenButton;
/*      */   private JButton OpenButton1;
/*      */   private JButton OpenButton2;
/*      */   private JPanel Panel;
/*      */   private JToggleButton PatchButton;
/*      */   private JScrollPane PatchScroll;
/*      */   private JPanel PatchTabPanel;
/*      */   private JTable PatchTable;
/*      */   private JLabel VersionLabel;
/*      */   private JLabel VersionLabel1;
/*      */   private JTextField VersionText;
/*      */   private JTextField VersionText1;
/*      */   private JLabel fullLabel;
/*      */   private JTextField fullText;
/*      */   private JMenuBar menuBar;
/*      */   private JLabel patchLabel;
/*      */   private JTextField patchText;
/*      */   private JLabel privLabel;
/*      */   private JTextField privText;
/*      */   private JProgressBar progressBar;
/*      */   private JLabel pubLabel;
/*      */   private JTextField pubText;
/*      */   private JLabel statusAnimationLabel;
/*      */   private JLabel statusMessageLabel;
/*      */   private JPanel statusPanel;
/*      */   private final Timer messageTimer;
/*      */   private final Timer busyIconTimer;
/*      */   private final Icon idleIcon;
/*      */   private final Icon[] busyIcons;
/*      */   private int busyIconIndex;
/*      */   private JDialog aboutBox;
/*      */   
/*      */   public void startup() {
/*      */     this.MainTab.setSelectedIndex(0);
/*      */   }
/*      */   
/*      */   private void checkParams() {
/*      */     Color green = new Color(47, 200, 47);
/*      */     boolean priv = false;
/*      */     boolean pub = false;
/*      */     if ((new File("./keys/priv_key.txt")).exists()) {
/*      */       this.privText.setText("Присутствует");
/*      */       this.privText.setForeground(green);
/*      */       priv = true;
/*      */     } else {
/*      */       this.privText.setText("Отсуствует");
/*      */       this.privText.setForeground(Color.red);
/*      */     } 
/*      */     if ((new File("./keys/pub_key.txt")).exists()) {
/*      */       this.pubText.setText("Присутствует");
/*      */       this.pubText.setForeground(green);
/*      */       pub = true;
/*      */     } else {
/*      */       this.pubText.setText("Отсуствует");
/*      */       this.pubText.setForeground(Color.red);
/*      */     } 
/*      */     if ((new File("./lists/patchfiles.md5")).exists()) {
/*      */       this.fullText.setText("Присутствует");
/*      */       this.fullText.setForeground(green);
/*      */     } else {
/*      */       this.fullText.setText("Отсуствует");
/*      */       this.fullText.setForeground(Color.red);
/*      */     } 
/*      */     if ((new File("./lists/")).exists()) {
/*      */       int len = ((new File("./lists")).listFiles((FileFilter)new MyFileFilter())).length;
/*      */       if (len > 0) {
/*      */         this.patchText.setText(String.valueOf(len));
/*      */         this.patchText.setForeground(green);
/*      */       } else {
/*      */         this.patchText.setText("Отсуствуют");
/*      */         this.patchText.setForeground(Color.red);
/*      */       } 
/*      */     } else {
/*      */       this.patchText.setText("Отсуствуют");
/*      */       this.patchText.setForeground(Color.red);
/*      */     } 
/*      */     this.PatchButton.setEnabled((pub && priv));
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void showAboutBox() {
/*      */     if (this.aboutBox == null) {
/*      */       JFrame mainFrame = Main.getApplication().getMainFrame();
/*      */       this.aboutBox = new MainAboutBox(mainFrame);
/*      */       this.aboutBox.setLocationRelativeTo(mainFrame);
/*      */     } 
/*      */     Main.getApplication().show(this.aboutBox);
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void genKeys() {
/*      */     try {
/*      */       KeyGen kg = new KeyGen();
/*      */       (new File("./keys")).mkdir();
/*      */       File pub = new File("./keys/pub_key.txt");
/*      */       File priv = new File("./keys/priv_key.txt");
/*      */       pub.createNewFile();
/*      */       priv.createNewFile();
/*      */       OutputStream fos = new FileOutputStream(pub);
/*      */       fos.write(kg.getPublicKey());
/*      */       fos.flush();
/*      */       fos.close();
/*      */       fos = new FileOutputStream(priv);
/*      */       fos.write(kg.getPrivateKey());
/*      */       fos.flush();
/*      */       fos.close();
/*      */       checkParams();
/*      */       boolean button = true;
/*      */       if (this.temp.isEmpty())
/*      */         button = false; 
/*      */       this.GenListButton.setEnabled(button);
/*      */       this.GenListButton2.setEnabled(button);
/*      */       this.PatchButton.setEnabled(true);
/*      */     } catch (IOException ex) {
/*      */       Logger.getLogger(MainView.class.getName()).log(Level.SEVERE, (String)null, ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private class OpenFolder extends Thread {
/*      */     String parent = "";
/*      */     
/*      */     public OpenFolder(String p) {
/*      */       this.parent = p;
/*      */     }
/*      */     
/*      */     public void run() {
/*      */       MainView.this.statusMessageLabel.setText("Идет загрузка...");
/*      */       DefaultTableModel model = (DefaultTableModel)MainView.this.MainTable.getModel();
/*      */       model.getDataVector().clear();
/*      */       MainView.this.temp.clear();
/*      */       if (!MainView.this.busyIconTimer.isRunning()) {
/*      */         MainView.this.statusAnimationLabel.setIcon(MainView.this.busyIcons[0]);
/*      */         MainView.this.busyIconIndex = 0;
/*      */         MainView.this.busyIconTimer.start();
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(true);
/*      */       MainView.this.progressBar.setIndeterminate(true);
/*      */       MainView.this.parsedir(this.parent);
/*      */       MainView.this.progressBar.setIndeterminate(false);
/*      */       MainView.this.progressBar.setMaximum(MainView.this.temp.size());
/*      */       int v = 1;
/*      */       for (String s : MainView.this.temp) {
/*      */         MainView.this.progressBar.setValue(v);
/*      */         v++;
/*      */         model.addRow(new Object[] { s });
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(false);
/*      */       MainView.this.busyIconTimer.stop();
/*      */       MainView.this.statusAnimationLabel.setIcon(MainView.this.idleIcon);
/*      */       MainView.this.statusMessageLabel.setText("Загрузка завершена");
/*      */       boolean button = true;
/*      */       if (!(new File("./keys/priv_key.txt")).exists())
/*      */         button = false; 
/*      */       if (MainView.this.temp.isEmpty())
/*      */         button = false; 
/*      */       MainView.this.GenListButton.setEnabled(button);
/*      */     }
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void openFolder() {
/*      */     JFileChooser fc = new JFileChooser();
/*      */     fc.setCurrentDirectory(new File("."));
/*      */     fc.setFileSelectionMode(1);
/*      */     int ret = fc.showOpenDialog(getComponent());
/*      */     if (ret == 0) {
/*      */       this.parent = fc.getSelectedFile().getPath();
/*      */       OpenFolder of = new OpenFolder(this.parent);
/*      */       of.start();
/*      */     } 
/*      */     this.messageTimer.restart();
/*      */   }
/*      */   
/*      */   private class OpenFolder2 extends Thread {
/*      */     String parent = "";
/*      */     
/*      */     public OpenFolder2(String p) {
/*      */       this.parent = p;
/*      */     }
/*      */     
/*      */     public void run() {
/*      */       MainView.this.statusMessageLabel.setText("Идет загрузка...");
/*      */       DefaultTableModel model = (DefaultTableModel)MainView.this.MainTable1.getModel();
/*      */       model.getDataVector().clear();
/*      */       MainView.this.temp.clear();
/*      */       if (!MainView.this.busyIconTimer.isRunning()) {
/*      */         MainView.this.statusAnimationLabel.setIcon(MainView.this.busyIcons[0]);
/*      */         MainView.this.busyIconIndex = 0;
/*      */         MainView.this.busyIconTimer.start();
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(true);
/*      */       MainView.this.progressBar.setIndeterminate(true);
/*      */       MainView.this.parsedir(this.parent);
/*      */       MainView.this.progressBar.setIndeterminate(false);
/*      */       MainView.this.progressBar.setMaximum(MainView.this.temp.size());
/*      */       int v = 1;
/*      */       for (String s : MainView.this.temp) {
/*      */         MainView.this.progressBar.setValue(v);
/*      */         v++;
/*      */         model.addRow(new Object[] { s });
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(false);
/*      */       MainView.this.busyIconTimer.stop();
/*      */       MainView.this.statusAnimationLabel.setIcon(MainView.this.idleIcon);
/*      */       MainView.this.statusMessageLabel.setText("Загрузка завершена");
/*      */       boolean button = true;
/*      */       if (!(new File("./keys/priv_key.txt")).exists())
/*      */         button = false; 
/*      */       if (MainView.this.temp.isEmpty())
/*      */         button = false; 
/*      */       MainView.this.GenListButton1.setEnabled(button);
/*      */     }
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void openFolder2() {
/*      */     JFileChooser fc = new JFileChooser();
/*      */     fc.setCurrentDirectory(new File("."));
/*      */     fc.setFileSelectionMode(1);
/*      */     int ret = fc.showOpenDialog(getComponent());
/*      */     if (ret == 0) {
/*      */       this.parent = fc.getSelectedFile().getPath();
/*      */       OpenFolder2 of = new OpenFolder2(this.parent);
/*      */       of.start();
/*      */     } 
/*      */     this.messageTimer.restart();
/*      */   }
/*      */   
/*      */   private class OpenPatchFolder extends Thread {
/*      */     String parent = "";
/*      */     
/*      */     public OpenPatchFolder(String p) {
/*      */       this.parent = p;
/*      */     }
/*      */     
/*      */     public void run() {
/*      */       MainView.this.statusMessageLabel.setText("Идет загрузка...");
/*      */       DefaultTableModel model = (DefaultTableModel)MainView.this.PatchTable.getModel();
/*      */       model.getDataVector().clear();
/*      */       MainView.this.temp.clear();
/*      */       if (!MainView.this.busyIconTimer.isRunning()) {
/*      */         MainView.this.statusAnimationLabel.setIcon(MainView.this.busyIcons[0]);
/*      */         MainView.this.busyIconIndex = 0;
/*      */         MainView.this.busyIconTimer.start();
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(true);
/*      */       MainView.this.progressBar.setIndeterminate(true);
/*      */       MainView.this.parsedir(this.parent);
/*      */       MainView.this.progressBar.setIndeterminate(false);
/*      */       MainView.this.progressBar.setMaximum(MainView.this.temp.size());
/*      */       int v = 1;
/*      */       for (String s : MainView.this.temp) {
/*      */         MainView.this.progressBar.setValue(v);
/*      */         v++;
/*      */         model.addRow(new Object[] { s });
/*      */       } 
/*      */       MainView.this.progressBar.setVisible(false);
/*      */       MainView.this.busyIconTimer.stop();
/*      */       MainView.this.statusAnimationLabel.setIcon(MainView.this.idleIcon);
/*      */       MainView.this.statusMessageLabel.setText("Загрузка завершена");
/*      */       boolean button = true;
/*      */       if (!(new File("./keys/priv_key.txt")).exists())
/*      */         button = false; 
/*      */       if (MainView.this.temp.isEmpty())
/*      */         button = false; 
/*      */       MainView.this.GenListButton2.setEnabled(button);
/*      */     }
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void openPatchFolder() {
/*      */     JFileChooser fc = new JFileChooser();
/*      */     fc.setCurrentDirectory(new File("."));
/*      */     fc.setFileSelectionMode(1);
/*      */     int ret = fc.showOpenDialog(getComponent());
/*      */     if (ret == 0) {
/*      */       this.parent = fc.getSelectedFile().getPath();
/*      */       OpenPatchFolder opf = new OpenPatchFolder(this.parent);
/*      */       opf.start();
/*      */     } 
/*      */     this.messageTimer.restart();
/*      */   }
/*      */   
/*      */   public void parsedir(String dir) {
/*      */     try {
/*      */       for (File f : (new File(dir)).listFiles()) {
/*      */         if (f.isDirectory()) {
/*      */           String res = f.getName();
/*      */           res = f.getParent() + "/" + res;
/*      */           parsedir(res);
/*      */         } else {
/*      */           String res = f.getName();
/*      */           res = f.getParent().replace(this.parent, "").replace("\\", "/") + "/" + res;
/*      */           this.temp.add(res);
/*      */         } 
/*      */       } 
/*      */     } catch (Exception e) {
/*      */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void GenFullList() {
/*      */     (new File("./lists")).mkdir();
/*      */     String ver = this.VersionText.getText().isEmpty() ? "0.1.0" : this.VersionText.getText();
/*      */     FullListGen flg = new FullListGen(this.parent, ver, this.mc, this.temp.size());
/*      */     this.messageTimer.stop();
/*      */     flg.start();
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void GenFullList2() {
/*      */     (new File("./lists")).mkdir();
/*      */     String ver = this.VersionText1.getText().isEmpty() ? "0.1.0" : this.VersionText1.getText();
/*      */     FullListGen2 flg = new FullListGen2(this.parent, ver, this.mc, this.temp.size());
/*      */     this.messageTimer.stop();
/*      */     flg.start();
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void GenPatchList() {
/*      */     (new File("./lists")).mkdir();
/*      */     PatchListGen plg = new PatchListGen(this.parent, this.mc, this.temp.size());
/*      */     this.messageTimer.stop();
/*      */     plg.start();
/*      */   }
/*      */   
/*      */   private class ExeFileFilter extends FileFilter {
/*      */     private ExeFileFilter() {}
/*      */     
/*      */     public boolean accept(File f) {
/*      */       if (f.isDirectory())
/*      */         return true; 
/*      */       String name = f.getName().toLowerCase();
/*      */       return name.endsWith(".exe");
/*      */     }
/*      */     
/*      */     public String getDescription() {
/*      */       return "Запускаемые файлы (*.exe)";
/*      */     }
/*      */   }
/*      */   
/*      */   @Action
/*      */   public void patchFile() {
/*      */     JFileChooser fc = new JFileChooser();
/*      */     fc.setCurrentDirectory(new File("."));
/*      */     fc.setFileSelectionMode(0);
/*      */     fc.setFileFilter(new ExeFileFilter());
/*      */     int ret = fc.showOpenDialog(getComponent());
/*      */     if (ret == 0) {
/*      */       InputStream fis = null;
/*      */       try {
/*      */         File f = fc.getSelectedFile();
/*      */         File nf = new File(f.getPath());
/*      */         fis = new FileInputStream(f);
/*      */         byte[] buffer = new byte[(int)f.length()];
/*      */         fis.read(buffer);
/*      */         fis.close();
/*      */         FileInputStream keyfis = new FileInputStream(new File("./keys/pub_key.txt"));
/*      */         byte[] pub = new byte[keyfis.available()];
/*      */         keyfis.read(pub);
/*      */         keyfis.close();
/*      */         pub = (new String(pub)).replace("\n", "").getBytes();
/*      */         int temp2 = indexOf(buffer, "-----BEGIN PUBLIC KEY-----".getBytes());
/*      */         if (temp2 == -1)
/*      */           return; 
/*      */         StringBuilder content = new StringBuilder();
/*      */         content.append(new String(pub, 0, 64));
/*      */         content.append("\n");
/*      */         content.append(new String(pub, 64, 64));
/*      */         content.append("\n");
/*      */         content.append(new String(pub, 128, 64));
/*      */         content.append("\n");
/*      */         content.append(new String(pub, 192, 24));
/*      */         int i2 = 0;
/*      */         byte[] key = content.toString().getBytes();
/*      */         for (int i = temp2 + 27; i < temp2 + 27 + 219; i++) {
/*      */           buffer[i] = key[i2];
/*      */           i2++;
/*      */         } 
/*      */         f.renameTo(new File(f.getPath() + ".bak"));
/*      */         OutputStream fos = new FileOutputStream(nf);
/*      */         fos.write(buffer);
/*      */         fos.flush();
/*      */         fos.close();
/*      */       } catch (Exception ex) {
/*      */         ex.printStackTrace();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private int indexOf(byte[] data, byte[] pattern) {
/*      */     int[] failure = computeFailure(pattern);
/*      */     int j = 0;
/*      */     if (data.length == 0)
/*      */       return -1; 
/*      */     for (int i = 0; i < data.length; i++) {
/*      */       while (j > 0 && pattern[j] != data[i])
/*      */         j = failure[j - 1]; 
/*      */       if (pattern[j] == data[i])
/*      */         j++; 
/*      */       if (j == pattern.length)
/*      */         return i - pattern.length + 1; 
/*      */     } 
/*      */     return -1;
/*      */   }
/*      */   
/*      */   private int[] computeFailure(byte[] pattern) {
/*      */     int[] failure = new int[pattern.length];
/*      */     int j = 0;
/*      */     for (int i = 1; i < pattern.length; i++) {
/*      */       while (j > 0 && pattern[j] != pattern[i])
/*      */         j = failure[j - 1]; 
/*      */       if (pattern[j] == pattern[i])
/*      */         j++; 
/*      */       failure[i] = j;
/*      */     } 
/*      */     return failure;
/*      */   }
/*      */   
/*      */   private void initComponents() {
/*      */     this.Panel = new JPanel();
/*      */     this.MainTab = new JTabbedPane();
/*      */     this.MainPanel = new JPanel();
/*      */     this.GenKeyButton = new JButton();
/*      */     this.PatchButton = new JToggleButton();
/*      */     this.privLabel = new JLabel();
/*      */     this.pubLabel = new JLabel();
/*      */     this.privText = new JTextField();
/*      */     this.pubText = new JTextField();
/*      */     this.fullLabel = new JLabel();
/*      */     this.fullText = new JTextField();
/*      */     this.patchLabel = new JLabel();
/*      */     this.patchText = new JTextField();
/*      */     this.FullTabPanel = new JPanel();
/*      */     this.OpenButton = new JButton();
/*      */     this.MainScroll = new JScrollPane();
/*      */     this.MainTable = new JTable();
/*      */     this.GenListButton = new JButton();
/*      */     this.VersionText = new JTextField();
/*      */     this.VersionLabel = new JLabel();
/*      */     this.FullTabPanel2 = new JPanel();
/*      */     this.OpenButton1 = new JButton();
/*      */     this.MainScroll1 = new JScrollPane();
/*      */     this.MainTable1 = new JTable();
/*      */     this.GenListButton1 = new JButton();
/*      */     this.VersionText1 = new JTextField();
/*      */     this.VersionLabel1 = new JLabel();
/*      */     this.PatchTabPanel = new JPanel();
/*      */     this.OpenButton2 = new JButton();
/*      */     this.PatchScroll = new JScrollPane();
/*      */     this.PatchTable = new JTable();
/*      */     this.GenListButton2 = new JButton();
/*      */     this.menuBar = new JMenuBar();
/*      */     JMenu fileMenu = new JMenu();
/*      */     JMenuItem exitMenuItem = new JMenuItem();
/*      */     JMenu helpMenu = new JMenu();
/*      */     JMenuItem aboutMenuItem = new JMenuItem();
/*      */     this.statusPanel = new JPanel();
/*      */     JSeparator statusPanelSeparator = new JSeparator();
/*      */     this.statusMessageLabel = new JLabel();
/*      */     this.statusAnimationLabel = new JLabel();
/*      */     this.progressBar = new JProgressBar();
/*      */     this.Panel.setName("Panel");
/*      */     this.MainTab.setTabLayoutPolicy(1);
/*      */     this.MainTab.setName("MainTab");
/*      */     this.MainPanel.setMinimumSize(new Dimension(713, 458));
/*      */     this.MainPanel.setName("MainPanel");
/*      */     ApplicationActionMap applicationActionMap = ((Main)Application.getInstance(Main.class)).getContext().getActionMap(MainView.class, this);
/*      */     this.GenKeyButton.setAction(applicationActionMap.get("genKeys"));
/*      */     ResourceMap resourceMap = ((Main)Application.getInstance(Main.class)).getContext().getResourceMap(MainView.class);
/*      */     this.GenKeyButton.setText(resourceMap.getString("GenKeyButton.text", new Object[0]));
/*      */     this.GenKeyButton.setActionCommand(resourceMap.getString("GenKeyButton.actionCommand", new Object[0]));
/*      */     this.GenKeyButton.setName("GenKeyButton");
/*      */     this.PatchButton.setAction(applicationActionMap.get("patchFile"));
/*      */     this.PatchButton.setText(resourceMap.getString("PatchButton.text", new Object[0]));
/*      */     this.PatchButton.setName("PatchButton");
/*      */     this.privLabel.setFont(resourceMap.getFont("privLabel.font"));
/*      */     this.privLabel.setText(resourceMap.getString("privLabel.text", new Object[0]));
/*      */     this.privLabel.setName("privLabel");
/*      */     this.pubLabel.setFont(resourceMap.getFont("pubLabel.font"));
/*      */     this.pubLabel.setText(resourceMap.getString("pubLabel.text", new Object[0]));
/*      */     this.pubLabel.setName("pubLabel");
/*      */     this.privText.setEditable(false);
/*      */     this.privText.setFont(resourceMap.getFont("privText.font"));
/*      */     this.privText.setText(resourceMap.getString("privText.text", new Object[0]));
/*      */     this.privText.setName("privText");
/*      */     this.pubText.setEditable(false);
/*      */     this.pubText.setFont(resourceMap.getFont("pubText.font"));
/*      */     this.pubText.setText(resourceMap.getString("pubText.text", new Object[0]));
/*      */     this.pubText.setName("pubText");
/*      */     this.fullLabel.setFont(resourceMap.getFont("fullLabel.font"));
/*      */     this.fullLabel.setText(resourceMap.getString("fullLabel.text", new Object[0]));
/*      */     this.fullLabel.setName("fullLabel");
/*      */     this.fullText.setEditable(false);
/*      */     this.fullText.setFont(resourceMap.getFont("fullText.font"));
/*      */     this.fullText.setText(resourceMap.getString("fullText.text", new Object[0]));
/*      */     this.fullText.setName("fullText");
/*      */     this.patchLabel.setFont(resourceMap.getFont("patchLabel.font"));
/*      */     this.patchLabel.setText(resourceMap.getString("patchLabel.text", new Object[0]));
/*      */     this.patchLabel.setName("patchLabel");
/*      */     this.patchText.setEditable(false);
/*      */     this.patchText.setFont(resourceMap.getFont("patchText.font"));
/*      */     this.patchText.setText(resourceMap.getString("patchText.text", new Object[0]));
/*      */     this.patchText.setName("patchText");
/*      */     GroupLayout MainPanelLayout = new GroupLayout(this.MainPanel);
/*      */     this.MainPanel.setLayout(MainPanelLayout);
/*      */     MainPanelLayout.setHorizontalGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(MainPanelLayout.createSequentialGroup().addContainerGap().addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(MainPanelLayout.createSequentialGroup().addComponent(this.fullLabel, -1, -1, 32767).addGap(590, 590, 590)).addGroup(MainPanelLayout.createSequentialGroup().addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.pubLabel, GroupLayout.Alignment.LEADING, -1, -1, 32767).addComponent(this.privLabel, GroupLayout.Alignment.LEADING, -1, -1, 32767).addComponent(this.PatchButton, GroupLayout.Alignment.LEADING, -1, -1, 32767)).addComponent(this.patchLabel)).addGap(18, 18, 18).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(MainPanelLayout.createSequentialGroup().addComponent(this.patchText, -2, 192, -2).addContainerGap(363, 32767)).addGroup(GroupLayout.Alignment.TRAILING, MainPanelLayout.createSequentialGroup().addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.pubText, -2, 192, -2).addComponent(this.privText, -2, 192, -2).addComponent(this.fullText, -2, 192, -2)).addContainerGap(363, 32767)).addGroup(GroupLayout.Alignment.TRAILING, MainPanelLayout.createSequentialGroup().addComponent(this.GenKeyButton).addContainerGap()))))));
/*      */     MainPanelLayout.setVerticalGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, MainPanelLayout.createSequentialGroup().addContainerGap().addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.privLabel, -2, 25, -2).addComponent(this.privText, -2, 24, -2)).addGap(30, 30, 30).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.pubLabel, -2, 25, -2).addComponent(this.pubText, -2, 24, -2)).addGap(29, 29, 29).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.fullLabel, -2, 25, -2).addComponent(this.fullText, -2, 24, -2)).addGap(28, 28, 28).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.patchLabel, -2, 25, -2).addComponent(this.patchText, -2, 24, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 196, 32767).addGroup(MainPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.PatchButton, -2, 49, -2).addComponent(this.GenKeyButton, -2, 49, -2)).addContainerGap()));
/*      */     this.GenKeyButton.getAccessibleContext().setAccessibleName(resourceMap.getString("GenKeyButton.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.PatchButton.getAccessibleContext().setAccessibleName(resourceMap.getString("PatchButton.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.privLabel.getAccessibleContext().setAccessibleName(resourceMap.getString("privLabel.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.pubLabel.getAccessibleContext().setAccessibleName(resourceMap.getString("jLabel2.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.privText.getAccessibleContext().setAccessibleName(resourceMap.getString("privText.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.pubText.getAccessibleContext().setAccessibleName(resourceMap.getString("jTextField2.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.fullLabel.getAccessibleContext().setAccessibleName(resourceMap.getString("fullLabel.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.fullText.getAccessibleContext().setAccessibleName(resourceMap.getString("jTextField1.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.patchLabel.getAccessibleContext().setAccessibleName(resourceMap.getString("jLabel1.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.patchText.getAccessibleContext().setAccessibleName(resourceMap.getString("jTextField1.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.MainTab.addTab(resourceMap.getString("MainPanel.TabConstraints.tabTitle", new Object[0]), this.MainPanel);
/*      */     this.MainPanel.getAccessibleContext().setAccessibleName(resourceMap.getString("MainPanel.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.FullTabPanel.setMinimumSize(new Dimension(713, 458));
/*      */     this.FullTabPanel.setName("FullTabPanel");
/*      */     this.OpenButton.setAction(applicationActionMap.get("openFolder"));
/*      */     this.OpenButton.setText(resourceMap.getString("OpenButton.text", new Object[0]));
/*      */     this.OpenButton.setName("OpenButton");
/*      */     this.MainScroll.setName("MainScroll");
/*      */     this.MainTable.setModel(new DefaultTableModel(new Object[0][], (Object[])new String[] { "Название файла" }) {
/*      */           Class[] types = new Class[] { String.class };
/*      */           boolean[] canEdit = new boolean[] { false };
/*      */           
/*      */           public Class getColumnClass(int columnIndex) {
/*      */             return this.types[columnIndex];
/*      */           }
/*      */           
/*      */           public boolean isCellEditable(int rowIndex, int columnIndex) {
/*      */             return this.canEdit[columnIndex];
/*      */           }
/*      */         });
/*      */     this.MainTable.setAutoResizeMode(3);
/*      */     this.MainTable.setName("MainTable");
/*      */     this.MainTable.getTableHeader().setReorderingAllowed(false);
/*      */     this.MainScroll.setViewportView(this.MainTable);
/*      */     this.MainTable.getColumnModel().getColumn(0).setHeaderValue(resourceMap.getString("PatchTable.columnModel.title1", new Object[0]));
/*      */     this.GenListButton.setAction(applicationActionMap.get("GenFullList"));
/*      */     this.GenListButton.setText(resourceMap.getString("GenListButton.text", new Object[0]));
/*      */     this.GenListButton.setName("GenListButton");
/*      */     this.VersionText.setText(resourceMap.getString("VersionText.text", new Object[0]));
/*      */     this.VersionText.setName("VersionText");
/*      */     this.VersionLabel.setLabelFor(this.VersionText);
/*      */     this.VersionLabel.setText(resourceMap.getString("VersionLabel.text", new Object[0]));
/*      */     this.VersionLabel.setName("VersionLabel");
/*      */     GroupLayout FullTabPanelLayout = new GroupLayout(this.FullTabPanel);
/*      */     this.FullTabPanel.setLayout(FullTabPanelLayout);
/*      */     FullTabPanelLayout.setHorizontalGroup(FullTabPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.MainScroll, -1, 713, 32767).addGroup(GroupLayout.Alignment.TRAILING, FullTabPanelLayout.createSequentialGroup().addGroup(FullTabPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(FullTabPanelLayout.createSequentialGroup().addGap(6, 6, 6).addComponent(this.VersionLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.VersionText, -2, 49, -2)).addGroup(FullTabPanelLayout.createSequentialGroup().addContainerGap().addComponent(this.OpenButton, -2, 121, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 425, 32767).addComponent(this.GenListButton))).addContainerGap()));
/*      */     FullTabPanelLayout.setVerticalGroup(FullTabPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, FullTabPanelLayout.createSequentialGroup().addComponent(this.MainScroll, -1, 365, 32767).addGap(7, 7, 7).addGroup(FullTabPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.VersionLabel).addComponent(this.VersionText, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(FullTabPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.OpenButton, -2, 49, -2).addComponent(this.GenListButton, -2, 49, -2)).addContainerGap()));
/*      */     this.OpenButton.getAccessibleContext().setAccessibleName(resourceMap.getString("OpenButton.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.GenListButton.getAccessibleContext().setAccessibleName(resourceMap.getString("GenListButton.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.VersionText.getAccessibleContext().setAccessibleName(resourceMap.getString("VersionText.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.VersionLabel.getAccessibleContext().setAccessibleName(resourceMap.getString("VersionLabel.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.MainTab.addTab(resourceMap.getString("FullTabPanel.TabConstraints.tabTitle", new Object[0]), this.FullTabPanel);
/*      */     this.FullTabPanel2.setMinimumSize(new Dimension(713, 458));
/*      */     this.FullTabPanel2.setName("FullTabPanel2");
/*      */     this.OpenButton1.setAction(applicationActionMap.get("openFolder2"));
/*      */     this.OpenButton1.setText(resourceMap.getString("OpenButton1.text", new Object[0]));
/*      */     this.OpenButton1.setName("OpenButton1");
/*      */     this.MainScroll1.setName("MainScroll1");
/*      */     this.MainTable1.setModel(new DefaultTableModel(new Object[0][], (Object[])new String[] { "Название файла" }) {
/*      */           Class[] types = new Class[] { String.class };
/*      */           boolean[] canEdit = new boolean[] { false };
/*      */           
/*      */           public Class getColumnClass(int columnIndex) {
/*      */             return this.types[columnIndex];
/*      */           }
/*      */           
/*      */           public boolean isCellEditable(int rowIndex, int columnIndex) {
/*      */             return this.canEdit[columnIndex];
/*      */           }
/*      */         });
/*      */     this.MainTable1.setAutoResizeMode(3);
/*      */     this.MainTable1.setName("MainTable1");
/*      */     this.MainTable1.getTableHeader().setReorderingAllowed(false);
/*      */     this.MainScroll1.setViewportView(this.MainTable1);
/*      */     this.MainTable1.getColumnModel().getColumn(0).setHeaderValue(resourceMap.getString("PatchTable.columnModel.title1", new Object[0]));
/*      */     this.GenListButton1.setAction(applicationActionMap.get("GenFullList2"));
/*      */     this.GenListButton1.setText(resourceMap.getString("GenListButton1.text", new Object[0]));
/*      */     this.GenListButton1.setName("GenListButton1");
/*      */     this.VersionText1.setName("VersionText1");
/*      */     this.VersionLabel1.setLabelFor(this.VersionText);
/*      */     this.VersionLabel1.setText(resourceMap.getString("VersionLabel1.text", new Object[0]));
/*      */     this.VersionLabel1.setName("VersionLabel1");
/*      */     GroupLayout FullTabPanel2Layout = new GroupLayout(this.FullTabPanel2);
/*      */     this.FullTabPanel2.setLayout(FullTabPanel2Layout);
/*      */     FullTabPanel2Layout.setHorizontalGroup(FullTabPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.MainScroll1, -1, 713, 32767).addGroup(GroupLayout.Alignment.TRAILING, FullTabPanel2Layout.createSequentialGroup().addGroup(FullTabPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(FullTabPanel2Layout.createSequentialGroup().addGap(6, 6, 6).addComponent(this.VersionLabel1).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.VersionText1, -2, 49, -2)).addGroup(FullTabPanel2Layout.createSequentialGroup().addContainerGap().addComponent(this.OpenButton1, -2, 121, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 425, 32767).addComponent(this.GenListButton1))).addContainerGap()));
/*      */     FullTabPanel2Layout.setVerticalGroup(FullTabPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, FullTabPanel2Layout.createSequentialGroup().addComponent(this.MainScroll1, -1, 365, 32767).addGap(7, 7, 7).addGroup(FullTabPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.VersionLabel1).addComponent(this.VersionText1, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(FullTabPanel2Layout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.OpenButton1, -2, 49, -2).addComponent(this.GenListButton1, -2, 49, -2)).addContainerGap()));
/*      */     this.MainTab.addTab(resourceMap.getString("FullTabPanel2.TabConstraints.tabTitle", new Object[0]), this.FullTabPanel2);
/*      */     this.PatchTabPanel.setMinimumSize(new Dimension(713, 458));
/*      */     this.PatchTabPanel.setName("PatchTabPanel");
/*      */     this.OpenButton2.setAction(applicationActionMap.get("openPatchFolder"));
/*      */     this.OpenButton2.setText(resourceMap.getString("OpenButton2.text", new Object[0]));
/*      */     this.OpenButton2.setName("OpenButton2");
/*      */     this.PatchScroll.setName("PatchScroll");
/*      */     this.PatchTable.setModel(new DefaultTableModel(new Object[0][], (Object[])new String[] { "Название файла" }) {
/*      */           Class[] types = new Class[] { String.class };
/*      */           boolean[] canEdit = new boolean[] { false };
/*      */           
/*      */           public Class getColumnClass(int columnIndex) {
/*      */             return this.types[columnIndex];
/*      */           }
/*      */           
/*      */           public boolean isCellEditable(int rowIndex, int columnIndex) {
/*      */             return this.canEdit[columnIndex];
/*      */           }
/*      */         });
/*      */     this.PatchTable.setAutoResizeMode(3);
/*      */     this.PatchTable.setName("PatchTable");
/*      */     this.PatchTable.getTableHeader().setReorderingAllowed(false);
/*      */     this.PatchScroll.setViewportView(this.PatchTable);
/*      */     this.PatchTable.getColumnModel().getColumn(0).setHeaderValue(resourceMap.getString("PatchTable.columnModel.title1", new Object[0]));
/*      */     this.GenListButton2.setAction(applicationActionMap.get("GenPatchList"));
/*      */     this.GenListButton2.setText(resourceMap.getString("GenListButton2.text", new Object[0]));
/*      */     this.GenListButton2.setName("GenListButton2");
/*      */     GroupLayout PatchTabPanelLayout = new GroupLayout(this.PatchTabPanel);
/*      */     this.PatchTabPanel.setLayout(PatchTabPanelLayout);
/*      */     PatchTabPanelLayout.setHorizontalGroup(PatchTabPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PatchTabPanelLayout.createSequentialGroup().addContainerGap().addComponent(this.OpenButton2, -2, 121, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 425, 32767).addComponent(this.GenListButton2).addContainerGap()).addComponent(this.PatchScroll, -1, 713, 32767));
/*      */     PatchTabPanelLayout.setVerticalGroup(PatchTabPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, PatchTabPanelLayout.createSequentialGroup().addComponent(this.PatchScroll, -1, 392, 32767).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(PatchTabPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.OpenButton2, -2, 49, -2).addComponent(this.GenListButton2, -2, 49, -2)).addContainerGap()));
/*      */     this.OpenButton2.getAccessibleContext().setAccessibleName(resourceMap.getString("OpenButton2.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.GenListButton2.getAccessibleContext().setAccessibleName(resourceMap.getString("GenListButton2.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.MainTab.addTab(resourceMap.getString("PatchTabPanel.TabConstraints.tabTitle", new Object[0]), this.PatchTabPanel);
/*      */     this.MainTab.setSelectedComponent(this.MainPanel);
/*      */     GroupLayout PanelLayout = new GroupLayout(this.Panel);
/*      */     this.Panel.setLayout(PanelLayout);
/*      */     PanelLayout.setHorizontalGroup(PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.MainTab, -1, 718, 32767));
/*      */     PanelLayout.setVerticalGroup(PanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.MainTab, -1, 486, 32767));
/*      */     this.MainTab.getAccessibleContext().setAccessibleName(resourceMap.getString("MainTab.AccessibleContext.accessibleName", new Object[0]));
/*      */     this.menuBar.setName("menuBar");
/*      */     fileMenu.setText(resourceMap.getString("fileMenu.text", new Object[0]));
/*      */     fileMenu.setName("fileMenu");
/*      */     exitMenuItem.setAction(applicationActionMap.get("quit"));
/*      */     exitMenuItem.setText(resourceMap.getString("exitMenuItem.text", new Object[0]));
/*      */     exitMenuItem.setName("exitMenuItem");
/*      */     fileMenu.add(exitMenuItem);
/*      */     this.menuBar.add(fileMenu);
/*      */     helpMenu.setText(resourceMap.getString("helpMenu.text", new Object[0]));
/*      */     helpMenu.setName("helpMenu");
/*      */     aboutMenuItem.setAction(applicationActionMap.get("showAboutBox"));
/*      */     aboutMenuItem.setText(resourceMap.getString("aboutMenuItem.text", new Object[0]));
/*      */     aboutMenuItem.setName("aboutMenuItem");
/*      */     helpMenu.add(aboutMenuItem);
/*      */     this.menuBar.add(helpMenu);
/*      */     this.statusPanel.setName("statusPanel");
/*      */     statusPanelSeparator.setName("statusPanelSeparator");
/*      */     this.statusMessageLabel.setName("statusMessageLabel");
/*      */     this.statusAnimationLabel.setHorizontalAlignment(2);
/*      */     this.statusAnimationLabel.setName("statusAnimationLabel");
/*      */     this.progressBar.setName("progressBar");
/*      */     GroupLayout statusPanelLayout = new GroupLayout(this.statusPanel);
/*      */     this.statusPanel.setLayout(statusPanelLayout);
/*      */     statusPanelLayout.setHorizontalGroup(statusPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(statusPanelSeparator, -1, 718, 32767).addGroup(statusPanelLayout.createSequentialGroup().addContainerGap().addComponent(this.statusMessageLabel).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 548, 32767).addComponent(this.progressBar, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.statusAnimationLabel).addContainerGap()));
/*      */     statusPanelLayout.setVerticalGroup(statusPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(statusPanelLayout.createSequentialGroup().addComponent(statusPanelSeparator, -2, 2, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767).addGroup(statusPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.statusMessageLabel).addComponent(this.statusAnimationLabel).addComponent(this.progressBar, -2, -1, -2)).addGap(11, 11, 11)));
/*      */     setComponent(this.Panel);
/*      */     setMenuBar(this.menuBar);
/*      */     setStatusBar(this.statusPanel);
/*      */   }
/*      */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\MainView.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */