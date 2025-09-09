/*     */ package upmanager.listgen;
/*     */ 
/*     */ import java.io.BufferedInputStream;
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
/*     */ import java.util.zip.Deflater;
/*     */ import upmanager.MainView;
/*     */ import upmanager.util.Base64;
/*     */ 
/*     */ public class FullListGen2
/*     */   extends Thread {
/*     */   private static File hash_temp;
/*     */   private static File[] hash;
/*     */   private static File privkey;
/*     */   private static String path;
/*     */   private static String version;
/*     */   private static OutputStream fos_temp;
/*     */   private static OutputStream[] fos;
/*  33 */   private int files_num = 0;
/*     */   
/*     */   private MainView.MyComponents mc;
/*     */   
/*     */   public FullListGen2(String p, String ver, MainView.MyComponents m, int num) {
/*  38 */     path = p;
/*  39 */     hash_temp = new File("./lists/files.md5");
/*  40 */     hash = new File[10];
/*  41 */     fos = (OutputStream[])new FileOutputStream[10];
/*  42 */     for (int i = 0; i < 10; i++) {
/*  43 */       hash[i] = new File(String.format("./lists/files.md5.%02d", new Object[] { Integer.valueOf(i + 1) }));
/*  44 */     }  privkey = new File("./keys/priv_key.txt");
/*  45 */     version = ver;
/*  46 */     this.files_num = num;
/*  47 */     this.mc = m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     try {
/*  55 */       if (!this.mc.busyIconTimer.isRunning()) {
/*     */         
/*  57 */         this.mc.statusAnimationLabel.setIcon(this.mc.busyIcons[0]);
/*  58 */         this.mc.busyIconIndex = 0;
/*  59 */         this.mc.busyIconTimer.start();
/*     */       } 
/*  61 */       this.mc.progressBar.setVisible(true);
/*  62 */       this.mc.progressBar.setIndeterminate(false);
/*  63 */       this.mc.progressBar.setMaximum(this.files_num);
/*  64 */       this.mc.progressBar.setValue(1);
/*  65 */       this.mc.statusMessageLabel.setText("Обработка имен файлов...");
/*  66 */       parsedir(path);
/*  67 */       hash_temp.createNewFile();
/*  68 */       fos_temp = new FileOutputStream(hash_temp);
/*  69 */       fos_temp.write(("# " + version + "\n").getBytes());
/*  70 */       fos_temp.flush(); int i;
/*  71 */       for (i = 0; i < 10; i++) {
/*     */         
/*  73 */         hash[i].createNewFile();
/*  74 */         fos[i] = new FileOutputStream(hash[i]);
/*     */       } 
/*  76 */       this.mc.progressBar.setValue(1);
/*  77 */       this.mc.statusMessageLabel.setText("Вычисление хешей...");
/*  78 */       parsedir2(path);
/*  79 */       fos_temp.close();
/*  80 */       split();
/*  81 */       sign();
/*  82 */       for (i = 0; i < 10; i++) {
/*     */         
/*  84 */         fos[i].flush();
/*  85 */         fos[i].close();
/*     */       } 
/*  87 */       pack();
/*  88 */       this.mc.progressBar.setVisible(false);
/*  89 */       this.mc.busyIconTimer.stop();
/*  90 */       this.mc.statusAnimationLabel.setIcon(this.mc.idleIcon);
/*  91 */       this.mc.statusMessageLabel.setText("Создание списка завершено");
/*  92 */       this.mc.messageTimer.restart();
/*     */     }
/*  94 */     catch (IOException e) {
/*     */       
/*  96 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void parsedir(String dir) {
/*     */     try {
/* 104 */       for (File f : (new File(dir)).listFiles()) {
/*     */         
/* 106 */         if (f.isDirectory())
/*     */         {
/* 108 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/* 109 */           while (res.indexOf("/") > 0)
/* 110 */             res = res.replace("/", "-"); 
/* 111 */           res = f.getParent() + "/" + res;
/* 112 */           f.renameTo(new File(res));
/* 113 */           parsedir(res);
/*     */         }
/*     */         else
/*     */         {
/* 117 */           this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 118 */           String r = f.getName();
/* 119 */           r = f.getParent().replace(path, "").replace("\\", "/") + "/" + r;
/* 120 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/* 121 */           while (res.indexOf("/") > 0)
/* 122 */             res = res.replace("/", "-"); 
/* 123 */           res = f.getParent() + "/" + res;
/* 124 */           File newfile = new File(res);
/* 125 */           newfile.createNewFile();
/* 126 */           InputStream fis = new FileInputStream(f);
/* 127 */           OutputStream fos2 = new FileOutputStream(newfile);
/* 128 */           byte[] buffer = new byte[(int)f.length()];
/* 129 */           byte[] buffer2 = new byte[(int)f.length()];
/* 130 */           ByteBuffer temp = ByteBuffer.allocate(4);
/* 131 */           temp.order(ByteOrder.LITTLE_ENDIAN);
/* 132 */           temp.putInt((int)f.length());
/* 133 */           int compressedDataLength = (int)f.length();
/* 134 */           fis.read(buffer);
/* 135 */           Deflater compresser = new Deflater(1, false);
/* 136 */           compresser.setInput(buffer);
/* 137 */           compresser.finish();
/* 138 */           compressedDataLength = compresser.deflate(buffer2);
/* 139 */           if (f.length() <= compressedDataLength)
/* 140 */             buffer2 = buffer; 
/* 141 */           fos2.write(temp.array());
/* 142 */           fos2.write(buffer2, 0, compressedDataLength);
/* 143 */           fos2.flush();
/* 144 */           fos2.close();
/* 145 */           fis.close();
/* 146 */           f.delete();
/*     */         }
/*     */       
/*     */       } 
/* 150 */     } catch (Exception e) {
/*     */       
/* 152 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void parsedir2(String dir) {
/*     */     try {
/* 160 */       boolean dirpath = true;
/* 161 */       for (File f : (new File(dir)).listFiles()) {
/*     */         
/* 163 */         if (f.isDirectory()) {
/*     */           
/* 165 */           dirpath = true;
/* 166 */           parsedir2(f.getPath());
/*     */         }
/* 168 */         else if (!f.getName().equalsIgnoreCase("files.md5")) {
/*     */ 
/*     */ 
/*     */           
/* 172 */           this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 173 */           InputStream fis = new FileInputStream(f);
/* 174 */           byte[] buffer = new byte[1024];
/* 175 */           MessageDigest complete = MessageDigest.getInstance("MD5");
/*     */ 
/*     */           
/*     */           while (true) {
/* 179 */             int numRead = fis.read(buffer);
/* 180 */             if (numRead > 0) {
/* 181 */               complete.update(buffer, 0, numRead);
/*     */             }
/* 183 */             if (numRead == -1)
/* 184 */             { fis.close();
/* 185 */               byte[] b = complete.digest();
/* 186 */               String s = "";
/* 187 */               for (int i = 0; i < b.length; i++)
/* 188 */                 s = s + Integer.toString((b[i] & 0xFF) + 256, 16).substring(1); 
/* 189 */               String res = "";
/* 190 */               if (dirpath) {
/*     */                 
/* 192 */                 res = s + " " + f.getPath().replace(path, "") + "\n";
/* 193 */                 dirpath = false;
/*     */               } else {
/*     */                 
/* 196 */                 res = s + " " + f.getName() + "\n";
/* 197 */               }  res = res.replace("\\", "/");
/* 198 */               fos_temp.write(res.getBytes());
/* 199 */               fos_temp.flush(); break; } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 203 */     } catch (Exception e) {
/*     */       
/* 205 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void split() {
/*     */     try {
/* 213 */       LineNumberReader reader = new LineNumberReader(new FileReader(hash_temp));
/* 214 */       reader.skip(Long.MAX_VALUE);
/* 215 */       int lines = reader.getLineNumber();
/* 216 */       reader.close();
/* 217 */       int lines_per_file = lines / 10;
/* 218 */       if (lines % 10 > 0)
/* 219 */         lines_per_file++; 
/* 220 */       int remain = lines - lines_per_file * 9;
/* 221 */       reader = new LineNumberReader(new FileReader(hash_temp));
/* 222 */       reader.readLine();
/* 223 */       for (int i = 0; i < 9; i++) {
/*     */         
/* 225 */         fos[i].write(("# " + version + " " + lines_per_file + " " + "\n").getBytes());
/* 226 */         fos[i].flush();
/* 227 */         while (reader.getLineNumber() < lines_per_file * (i + 1))
/* 228 */           fos[i].write((reader.readLine() + "\n").getBytes()); 
/*     */       } 
/* 230 */       fos[9].write(("# " + version + " " + remain + " " + "\n").getBytes());
/* 231 */       while (reader.getLineNumber() < remain + lines_per_file * 9)
/* 232 */         fos[9].write((reader.readLine() + "\n").getBytes()); 
/* 233 */       reader.close();
/*     */     
/*     */     }
/* 236 */     catch (Exception e) {
/*     */       
/* 238 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sign() {
/*     */     try {
/* 246 */       FileInputStream keyfis = new FileInputStream(privkey);
/* 247 */       byte[] encKey = new byte[keyfis.available()];
/* 248 */       keyfis.read(encKey);
/* 249 */       keyfis.close();
/* 250 */       byte[] encpubkey = Base64.decode(encKey, 0, encKey.length);
/* 251 */       PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encpubkey);
/* 252 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 253 */       PrivateKey priv = keyFactory.generatePrivate(privateKeySpec);
/* 254 */       Signature dsa = Signature.getInstance("MD5withRSA");
/* 255 */       dsa.initSign(priv);
/* 256 */       for (int i = 0; i < 10; i++)
/*     */       {
/* 258 */         FileInputStream fis = new FileInputStream(hash[i]);
/* 259 */         BufferedInputStream bufin = new BufferedInputStream(fis);
/* 260 */         byte[] buffer = new byte[1024];
/*     */         
/* 262 */         while (bufin.available() != 0) {
/*     */           
/* 264 */           int len = bufin.read(buffer);
/* 265 */           dsa.update(buffer, 0, len);
/*     */         } 
/* 267 */         bufin.close();
/* 268 */         byte[] realSig = dsa.sign();
/* 269 */         fos[i].write("-----BEGIN ELEMENT SIGNATURE-----\n".getBytes());
/* 270 */         fos[i].write(Base64.encodeBytes(realSig).getBytes());
/* 271 */         fos[i].flush();
/*     */       }
/*     */     
/* 274 */     } catch (Exception e) {
/*     */       
/* 276 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void pack() {
/*     */     try {
/* 284 */       for (int i = 0; i < 10; i++)
/*     */       {
/* 286 */         File newfile = new File(hash[i].getAbsolutePath() + ".z");
/* 287 */         newfile.createNewFile();
/* 288 */         InputStream fis = new FileInputStream(hash[i]);
/* 289 */         OutputStream fos2 = new FileOutputStream(newfile);
/* 290 */         byte[] buffer = new byte[(int)hash[i].length()];
/* 291 */         byte[] buffer2 = new byte[(int)hash[i].length()];
/* 292 */         ByteBuffer temp = ByteBuffer.allocate(4);
/* 293 */         temp.order(ByteOrder.LITTLE_ENDIAN);
/* 294 */         temp.putInt((int)hash[i].length());
/* 295 */         int compressedDataLength = (int)hash[i].length();
/* 296 */         fis.read(buffer);
/* 297 */         Deflater compresser = new Deflater(1, false);
/* 298 */         compresser.setInput(buffer);
/* 299 */         compresser.finish();
/* 300 */         compressedDataLength = compresser.deflate(buffer2);
/* 301 */         fos2.write(temp.array());
/* 302 */         fos2.write(buffer2, 0, compressedDataLength);
/* 303 */         fos2.flush();
/* 304 */         fos2.close();
/* 305 */         fis.close();
/* 306 */         hash[i].delete();
/*     */       }
/*     */     
/* 309 */     } catch (Exception e) {
/*     */       
/* 311 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\listgen\FullListGen2.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */