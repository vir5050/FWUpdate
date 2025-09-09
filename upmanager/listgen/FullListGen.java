/*     */ package upmanager.listgen;
/*     */ 
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FileReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.LineNumberReader;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.charset.Charset;
/*     */ import java.security.KeyFactory;
/*     */ import java.security.MessageDigest;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.Signature;
/*     */ import java.security.spec.PKCS8EncodedKeySpec;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import java.util.zip.Deflater;
/*     */ import upmanager.MainView;
/*     */ import upmanager.util.Base64;
/*     */ 
/*     */ public class FullListGen
/*     */   extends Thread {
/*     */   private static File hash;
/*     */   private static File privkey;
/*     */   private static String path;
/*     */   private static String version;
/*     */   private static OutputStream fos;
/*  34 */   private int files_num = 0;
/*     */   
/*     */   private MainView.MyComponents mc;
/*     */   
/*     */   public FullListGen(String p, String ver, MainView.MyComponents m, int num) {
/*  39 */     path = p;
/*  40 */     hash = new File("./lists/patchfiles.md5");
/*  41 */     privkey = new File("./keys/priv_key.txt");
/*  42 */     version = ver;
/*  43 */     this.files_num = num;
/*  44 */     this.mc = m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     try {
/*  52 */       if (!this.mc.busyIconTimer.isRunning()) {
/*     */         
/*  54 */         this.mc.statusAnimationLabel.setIcon(this.mc.busyIcons[0]);
/*  55 */         this.mc.busyIconIndex = 0;
/*  56 */         this.mc.busyIconTimer.start();
/*     */       } 
/*  58 */       this.mc.progressBar.setVisible(true);
/*  59 */       this.mc.progressBar.setIndeterminate(false);
/*  60 */       this.mc.progressBar.setMaximum(this.files_num);
/*  61 */       this.mc.progressBar.setValue(1);
/*  62 */       this.mc.statusMessageLabel.setText("Обработка имен файлов...");
/*  63 */       parsedir(path);
/*  64 */       hash.createNewFile();
/*  65 */       fos = new FileOutputStream(hash);
/*  66 */       fos.write(("# " + version + "\n").getBytes());
/*  67 */       fos.flush();
/*  68 */       this.mc.progressBar.setValue(1);
/*  69 */       this.mc.statusMessageLabel.setText("Вычисление хешей...");
/*  70 */       parsedir2(path);
/*  71 */       sign();
/*  72 */       fos.flush();
/*  73 */       fos.close();
/*  74 */       this.mc.progressBar.setVisible(false);
/*  75 */       this.mc.busyIconTimer.stop();
/*  76 */       this.mc.statusAnimationLabel.setIcon(this.mc.idleIcon);
/*  77 */       this.mc.statusMessageLabel.setText("Создание списка завершено");
/*  78 */       this.mc.messageTimer.restart();
/*     */     }
/*  80 */     catch (IOException e) {
/*     */       
/*  82 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void parsedir(String dir) {
/*     */     try {
/*  90 */       for (File f : (new File(dir)).listFiles()) {
/*     */         
/*  92 */         if (f.isDirectory())
/*     */         {
/*  94 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/*  95 */           while (res.indexOf("/") > 0)
/*  96 */             res = res.replace("/", "-"); 
/*  97 */           res = f.getParent() + "/" + res;
/*  98 */           f.renameTo(new File(res));
/*  99 */           parsedir(res);
/*     */         }
/*     */         else
/*     */         {
/* 103 */           this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 104 */           String r = f.getName();
/* 105 */           r = f.getParent().replace(path, "").replace("\\", "/") + "/" + r;
/* 106 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/* 107 */           while (res.indexOf("/") > 0)
/* 108 */             res = res.replace("/", "-"); 
/* 109 */           res = f.getParent() + "/" + res;
/* 110 */           File newfile = new File(res);
/* 111 */           newfile.createNewFile();
/* 112 */           InputStream fis = new FileInputStream(f);
/* 113 */           OutputStream fos2 = new FileOutputStream(newfile);
/* 114 */           byte[] buffer = new byte[(int)f.length()];
/* 115 */           byte[] buffer2 = new byte[(int)f.length()];
/* 116 */           ByteBuffer temp = ByteBuffer.allocate(4);
/* 117 */           temp.order(ByteOrder.LITTLE_ENDIAN);
/* 118 */           temp.putInt((int)f.length());
/* 119 */           int compressedDataLength = (int)f.length();
/* 120 */           fis.read(buffer);
/* 121 */           Deflater compresser = new Deflater(1, false);
/* 122 */           compresser.setInput(buffer);
/* 123 */           compresser.finish();
/* 124 */           compressedDataLength = compresser.deflate(buffer2);
/* 125 */           if (f.length() <= compressedDataLength)
/* 126 */             buffer2 = buffer; 
/* 127 */           fos2.write(temp.array());
/* 128 */           fos2.write(buffer2, 0, compressedDataLength);
/* 129 */           fos2.flush();
/* 130 */           fos2.close();
/* 131 */           fis.close();
/* 132 */           f.delete();
/*     */         }
/*     */       
/*     */       } 
/* 136 */     } catch (Exception e) {
/*     */       
/* 138 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void parsedir2(String dir) {
/*     */     try {
/* 146 */       boolean dirpath = true;
/* 147 */       for (File f : (new File(dir)).listFiles()) {
/*     */         
/* 149 */         if (f.isDirectory()) {
/*     */           
/* 151 */           dirpath = true;
/* 152 */           parsedir2(f.getPath());
/*     */         }
/* 154 */         else if (!f.getName().equalsIgnoreCase("files.md5")) {
/*     */ 
/*     */ 
/*     */           
/* 158 */           this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 159 */           InputStream fis = new FileInputStream(f);
/* 160 */           byte[] buffer = new byte[1024];
/* 161 */           MessageDigest complete = MessageDigest.getInstance("MD5");
/*     */ 
/*     */           
/*     */           while (true) {
/* 165 */             int numRead = fis.read(buffer);
/* 166 */             if (numRead > 0) {
/* 167 */               complete.update(buffer, 0, numRead);
/*     */             }
/* 169 */             if (numRead == -1)
/* 170 */             { fis.close();
/* 171 */               byte[] b = complete.digest();
/* 172 */               String s = "";
/* 173 */               for (int i = 0; i < b.length; i++)
/* 174 */                 s = s + Integer.toString((b[i] & 0xFF) + 256, 16).substring(1); 
/* 175 */               String res = "";
/* 176 */               if (dirpath) {
/*     */                 
/* 178 */                 res = s + " " + f.getPath().replace(path, "") + "\n";
/* 179 */                 dirpath = false;
/*     */               } else {
/*     */                 
/* 182 */                 res = s + " " + f.getName() + "\n";
/* 183 */               }  res = res.replace("\\", "/");
/* 184 */               fos.write(res.getBytes());
/* 185 */               fos.flush(); break; } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 189 */     } catch (Exception e) {
/*     */       
/* 191 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sign() {
/*     */     try {
/* 199 */       LineNumberReader reader = new LineNumberReader(new FileReader(hash));
/* 200 */       reader.skip(Long.MAX_VALUE);
/* 201 */       int lines = reader.getLineNumber() - 1;
/* 202 */       reader.close();
/* 203 */       BufferedReader in = null;
/* 204 */       String line = "";
/* 205 */       File temp = new File(hash.getAbsolutePath() + ".temp");
/* 206 */       fos.close();
/* 207 */       hash.renameTo(temp);
/* 208 */       in = new BufferedReader(new FileReader(temp));
/* 209 */       line = in.readLine();
/* 210 */       String fLine = line.replace(version, version + " " + lines);
/* 211 */       hash.createNewFile();
/* 212 */       fos = new FileOutputStream(hash);
/* 213 */       fos.write((fLine + "\n").getBytes());
/* 214 */       while ((line = in.readLine()) != null)
/* 215 */         fos.write((line + "\n").getBytes()); 
/* 216 */       fos.flush();
/* 217 */       in.close();
/* 218 */       temp.delete();
/* 219 */       FileInputStream keyfis = new FileInputStream(privkey);
/* 220 */       byte[] encKey = new byte[keyfis.available()];
/* 221 */       keyfis.read(encKey);
/* 222 */       keyfis.close();
/* 223 */       byte[] encpubkey = Base64.decode(encKey, 0, encKey.length);
/* 224 */       PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encpubkey);
/* 225 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 226 */       PrivateKey priv = keyFactory.generatePrivate(privateKeySpec);
/* 227 */       Signature dsa = Signature.getInstance("MD5withRSA");
/* 228 */       dsa.initSign(priv);
/* 229 */       FileInputStream fis = new FileInputStream(hash);
/* 230 */       BufferedInputStream bufin = new BufferedInputStream(fis);
/* 231 */       byte[] buffer = new byte[1024];
/*     */       
/* 233 */       while (bufin.available() != 0) {
/*     */         
/* 235 */         int len = bufin.read(buffer);
/* 236 */         dsa.update(buffer, 0, len);
/*     */       } 
/* 238 */       bufin.close();
/* 239 */       byte[] realSig = dsa.sign();
/* 240 */       fos.write("-----BEGIN ELEMENT SIGNATURE-----\n".getBytes());
/* 241 */       fos.write(Base64.encodeBytes(realSig).getBytes());
/* 242 */       fos.flush();
/*     */     }
/* 244 */     catch (Exception ex) {
/*     */       
/* 246 */       Logger.getLogger(FullListGen.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\listgen\FullListGen.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */