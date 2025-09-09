/*      */ package upmanager.util;
/*      */ 
/*      */ import java.io.BufferedReader;
/*      */ import java.io.ByteArrayInputStream;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.FilterInputStream;
/*      */ import java.io.FilterOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStreamReader;
/*      */ import java.io.ObjectInputStream;
/*      */ import java.io.ObjectOutputStream;
/*      */ import java.io.Serializable;
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.util.zip.GZIPInputStream;
/*      */ import java.util.zip.GZIPOutputStream;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Base64
/*      */ {
/*      */   public static final int NO_OPTIONS = 0;
/*      */   public static final int ENCODE = 1;
/*      */   public static final int DECODE = 0;
/*      */   public static final int GZIP = 2;
/*      */   public static final int DONT_BREAK_LINES = 8;
/*      */   private static final int MAX_LINE_LENGTH = 76;
/*      */   private static final byte EQUALS_SIGN = 61;
/*      */   private static final byte NEW_LINE = 10;
/*      */   private static final String PREFERRED_ENCODING = "UTF-8";
/*      */   private static final byte[] ALPHABET;
/*   60 */   private static final byte[] _NATIVE_ALPHABET = new byte[] { 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47 };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static final byte[] DECODABET;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final byte WHITE_SPACE_ENC = -5;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static final byte EQUALS_SIGN_ENC = -1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*      */     byte[] arrayOfByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void main(String[] args) throws IOException {
/*  129 */     BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
/*  130 */     System.out.print("Enter String to encode: ");
/*  131 */     System.out.println(encodeBytes(bf.readLine().getBytes()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/*      */     try {
/*  140 */       arrayOfByte = (new String("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/")).getBytes("UTF-8");
/*      */     }
/*  142 */     catch (UnsupportedEncodingException use) {
/*      */       
/*  144 */       arrayOfByte = _NATIVE_ALPHABET;
/*      */     } 
/*  146 */     ALPHABET = arrayOfByte;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  153 */     DECODABET = new byte[] { -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9 };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static byte[] encode3to4(byte[] b4, byte[] threeBytes, int numSigBytes) {
/*  342 */     encode3to4(threeBytes, 0, numSigBytes, b4, 0);
/*  343 */     return b4;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static byte[] encode3to4(byte[] source, int srcOffset, int numSigBytes, byte[] destination, int destOffset) {
/*  380 */     int inBuff = ((numSigBytes > 0) ? (source[srcOffset] << 24 >>> 8) : 0) | ((numSigBytes > 1) ? (source[srcOffset + 1] << 24 >>> 16) : 0) | ((numSigBytes > 2) ? (source[srcOffset + 2] << 24 >>> 24) : 0);
/*      */     
/*  382 */     switch (numSigBytes) {
/*      */       
/*      */       case 3:
/*  385 */         destination[destOffset] = ALPHABET[inBuff >>> 18];
/*  386 */         destination[destOffset + 1] = ALPHABET[inBuff >>> 12 & 0x3F];
/*  387 */         destination[destOffset + 2] = ALPHABET[inBuff >>> 6 & 0x3F];
/*  388 */         destination[destOffset + 3] = ALPHABET[inBuff & 0x3F];
/*  389 */         return destination;
/*      */       
/*      */       case 2:
/*  392 */         destination[destOffset] = ALPHABET[inBuff >>> 18];
/*  393 */         destination[destOffset + 1] = ALPHABET[inBuff >>> 12 & 0x3F];
/*  394 */         destination[destOffset + 2] = ALPHABET[inBuff >>> 6 & 0x3F];
/*  395 */         destination[destOffset + 3] = 61;
/*  396 */         return destination;
/*      */       
/*      */       case 1:
/*  399 */         destination[destOffset] = ALPHABET[inBuff >>> 18];
/*  400 */         destination[destOffset + 1] = ALPHABET[inBuff >>> 12 & 0x3F];
/*  401 */         destination[destOffset + 2] = 61;
/*  402 */         destination[destOffset + 3] = 61;
/*  403 */         return destination;
/*      */     } 
/*      */     
/*  406 */     return destination;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeObject(Serializable serializableObject) {
/*  423 */     return encodeObject(serializableObject, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeObject(Serializable serializableObject, int options) {
/*  452 */     ByteArrayOutputStream baos = null;
/*  453 */     java.io.OutputStream b64os = null;
/*  454 */     ObjectOutputStream oos = null;
/*  455 */     GZIPOutputStream gzos = null;
/*      */ 
/*      */     
/*  458 */     int gzip = options & 0x2;
/*  459 */     int dontBreakLines = options & 0x8;
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  464 */       baos = new ByteArrayOutputStream();
/*  465 */       b64os = new OutputStream(baos, 0x1 | dontBreakLines);
/*      */ 
/*      */       
/*  468 */       if (gzip == 2) {
/*      */         
/*  470 */         gzos = new GZIPOutputStream(b64os);
/*  471 */         oos = new ObjectOutputStream(gzos);
/*      */       } else {
/*      */         
/*  474 */         oos = new ObjectOutputStream(b64os);
/*      */       } 
/*  476 */       oos.writeObject(serializableObject);
/*      */     }
/*  478 */     catch (IOException e) {
/*      */       
/*  480 */       e.printStackTrace();
/*  481 */       return null;
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  487 */         if (oos != null) {
/*  488 */           oos.close();
/*      */         }
/*  490 */       } catch (Exception e) {}
/*      */ 
/*      */       
/*      */       try {
/*  494 */         if (gzos != null) {
/*  495 */           gzos.close();
/*      */         }
/*  497 */       } catch (Exception e) {}
/*      */ 
/*      */       
/*      */       try {
/*  501 */         if (b64os != null) {
/*  502 */           b64os.close();
/*      */         }
/*  504 */       } catch (Exception e) {}
/*      */ 
/*      */       
/*      */       try {
/*  508 */         if (baos != null) {
/*  509 */           baos.close();
/*      */         }
/*  511 */       } catch (Exception e) {}
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  518 */       if (baos != null)
/*  519 */         return new String(baos.toByteArray(), "UTF-8"); 
/*  520 */       return null;
/*      */     }
/*  522 */     catch (UnsupportedEncodingException uue) {
/*      */       
/*  524 */       if (baos != null)
/*  525 */         return new String(baos.toByteArray()); 
/*  526 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeBytes(byte[] source) {
/*  540 */     return encodeBytes(source, 0, source.length, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeBytes(byte[] source, int options) {
/*  565 */     return encodeBytes(source, 0, source.length, options);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeBytes(byte[] source, int off, int len) {
/*  579 */     return encodeBytes(source, off, len, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String encodeBytes(byte[] source, int off, int len, int options) {
/*  608 */     int dontBreakLines = options & 0x8;
/*  609 */     int gzip = options & 0x2;
/*      */ 
/*      */     
/*  612 */     if (gzip == 2) {
/*      */       
/*  614 */       ByteArrayOutputStream baos = null;
/*  615 */       GZIPOutputStream gzos = null;
/*  616 */       OutputStream b64os = null;
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/*  621 */         baos = new ByteArrayOutputStream();
/*  622 */         b64os = new OutputStream(baos, 0x1 | dontBreakLines);
/*  623 */         gzos = new GZIPOutputStream(b64os);
/*      */         
/*  625 */         gzos.write(source, off, len);
/*  626 */         gzos.close();
/*      */       }
/*  628 */       catch (IOException iOException) {
/*      */         
/*  630 */         iOException.printStackTrace();
/*  631 */         return null;
/*      */       } finally {
/*      */ 
/*      */         
/*      */         try {
/*      */           
/*  637 */           if (gzos != null) {
/*  638 */             gzos.close();
/*      */           }
/*  640 */         } catch (Exception exception) {}
/*      */ 
/*      */         
/*      */         try {
/*  644 */           if (b64os != null) {
/*  645 */             b64os.close();
/*      */           }
/*  647 */         } catch (Exception exception) {}
/*      */ 
/*      */         
/*      */         try {
/*  651 */           if (baos != null) {
/*  652 */             baos.close();
/*      */           }
/*  654 */         } catch (Exception exception) {}
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/*  661 */         if (baos != null)
/*  662 */           return new String(baos.toByteArray(), "UTF-8"); 
/*  663 */         return null;
/*      */       }
/*  665 */       catch (UnsupportedEncodingException uue) {
/*      */         
/*  667 */         if (baos != null)
/*  668 */           return new String(baos.toByteArray()); 
/*  669 */         return null;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  674 */     boolean breakLines = (dontBreakLines == 0);
/*      */     
/*  676 */     int len43 = len * 4 / 3;
/*  677 */     byte[] outBuff = new byte[len43 + ((len % 3 > 0) ? 4 : 0) + (breakLines ? (len43 / 76) : 0)];
/*      */     
/*  679 */     int d = 0;
/*  680 */     int e = 0;
/*  681 */     int len2 = len - 2;
/*  682 */     int lineLength = 0;
/*  683 */     for (; d < len2; d += 3, e += 4) {
/*      */       
/*  685 */       encode3to4(source, d + off, 3, outBuff, e);
/*      */       
/*  687 */       lineLength += 4;
/*  688 */       if (breakLines && lineLength == 76) {
/*      */         
/*  690 */         outBuff[e + 4] = 10;
/*  691 */         e++;
/*  692 */         lineLength = 0;
/*      */       } 
/*      */     } 
/*      */     
/*  696 */     if (d < len) {
/*      */       
/*  698 */       encode3to4(source, d + off, len - d, outBuff, e);
/*  699 */       e += 4;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  705 */       return new String(outBuff, 0, e, "UTF-8");
/*      */     }
/*  707 */     catch (UnsupportedEncodingException uue) {
/*      */       
/*  709 */       return new String(outBuff, 0, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static int decode4to3(byte[] source, int srcOffset, byte[] destination, int destOffset) {
/*  762 */     if (source[srcOffset + 2] == 61) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  767 */       int outBuff = (DECODABET[source[srcOffset]] & 0xFF) << 18 | (DECODABET[source[srcOffset + 1]] & 0xFF) << 12;
/*      */       
/*  769 */       destination[destOffset] = (byte)(outBuff >>> 16);
/*  770 */       return 1;
/*      */     } 
/*      */ 
/*      */     
/*  774 */     if (source[srcOffset + 3] == 61) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  780 */       int outBuff = (DECODABET[source[srcOffset]] & 0xFF) << 18 | (DECODABET[source[srcOffset + 1]] & 0xFF) << 12 | (DECODABET[source[srcOffset + 2]] & 0xFF) << 6;
/*      */       
/*  782 */       destination[destOffset] = (byte)(outBuff >>> 16);
/*  783 */       destination[destOffset + 1] = (byte)(outBuff >>> 8);
/*  784 */       return 2;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  794 */       int outBuff = (DECODABET[source[srcOffset]] & 0xFF) << 18 | (DECODABET[source[srcOffset + 1]] & 0xFF) << 12 | (DECODABET[source[srcOffset + 2]] & 0xFF) << 6 | DECODABET[source[srcOffset + 3]] & 0xFF;
/*      */       
/*  796 */       destination[destOffset] = (byte)(outBuff >> 16);
/*  797 */       destination[destOffset + 1] = (byte)(outBuff >> 8);
/*  798 */       destination[destOffset + 2] = (byte)outBuff;
/*      */       
/*  800 */       return 3;
/*      */     }
/*  802 */     catch (Exception e) {
/*      */       
/*  804 */       System.out.println("" + source[srcOffset] + ": " + DECODABET[source[srcOffset]]);
/*  805 */       System.out.println("" + source[srcOffset + 1] + ": " + DECODABET[source[srcOffset + 1]]);
/*  806 */       System.out.println("" + source[srcOffset + 2] + ": " + DECODABET[source[srcOffset + 2]]);
/*  807 */       System.out.println("" + source[srcOffset + 3] + ": " + DECODABET[source[srcOffset + 3]]);
/*  808 */       return -1;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decode(byte[] source, int off, int len) {
/*  825 */     int len34 = len * 3 / 4;
/*  826 */     byte[] outBuff = new byte[len34];
/*  827 */     int outBuffPosn = 0;
/*      */     
/*  829 */     byte[] b4 = new byte[4];
/*  830 */     int b4Posn = 0;
/*  831 */     int i = 0;
/*  832 */     byte sbiCrop = 0;
/*  833 */     byte sbiDecode = 0;
/*  834 */     for (i = off; i < off + len; i++) {
/*      */       
/*  836 */       sbiCrop = (byte)(source[i] & Byte.MAX_VALUE);
/*  837 */       sbiDecode = DECODABET[sbiCrop];
/*      */       
/*  839 */       if (sbiDecode >= -5) {
/*      */         
/*  841 */         if (sbiDecode >= -1)
/*      */         {
/*  843 */           b4[b4Posn++] = sbiCrop;
/*  844 */           if (b4Posn > 3)
/*      */           {
/*  846 */             outBuffPosn += decode4to3(b4, 0, outBuff, outBuffPosn);
/*  847 */             b4Posn = 0;
/*      */ 
/*      */             
/*  850 */             if (sbiCrop == 61) {
/*      */               break;
/*      */             }
/*      */           }
/*      */         
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/*  859 */         System.err.println("Bad Base64 input character at " + i + ": " + source[i] + "(decimal)");
/*  860 */         return null;
/*      */       } 
/*      */     } 
/*      */     
/*  864 */     byte[] out = new byte[outBuffPosn];
/*  865 */     System.arraycopy(outBuff, 0, out, 0, outBuffPosn);
/*  866 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static byte[] decode(String s) {
/*      */     try {
/*  882 */       arrayOfByte = s.getBytes("UTF-8");
/*      */     }
/*  884 */     catch (UnsupportedEncodingException uee) {
/*      */       
/*  886 */       arrayOfByte = s.getBytes();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  891 */     byte[] arrayOfByte = decode(arrayOfByte, 0, arrayOfByte.length);
/*      */ 
/*      */ 
/*      */     
/*  895 */     if (arrayOfByte.length >= 2) {
/*      */       
/*  897 */       int head = arrayOfByte[0] & 0xFF | arrayOfByte[1] << 8 & 0xFF00;
/*  898 */       if (arrayOfByte.length >= 4 && 35615 == head) {
/*      */ 
/*      */         
/*  901 */         ByteArrayInputStream bais = null;
/*  902 */         GZIPInputStream gzis = null;
/*  903 */         ByteArrayOutputStream baos = null;
/*  904 */         byte[] buffer = new byte[2048];
/*  905 */         int length = 0;
/*      */ 
/*      */         
/*      */         try {
/*  909 */           baos = new ByteArrayOutputStream();
/*  910 */           bais = new ByteArrayInputStream(arrayOfByte);
/*  911 */           gzis = new GZIPInputStream(bais);
/*      */           
/*  913 */           while ((length = gzis.read(buffer)) >= 0) {
/*  914 */             baos.write(buffer, 0, length);
/*      */           }
/*      */           
/*  917 */           arrayOfByte = baos.toByteArray();
/*      */         
/*      */         }
/*  920 */         catch (IOException e) {
/*      */ 
/*      */         
/*      */         } finally {
/*      */ 
/*      */           
/*      */           try {
/*      */             
/*  928 */             if (baos != null) {
/*  929 */               baos.close();
/*      */             }
/*  931 */           } catch (Exception e) {}
/*      */ 
/*      */           
/*      */           try {
/*  935 */             if (gzis != null) {
/*  936 */               gzis.close();
/*      */             }
/*  938 */           } catch (Exception e) {}
/*      */ 
/*      */           
/*      */           try {
/*  942 */             if (bais != null) {
/*  943 */               bais.close();
/*      */             }
/*  945 */           } catch (Exception e) {}
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  952 */     return arrayOfByte;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Object decodeToObject(String encodedObject) {
/*  966 */     byte[] objBytes = decode(encodedObject);
/*      */     
/*  968 */     ByteArrayInputStream bais = null;
/*  969 */     ObjectInputStream ois = null;
/*  970 */     Object obj = null;
/*      */ 
/*      */     
/*      */     try {
/*  974 */       bais = new ByteArrayInputStream(objBytes);
/*  975 */       ois = new ObjectInputStream(bais);
/*      */       
/*  977 */       obj = ois.readObject();
/*      */     }
/*  979 */     catch (IOException e) {
/*      */       
/*  981 */       e.printStackTrace();
/*      */     }
/*  983 */     catch (ClassNotFoundException e) {
/*      */       
/*  985 */       e.printStackTrace();
/*      */     } finally {
/*      */ 
/*      */       
/*      */       try {
/*      */         
/*  991 */         if (bais != null) {
/*  992 */           bais.close();
/*      */         }
/*  994 */       } catch (Exception e) {}
/*      */ 
/*      */       
/*      */       try {
/*  998 */         if (ois != null) {
/*  999 */           ois.close();
/*      */         }
/* 1001 */       } catch (Exception e) {}
/*      */     } 
/*      */ 
/*      */     
/* 1005 */     return obj;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class InputStream
/*      */     extends FilterInputStream
/*      */   {
/*      */     private boolean encode;
/*      */ 
/*      */ 
/*      */     
/*      */     private int position;
/*      */ 
/*      */     
/*      */     private byte[] buffer;
/*      */ 
/*      */     
/*      */     private int bufferLength;
/*      */ 
/*      */     
/*      */     private int numSigBytes;
/*      */ 
/*      */     
/*      */     private int lineLength;
/*      */ 
/*      */     
/*      */     private boolean breakLines;
/*      */ 
/*      */ 
/*      */     
/*      */     public InputStream(java.io.InputStream in) {
/* 1038 */       this(in, 0);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public InputStream(java.io.InputStream in, int options) {
/* 1064 */       super(in);
/*      */       
/* 1066 */       this.breakLines = ((options & 0x8) != 8);
/* 1067 */       this.encode = ((options & 0x1) == 1);
/* 1068 */       this.bufferLength = this.encode ? 4 : 3;
/* 1069 */       this.buffer = new byte[this.bufferLength];
/* 1070 */       this.position = -1;
/* 1071 */       this.lineLength = 0;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int read() throws IOException {
/* 1085 */       if (this.position < 0) {
/* 1086 */         if (this.encode) {
/*      */           
/* 1088 */           byte[] b3 = new byte[3];
/* 1089 */           int numBinaryBytes = 0;
/* 1090 */           for (int i = 0; i < 3; i++) {
/*      */             
/*      */             try {
/* 1093 */               int b = this.in.read();
/*      */ 
/*      */               
/* 1096 */               if (b >= 0)
/*      */               {
/* 1098 */                 b3[i] = (byte)b;
/* 1099 */                 numBinaryBytes++;
/*      */               }
/*      */             
/*      */             }
/* 1103 */             catch (IOException e) {
/*      */ 
/*      */               
/* 1106 */               if (i == 0) {
/* 1107 */                 throw e;
/*      */               }
/*      */             } 
/*      */           } 
/* 1111 */           if (numBinaryBytes > 0) {
/*      */             
/* 1113 */             Base64.encode3to4(b3, 0, numBinaryBytes, this.buffer, 0);
/* 1114 */             this.position = 0;
/* 1115 */             this.numSigBytes = 4;
/*      */           } else {
/*      */             
/* 1118 */             return -1;
/*      */           }
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 1124 */           byte[] b4 = new byte[4];
/* 1125 */           int i = 0;
/* 1126 */           for (i = 0; i < 4; i++) {
/*      */ 
/*      */             
/* 1129 */             int b = 0;
/*      */             do {
/* 1131 */               b = this.in.read();
/* 1132 */             } while (b >= 0 && Base64.DECODABET[b & 0x7F] <= -5);
/*      */             
/* 1134 */             if (b < 0) {
/*      */               break;
/*      */             }
/* 1137 */             b4[i] = (byte)b;
/*      */           } 
/*      */           
/* 1140 */           if (i == 4) {
/*      */             
/* 1142 */             this.numSigBytes = Base64.decode4to3(b4, 0, this.buffer, 0);
/* 1143 */             this.position = 0;
/*      */           } else {
/* 1145 */             if (i == 0) {
/* 1146 */               return -1;
/*      */             }
/*      */             
/* 1149 */             throw new IOException("Improperly padded Base64 input.");
/*      */           } 
/*      */         } 
/*      */       }
/*      */       
/* 1154 */       if (this.position >= 0) {
/*      */ 
/*      */         
/* 1157 */         if (this.position >= this.numSigBytes) {
/* 1158 */           return -1;
/*      */         }
/* 1160 */         if (this.encode && this.breakLines && this.lineLength >= 76) {
/*      */           
/* 1162 */           this.lineLength = 0;
/* 1163 */           return 10;
/*      */         } 
/* 1165 */         this.lineLength++;
/*      */ 
/*      */ 
/*      */         
/* 1169 */         int b = this.buffer[this.position++];
/*      */         
/* 1171 */         if (this.position >= this.bufferLength) {
/* 1172 */           this.position = -1;
/*      */         }
/* 1174 */         return b & 0xFF;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1180 */       throw new IOException("Error in Base64 code reading stream.");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int read(byte[] dest, int off, int len) throws IOException {
/*      */       int i;
/* 1201 */       for (i = 0; i < len; i++) {
/*      */         
/* 1203 */         int b = read();
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1208 */         if (b >= 0)
/* 1209 */         { dest[off + i] = (byte)b; }
/* 1210 */         else { if (i == 0)
/* 1211 */             return -1; 
/*      */           break; }
/*      */       
/*      */       } 
/* 1215 */       return i;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class OutputStream
/*      */     extends FilterOutputStream
/*      */   {
/*      */     private boolean encode;
/*      */ 
/*      */     
/*      */     private int position;
/*      */ 
/*      */     
/*      */     private byte[] buffer;
/*      */ 
/*      */     
/*      */     private int bufferLength;
/*      */ 
/*      */     
/*      */     private int lineLength;
/*      */ 
/*      */     
/*      */     private boolean breakLines;
/*      */ 
/*      */     
/*      */     private byte[] b4;
/*      */ 
/*      */     
/*      */     private boolean suspendEncoding;
/*      */ 
/*      */ 
/*      */     
/*      */     public OutputStream(java.io.OutputStream out) {
/* 1251 */       this(out, 1);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public OutputStream(java.io.OutputStream out, int options) {
/* 1276 */       super(out);
/*      */       
/* 1278 */       this.breakLines = ((options & 0x8) != 8);
/* 1279 */       this.encode = ((options & 0x1) == 1);
/* 1280 */       this.bufferLength = this.encode ? 3 : 4;
/* 1281 */       this.buffer = new byte[this.bufferLength];
/* 1282 */       this.position = 0;
/* 1283 */       this.lineLength = 0;
/* 1284 */       this.suspendEncoding = false;
/* 1285 */       this.b4 = new byte[4];
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void write(int theByte) throws IOException {
/* 1304 */       if (this.suspendEncoding) {
/*      */         
/* 1306 */         this.out.write(theByte);
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/* 1311 */       if (this.encode) {
/*      */         
/* 1313 */         this.buffer[this.position++] = (byte)theByte;
/* 1314 */         if (this.position >= this.bufferLength)
/*      */         {
/* 1316 */           this.out.write(Base64.encode3to4(this.b4, this.buffer, this.bufferLength));
/*      */           
/* 1318 */           this.lineLength += 4;
/* 1319 */           if (this.breakLines && this.lineLength >= 76) {
/*      */             
/* 1321 */             this.out.write(10);
/* 1322 */             this.lineLength = 0;
/*      */           } 
/*      */           
/* 1325 */           this.position = 0;
/*      */         }
/*      */       
/*      */       }
/* 1329 */       else if (Base64.DECODABET[theByte & 0x7F] > -5) {
/*      */         
/* 1331 */         this.buffer[this.position++] = (byte)theByte;
/* 1332 */         if (this.position >= this.bufferLength)
/*      */         {
/* 1334 */           int len = Base64.decode4to3(this.buffer, 0, this.b4, 0);
/* 1335 */           this.out.write(this.b4, 0, len);
/*      */           
/* 1337 */           this.position = 0;
/*      */         }
/*      */       
/* 1340 */       } else if (Base64.DECODABET[theByte & 0x7F] != -5) {
/* 1341 */         throw new IOException("Invalid character in Base64 data.");
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void write(byte[] theBytes, int off, int len) throws IOException {
/* 1357 */       if (this.suspendEncoding) {
/*      */         
/* 1359 */         this.out.write(theBytes, off, len);
/*      */         
/*      */         return;
/*      */       } 
/* 1363 */       for (int i = 0; i < len; i++) {
/* 1364 */         write(theBytes[off + i]);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void flushBase64() throws IOException {
/* 1374 */       if (this.position > 0) {
/* 1375 */         if (this.encode) {
/*      */           
/* 1377 */           this.out.write(Base64.encode3to4(this.b4, this.buffer, this.position));
/* 1378 */           this.position = 0;
/*      */         } else {
/*      */           
/* 1381 */           throw new IOException("Base64 input not properly padded.");
/*      */         } 
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void close() throws IOException {
/* 1394 */       flushBase64();
/*      */ 
/*      */ 
/*      */       
/* 1398 */       super.close();
/*      */       
/* 1400 */       this.buffer = null;
/* 1401 */       this.out = null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void suspendEncoding() throws IOException {
/* 1413 */       flushBase64();
/* 1414 */       this.suspendEncoding = true;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void resumeEncoding() {
/* 1426 */       this.suspendEncoding = false;
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\cpw\FWUpdateManager.jar\\upmanage\\util\Base64.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */