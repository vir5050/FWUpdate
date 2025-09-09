/*    */ package upmanager.util;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.FileFilter;
/*    */ 
/*    */ 
/*    */ public class MyFileFilter
/*    */   implements FileFilter
/*    */ {
/*    */   public boolean accept(File f) {
/* 11 */     if (f.isDirectory())
/* 12 */       return f.getName().contains("/."); 
/* 13 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanage\\util\MyFileFilter.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */