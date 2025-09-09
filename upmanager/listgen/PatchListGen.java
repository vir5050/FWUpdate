/*     */ package upmanager.listgen;
/*     */ import java.io.BufferedInputStream;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FileReader;
/*     */ import java.io.InputStream;
/*     */ import java.io.LineNumberReader;
/*     */ import java.io.OutputStream;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.security.KeyFactory;
/*     */ import java.security.MessageDigest;
/*     */ import java.security.PrivateKey;
/*     */ import java.security.Signature;
/*     */ import java.security.spec.PKCS8EncodedKeySpec;
/*     */ import java.util.HashMap;
/*     */ import java.util.zip.Deflater;
/*     */ import upmanager.MainView;
/*     */ import upmanager.util.Base64;
/*     */ 
/*     */ public class PatchListGen extends Thread {
/*     */   private static File hash_temp;
/*     */   private static File hash_patch;
/*     */   private static File[] hash;
/*     */   private static File privkey;
/*     */   private static String path;
/*     */   private static String version;
/*     */   private static OutputStream fos_patch;
/*     */   private static OutputStream[] fos;
/*     */   
/*     */   private class MyFile {
/*     */     private String hash;
/*     */     
/*     */     public MyFile(String hash, String mark) {
/*  36 */       this.hash = hash;
/*  37 */       this.mark = mark;
/*     */     }
/*     */     private String mark;
/*     */     
/*     */     public String getHash() {
/*  42 */       return this.hash;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setHash(String hash) {
/*  47 */       this.hash = hash;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getMark() {
/*  52 */       return this.mark;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setMark(String mark) {
/*  57 */       this.mark = mark;
/*     */     }
/*     */   }
/*     */   
/*     */   private class MyFiles
/*     */   {
/*  63 */     private HashMap<String, PatchListGen.MyFile> files = new HashMap<String, PatchListGen.MyFile>();
/*     */ 
/*     */     
/*     */     public void addFile(String name, String h, String m) {
/*  67 */       PatchListGen.MyFile file = new PatchListGen.MyFile(h, m);
/*  68 */       this.files.put(name, file);
/*     */     }
/*     */ 
/*     */     
/*     */     public HashMap<String, PatchListGen.MyFile> getFiles() {
/*  73 */       return this.files;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private MyFiles() {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  85 */   private HashMap<String, MyFiles> files = new HashMap<String, MyFiles>();
/*  86 */   private int files_num = 0;
/*     */   
/*     */   private MainView.MyComponents mc;
/*     */   
/*     */   public PatchListGen(String p, MainView.MyComponents m, int num) {
/*  91 */     path = p;
/*  92 */     version = "0.1.0";
/*  93 */     privkey = new File("./keys/priv_key.txt");
/*  94 */     hash_temp = new File("./lists/files.md5");
/*  95 */     hash = new File[10];
/*  96 */     fos = (OutputStream[])new FileOutputStream[10];
/*  97 */     for (int i = 0; i < 10; i++) {
/*  98 */       hash[i] = new File(String.format("./lists/files.md5.%02d", new Object[] { Integer.valueOf(i + 1) }));
/*  99 */     }  this.files_num = num;
/* 100 */     this.mc = m;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     try {
/* 108 */       if (!this.mc.busyIconTimer.isRunning()) {
/*     */         
/* 110 */         this.mc.statusAnimationLabel.setIcon(this.mc.busyIcons[0]);
/* 111 */         this.mc.busyIconIndex = 0;
/* 112 */         this.mc.busyIconTimer.start();
/*     */       } 
/* 114 */       this.mc.progressBar.setVisible(true);
/* 115 */       this.mc.progressBar.setIndeterminate(false);
/* 116 */       this.mc.progressBar.setMaximum(this.files_num);
/* 117 */       this.mc.progressBar.setValue(1);
/* 118 */       this.mc.statusMessageLabel.setText("Обработка имен файлов...");
/* 119 */       parsedir(path);
/* 120 */       if (version.equalsIgnoreCase("0.1.0") && hash_temp.exists()) {
/*     */         
/* 122 */         BufferedReader in = new BufferedReader(new FileReader(hash_temp));
/* 123 */         String str = in.readLine();
/* 124 */         String[] str_m = str.split(" ");
/* 125 */         version = str_m[1];
/*     */       } 
/* 127 */       (new File("./lists/" + version)).mkdir();
/* 128 */       hash_patch = new File("./lists/" + version + "/inc");
/* 129 */       hash_patch.createNewFile();
/* 130 */       fos_patch = new FileOutputStream(hash_patch);
/* 131 */       fos_patch.write(("# " + version + " " + AddVersion(version) + "\n").getBytes());
/* 132 */       fos_patch.flush(); int i;
/* 133 */       for (i = 0; i < 10; i++) {
/*     */         
/* 135 */         hash[i].createNewFile();
/* 136 */         fos[i] = new FileOutputStream(hash[i]);
/*     */       } 
/* 138 */       this.mc.progressBar.setValue(1);
/* 139 */       this.mc.statusMessageLabel.setText("Вычисление хешей...");
/* 140 */       parsedir2(path);
/* 141 */       this.mc.progressBar.setIndeterminate(true);
/* 142 */       this.mc.statusMessageLabel.setText("Обработка существующих списков...");
/* 143 */       fixFullList();
/* 144 */       for (i = 0; i < 10; i++) {
/*     */         
/* 146 */         fos[i].flush();
/* 147 */         fos[i].close();
/*     */       } 
/* 149 */       pack();
/* 150 */       writePatch();
/* 151 */       fos_patch.flush();
/* 152 */       fos_patch.close();
/* 153 */       this.mc.progressBar.setVisible(false);
/* 154 */       this.mc.busyIconTimer.stop();
/* 155 */       this.mc.statusAnimationLabel.setIcon(this.mc.idleIcon);
/* 156 */       this.mc.statusMessageLabel.setText("Создание списка завершено");
/* 157 */       this.mc.messageTimer.restart();
/*     */     }
/* 159 */     catch (Exception e) {
/*     */       
/* 161 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void parsedir(String dir) {
/*     */     try {
/* 169 */       for (File f : (new File(dir)).listFiles()) {
/*     */         
/* 171 */         if (f.isDirectory())
/*     */         {
/* 173 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/* 174 */           while (res.indexOf("/") > 0)
/* 175 */             res = res.replace("/", "-"); 
/* 176 */           res = f.getParent() + "/" + res;
/* 177 */           f.renameTo(new File(res));
/* 178 */           parsedir(res);
/*     */         }
/*     */         else
/*     */         {
/* 182 */           this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 183 */           String res = Base64.encodeBytes(f.getName().getBytes(Charset.forName("UTF-8")), 8);
/* 184 */           while (res.indexOf("/") > 0)
/* 185 */             res = res.replace("/", "-"); 
/* 186 */           res = f.getParent() + "/" + res;
/* 187 */           File newfile = new File(res);
/* 188 */           newfile.createNewFile();
/* 189 */           InputStream fis = new FileInputStream(f);
/* 190 */           OutputStream fos2 = new FileOutputStream(newfile);
/* 191 */           byte[] buffer = new byte[(int)f.length()];
/* 192 */           byte[] buffer2 = new byte[(int)f.length()];
/* 193 */           ByteBuffer temp = ByteBuffer.allocate(4);
/* 194 */           temp.order(ByteOrder.LITTLE_ENDIAN);
/* 195 */           temp.putInt((int)f.length());
/* 196 */           int compressedDataLength = (int)f.length();
/* 197 */           fis.read(buffer);
/* 198 */           Deflater compresser = new Deflater(1, false);
/* 199 */           compresser.setInput(buffer);
/* 200 */           compresser.finish();
/* 201 */           compressedDataLength = compresser.deflate(buffer2);
/* 202 */           if (f.length() <= compressedDataLength)
/* 203 */             buffer2 = buffer; 
/* 204 */           fos2.write(temp.array());
/* 205 */           fos2.write(buffer2, 0, compressedDataLength);
/* 206 */           fos2.flush();
/* 207 */           fos2.close();
/* 208 */           fis.close();
/* 209 */           f.delete();
/*     */         }
/*     */       
/*     */       } 
/* 213 */     } catch (Exception e) {
/*     */       
/* 215 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void parsedir2(String dir) {
/*     */     try {
/* 223 */       File[] arr$ = (new File(dir)).listFiles(); int len$ = arr$.length, i$ = 0; while (true) { if (i$ < len$) { File f = arr$[i$];
/*     */           
/* 225 */           if (f.isDirectory()) {
/*     */             
/* 227 */             parsedir2(f.getPath());
/*     */           }
/*     */           else {
/*     */             
/* 231 */             this.mc.progressBar.setValue(this.mc.progressBar.getValue() + 1);
/* 232 */             InputStream fis = new FileInputStream(f);
/* 233 */             byte[] buffer = new byte[1024];
/* 234 */             MessageDigest complete = MessageDigest.getInstance("MD5");
/*     */ 
/*     */             
/*     */             for (;; i$++)
/* 238 */             { int numRead = fis.read(buffer);
/* 239 */               if (numRead > 0) {
/* 240 */                 complete.update(buffer, 0, numRead);
/*     */               }
/* 242 */               if (numRead == -1)
/* 243 */               { fis.close();
/* 244 */                 byte[] b = complete.digest();
/* 245 */                 String dname = f.getParent().replace(path, "").replace("\\", "/") + "/";
/* 246 */                 String hstr = "";
/* 247 */                 for (int i = 0; i < b.length; i++)
/* 248 */                   hstr = hstr + Integer.toString((b[i] & 0xFF) + 256, 16).substring(1); 
/* 249 */                 if (this.files.containsKey(dname)) {
/*     */                   
/* 251 */                   MyFiles myFiles = this.files.get(dname);
/* 252 */                   myFiles.addFile(f.getName(), hstr, "!");
/*     */                   
/*     */                   break;
/*     */                 } 
/* 256 */                 MyFiles mf = new MyFiles();
/* 257 */                 mf.addFile(f.getName(), hstr, "!");
/* 258 */                 this.files.put(dname, mf); } else { continue; }  } 
/*     */           }  }
/*     */         else { break; }
/*     */          i$++; }
/*     */     
/* 263 */     } catch (Exception e) {
/*     */       
/* 265 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sign() {
/*     */     try {
/* 273 */       FileInputStream keyfis = new FileInputStream(privkey);
/* 274 */       byte[] encKey = new byte[keyfis.available()];
/* 275 */       keyfis.read(encKey);
/* 276 */       keyfis.close();
/* 277 */       byte[] encpubkey = Base64.decode(encKey, 0, encKey.length);
/* 278 */       PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encpubkey);
/* 279 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 280 */       PrivateKey priv = keyFactory.generatePrivate(privateKeySpec);
/* 281 */       Signature dsa = Signature.getInstance("MD5withRSA");
/* 282 */       dsa.initSign(priv);
/* 283 */       FileInputStream fis = new FileInputStream(hash_patch);
/* 284 */       BufferedInputStream bufin = new BufferedInputStream(fis);
/* 285 */       byte[] buffer = new byte[1024];
/*     */       
/* 287 */       while (bufin.available() != 0) {
/*     */         
/* 289 */         int len = bufin.read(buffer);
/* 290 */         dsa.update(buffer, 0, len);
/*     */       } 
/* 292 */       bufin.close();
/* 293 */       byte[] realSig = dsa.sign();
/* 294 */       fos_patch.write("-----BEGIN ELEMENT SIGNATURE-----\n".getBytes());
/* 295 */       fos_patch.write(Base64.encodeBytes(realSig).getBytes());
/* 296 */       fos_patch.flush();
/*     */     }
/* 298 */     catch (Exception ex) {
/*     */       
/* 300 */       Logger.getLogger(FullListGen.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sign(File f) {
/*     */     try {
/* 308 */       FileInputStream keyfis = new FileInputStream(privkey);
/* 309 */       byte[] encKey = new byte[keyfis.available()];
/* 310 */       keyfis.read(encKey);
/* 311 */       keyfis.close();
/* 312 */       byte[] encpubkey = Base64.decode(encKey, 0, encKey.length);
/* 313 */       PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encpubkey);
/* 314 */       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
/* 315 */       PrivateKey priv = keyFactory.generatePrivate(privateKeySpec);
/* 316 */       Signature dsa = Signature.getInstance("MD5withRSA");
/* 317 */       dsa.initSign(priv);
/* 318 */       FileInputStream fis = new FileInputStream(f);
/* 319 */       BufferedInputStream bufin = new BufferedInputStream(fis);
/* 320 */       byte[] buffer = new byte[fis.available()];
/*     */       
/* 322 */       while (bufin.available() != 0) {
/*     */         
/* 324 */         int len = bufin.read(buffer);
/* 325 */         dsa.update(buffer, 0, len);
/*     */       } 
/* 327 */       bufin.close();
/* 328 */       byte[] realSig = dsa.sign();
/* 329 */       OutputStream fo = new FileOutputStream(f);
/* 330 */       fo.write(buffer);
/* 331 */       fo.write("-----BEGIN ELEMENT SIGNATURE-----\n".getBytes());
/* 332 */       fo.write(Base64.encodeBytes(realSig).getBytes());
/* 333 */       fo.flush();
/* 334 */       fo.close();
/*     */     }
/* 336 */     catch (Exception ex) {
/*     */       
/* 338 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void writePatch() throws Exception {
/* 344 */     for (String s : this.files.keySet()) {
/*     */       
/* 346 */       MyFiles m = this.files.get(s);
/* 347 */       boolean dir = true;
/* 348 */       for (String s2 : m.getFiles().keySet()) {
/*     */         
/* 350 */         String p = dir ? (s + s2) : s2;
/* 351 */         dir = false;
/* 352 */         MyFile file = m.getFiles().get(s2);
/* 353 */         fos_patch.write((file.getMark() + file.getHash() + " " + p + "\n").getBytes());
/*     */       } 
/*     */     } 
/* 356 */     fos_patch.flush();
/* 357 */     sign();
/*     */   }
/*     */ 
/*     */   
/*     */   private void fixFullList() throws Exception {
/* 362 */     if (hash_temp == null || !hash_temp.exists())
/*     */       return; 
/* 364 */     HashMap<String, MyFiles> files2 = new HashMap<String, MyFiles>();
/* 365 */     MyFiles mf = null;
/* 366 */     BufferedReader in = null;
/* 367 */     String line = "";
/* 368 */     String dname = "";
/* 369 */     String fname = "";
/* 370 */     String h_string = "";
/*     */     
/* 372 */     in = new BufferedReader(new FileReader(hash_temp));
/* 373 */     mf = null;
/* 374 */     line = in.readLine();
/* 375 */     String fLine = line.replace(version, AddVersion(version));
/* 376 */     dname = "";
/* 377 */     fname = "";
/* 378 */     h_string = "";
/* 379 */     while (!(line = in.readLine()).startsWith("-----BEGIN ELEMENT SIGNATURE-----")) {
/*     */       
/* 381 */       String[] str_m = line.split(" ");
/* 382 */       if (str_m[1].startsWith("/")) {
/*     */         
/* 384 */         if (mf != null)
/* 385 */           files2.put(dname, mf); 
/* 386 */         mf = new MyFiles();
/* 387 */         if (str_m[1].lastIndexOf("/") == 0) {
/* 388 */           dname = "/";
/*     */         } else {
/* 390 */           dname = str_m[1].substring(0, str_m[1].lastIndexOf("/") + 1);
/* 391 */         }  if (files2.containsKey(dname))
/* 392 */           mf = files2.get(dname); 
/*     */       } 
/* 394 */       fname = str_m[1].substring(str_m[1].lastIndexOf("/") + 1);
/* 395 */       h_string = str_m[0].substring(0);
/* 396 */       mf.addFile(fname, h_string, "");
/*     */     } 
/* 398 */     files2.put(dname, mf);
/* 399 */     in.close();
/*     */     
/* 401 */     for (String s : this.files.keySet()) {
/*     */       
/* 403 */       if (!files2.containsKey(s)) {
/*     */         
/* 405 */         mf = this.files.get(s);
/* 406 */         for (MyFile file : mf.getFiles().values())
/* 407 */           file.setMark("+"); 
/* 408 */         files2.put(s, mf);
/*     */         
/*     */         continue;
/*     */       } 
/* 412 */       MyFiles temp = this.files.get(s);
/* 413 */       MyFiles temp2 = files2.get(s);
/* 414 */       for (String s2 : temp.getFiles().keySet()) {
/*     */         
/* 416 */         if (!temp2.getFiles().containsKey(s2)) {
/*     */           
/* 418 */           MyFile myFile = temp.getFiles().get(s2);
/* 419 */           myFile.setMark("+");
/* 420 */           temp2.addFile(s2, myFile.getHash(), "");
/*     */           
/*     */           continue;
/*     */         } 
/* 424 */         MyFile file = temp.getFiles().get(s2);
/* 425 */         MyFile file2 = temp2.getFiles().get(s2);
/* 426 */         if (!file.getHash().equals(file2.getHash())) {
/* 427 */           file2.setHash(file.getHash());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 432 */     hash_temp.createNewFile();
/* 433 */     OutputStream fo = new FileOutputStream(hash_temp);
/* 434 */     fo.write((fLine + "\n").getBytes());
/* 435 */     for (String s : files2.keySet()) {
/*     */       
/* 437 */       MyFiles m = files2.get(s);
/* 438 */       boolean dir = true;
/* 439 */       for (String s2 : m.getFiles().keySet()) {
/*     */         
/* 441 */         String p = dir ? (s + s2) : s2;
/* 442 */         dir = false;
/* 443 */         MyFile file = m.getFiles().get(s2);
/* 444 */         fo.write((file.getHash() + " " + p + "\n").getBytes());
/*     */       } 
/*     */     } 
/* 447 */     fo.flush();
/* 448 */     fo.close();
/* 449 */     split();
/* 450 */     sign(hash_temp);
/* 451 */     for (int i = 0; i < 10; i++) {
/* 452 */       sign(hash[i]);
/*     */     }
/*     */   }
/*     */   
/*     */   private String AddVersion(String version) {
/* 457 */     String[] temp = version.split("/.");
/* 458 */     version = temp[0] + "." + (Integer.parseInt(temp[1]) + 1) + "." + temp[2];
/* 459 */     return version;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void split() {
/*     */     try {
/* 466 */       LineNumberReader reader = new LineNumberReader(new FileReader(hash_temp));
/* 467 */       reader.skip(Long.MAX_VALUE);
/* 468 */       int lines = reader.getLineNumber();
/* 469 */       reader.close();
/* 470 */       int lines_per_file = lines / 10;
/* 471 */       if (lines % 10 > 0)
/* 472 */         lines_per_file++; 
/* 473 */       int remain = lines - lines_per_file * 9;
/* 474 */       reader = new LineNumberReader(new FileReader(hash_temp));
/* 475 */       reader.readLine();
/* 476 */       for (int i = 0; i < 9; i++) {
/*     */         
/* 478 */         fos[i].write(("# " + AddVersion(version) + " " + lines_per_file + " " + "\n").getBytes());
/* 479 */         fos[i].flush();
/* 480 */         while (reader.getLineNumber() < lines_per_file * (i + 1))
/* 481 */           fos[i].write((reader.readLine() + "\n").getBytes()); 
/*     */       } 
/* 483 */       fos[9].write(("# " + AddVersion(version) + " " + remain + " " + "\n").getBytes());
/* 484 */       while (reader.getLineNumber() < remain + lines_per_file * 9)
/* 485 */         fos[9].write((reader.readLine() + "\n").getBytes()); 
/* 486 */       reader.close();
/*     */     
/*     */     }
/* 489 */     catch (Exception e) {
/*     */       
/* 491 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void pack() {
/*     */     try {
/* 499 */       for (int i = 0; i < 10; i++)
/*     */       {
/* 501 */         File newfile = new File(hash[i].getAbsolutePath() + ".z");
/* 502 */         newfile.createNewFile();
/* 503 */         InputStream fis = new FileInputStream(hash[i]);
/* 504 */         OutputStream fos2 = new FileOutputStream(newfile);
/* 505 */         byte[] buffer = new byte[(int)hash[i].length()];
/* 506 */         byte[] buffer2 = new byte[(int)hash[i].length()];
/* 507 */         ByteBuffer temp = ByteBuffer.allocate(4);
/* 508 */         temp.order(ByteOrder.LITTLE_ENDIAN);
/* 509 */         temp.putInt((int)hash[i].length());
/* 510 */         int compressedDataLength = (int)hash[i].length();
/* 511 */         fis.read(buffer);
/* 512 */         Deflater compresser = new Deflater(1, false);
/* 513 */         compresser.setInput(buffer);
/* 514 */         compresser.finish();
/* 515 */         compressedDataLength = compresser.deflate(buffer2);
/* 516 */         fos2.write(temp.array());
/* 517 */         fos2.write(buffer2, 0, compressedDataLength);
/* 518 */         fos2.flush();
/* 519 */         fos2.close();
/* 520 */         fis.close();
/* 521 */         hash[i].delete();
/*     */       }
/*     */     
/* 524 */     } catch (Exception e) {
/*     */       
/* 526 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanager\listgen\PatchListGen.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */