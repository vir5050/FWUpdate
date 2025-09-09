/*    */ package upmanager.keygen;
/*    */ 
/*    */ import java.security.KeyPair;
/*    */ import java.security.KeyPairGenerator;
/*    */ import java.security.PrivateKey;
/*    */ import java.security.PublicKey;
/*    */ import java.security.SecureRandom;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ import upmanager.util.Base64;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeyGen
/*    */ {
/*    */   PrivateKey priv;
/*    */   PublicKey pub;
/*    */   
/*    */   public KeyGen() {
/*    */     try {
/* 21 */       KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
/* 22 */       SecureRandom random = SecureRandom.getInstance("SHA1PRNG", "SUN");
/* 23 */       keyGen.initialize(1024, random);
/* 24 */       KeyPair pair = keyGen.generateKeyPair();
/* 25 */       this.priv = pair.getPrivate();
/* 26 */       this.pub = pair.getPublic();
/*    */     }
/* 28 */     catch (Exception ex) {
/*    */       
/* 30 */       Logger.getLogger(KeyGen.class.getName()).log(Level.SEVERE, (String)null, ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] getPublicKey() {
/* 36 */     byte[] res = Base64.encodeBytes(this.pub.getEncoded()).getBytes();
/* 37 */     return res;
/*    */   }
/*    */ 
/*    */   
/*    */   public byte[] getPrivateKey() {
/* 42 */     byte[] res = Base64.encodeBytes(this.priv.getEncoded()).getBytes();
/* 43 */     return res;
/*    */   }
/*    */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\keygen\KeyGen.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */