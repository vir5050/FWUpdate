/*    */ package upmanager;
/*    */ 
/*    */ import java.awt.Window;
/*    */ import org.jdesktop.application.Application;
/*    */ import org.jdesktop.application.SingleFrameApplication;
/*    */ import org.jdesktop.application.View;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Main
/*    */   extends SingleFrameApplication
/*    */ {
/*    */   protected void startup() {
/* 19 */     MainView mv = new MainView(this);
/* 20 */     show((View)mv);
/* 21 */     mv.startup();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void configureWindow(Window root) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Main getApplication() {
/* 37 */     return (Main)Application.getInstance(Main.class);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void main(String[] args) {
/* 44 */     launch(Main.class, args);
/*    */   }
/*    */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\Main.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */