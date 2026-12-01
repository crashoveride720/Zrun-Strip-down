package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import android.util.AtomicFile;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C12103i {

    /* JADX INFO: renamed from: d */
    public static final Pattern f69112d = Pattern.compile("(?:wa1_[0-9a-f]{64}|[A-Za-z0-9_-]{1,64})\\.key");

    /* JADX INFO: renamed from: a */
    public final Context f69113a;

    /* JADX INFO: renamed from: b */
    public final File f69114b;

    /* JADX INFO: renamed from: c */
    public final String f69115c;

    public C12103i(Context context, WaEnvironment waEnvironment, boolean z10) {
        this.f69113a = context.getApplicationContext() == null ? context : context.getApplicationContext();
        File fileM66512a = AbstractC12096e0.m66512a(context, waEnvironment);
        this.f69114b = z10 ? new File(fileM66512a, "watchchat-license-v2") : fileM66512a;
        this.f69115c = (waEnvironment == WaEnvironment.TEST ? "watchchat.wa.native.db.v1" : "watchchat.wa.native.db.v1.production").concat(z10 ? ".license.v2" : "");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66534a(String str, String str2) {
        synchronized (C12103i.class) {
            m66532a(str);
            m66532a(str2);
            if (str.equals(str2)) {
                return;
            }
            if (!m66539e(str)) {
                throw new WaException(WaErrorCode.NOT_READY, "previous installation key is unavailable");
            }
            String strM66542h = m66542h(str);
            if (m66539e(str2)) {
                Charset charset = StandardCharsets.US_ASCII;
                if (!MessageDigest.isEqual(strM66542h.getBytes(charset), m66542h(str2).getBytes(charset))) {
                    throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "new slot already has a different installation key");
                }
                return;
            }
            byte[] bArr = new byte[32];
            for (int i10 = 0; i10 < 32; i10++) {
                int i11 = i10 * 2;
                try {
                    try {
                        bArr[i10] = (byte) Integer.parseInt(strM66542h.substring(i11, i11 + 2), 16);
                    } catch (Exception e10) {
                        throw new WaException(WaErrorCode.NOT_READY, "installation key migration failed", false, 0L, e10);
                    }
                } catch (Throwable th2) {
                    Arrays.fill(bArr, (byte) 0);
                    throw th2;
                }
            }
            File fileM66540f = m66540f(str2);
            if (!fileM66540f.getParentFile().isDirectory() && !fileM66540f.getParentFile().mkdirs()) {
                throw new IOException("installation key directory unavailable");
            }
            m66531a(fileM66540f, m66535a(str2, bArr));
            Arrays.fill(bArr, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m66536b(String str) {
        synchronized (C12103i.class) {
            m66537c(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m66537c(String str) {
        m66532a(str);
        File fileM66540f = m66540f(str);
        new AtomicFile(fileM66540f).delete();
        if (!fileM66540f.exists()) {
            if (!new File(fileM66540f.getPath() + ".bak").exists()) {
                if (!new File(fileM66540f.getPath() + ".new").exists()) {
                    try {
                        if (AbstractC12080T.m66471a(new File(this.f69114b, "watchchat-wa-native-keys"), f69112d, 61, 61)) {
                            return;
                        }
                        new C12081U(this.f69115c + ".rsa21", this.f69113a).m66473a();
                        return;
                    } catch (Exception e10) {
                        throw new WaException(WaErrorCode.NOT_READY, "cannot remove legacy WhatsApp database wrapping key", false, 0L, e10);
                    }
                }
            }
        }
        C0315s1.m1252a(WaErrorCode.NOT_READY, "cannot remove encrypted WhatsApp database key");
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m66538d(String str) {
        synchronized (C12103i.class) {
            m66532a(str);
            File fileM66540f = m66540f(str);
            if (!fileM66540f.isFile()) {
                if (!new File(fileM66540f.getPath() + ".bak").isFile()) {
                    return "";
                }
            }
            return m66542h(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX INFO: renamed from: e */
    public final synchronized boolean m66539e(String str) {
        boolean z10;
        m66532a(str);
        File fileM66540f = m66540f(str);
        if (fileM66540f.isFile()) {
            z10 = true;
        } else {
            if (new File(fileM66540f.getPath() + ".bak").isFile()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final File m66540f(String str) {
        return new File(new File(this.f69114b, "watchchat-wa-native-keys"), str + ".key");
    }

    /* JADX INFO: renamed from: g */
    public final synchronized String m66541g(String str) {
        String strM66542h;
        synchronized (C12103i.class) {
            strM66542h = m66542h(str);
        }
        return strM66542h;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[Catch: all -> 0x0071, Exception -> 0x0075, TryCatch #1 {all -> 0x0071, blocks: (B:3:0x000d, B:5:0x0015, B:8:0x0036, B:10:0x004e, B:12:0x0062, B:15:0x0069, B:16:0x0070, B:21:0x0079, B:38:0x0104, B:40:0x0107, B:41:0x0112, B:43:0x0115, B:44:0x012c, B:47:0x0135, B:48:0x013c, B:22:0x0082, B:23:0x0089, B:24:0x008a, B:26:0x0093, B:27:0x00a5, B:51:0x0141, B:52:0x014d), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5 A[Catch: all -> 0x0071, Exception -> 0x0075, TRY_LEAVE, TryCatch #1 {all -> 0x0071, blocks: (B:3:0x000d, B:5:0x0015, B:8:0x0036, B:10:0x004e, B:12:0x0062, B:15:0x0069, B:16:0x0070, B:21:0x0079, B:38:0x0104, B:40:0x0107, B:41:0x0112, B:43:0x0115, B:44:0x012c, B:47:0x0135, B:48:0x013c, B:22:0x0082, B:23:0x0089, B:24:0x008a, B:26:0x0093, B:27:0x00a5, B:51:0x0141, B:52:0x014d), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e0 A[Catch: all -> 0x00fc, Exception -> 0x00ff, TRY_LEAVE, TryCatch #4 {Exception -> 0x00ff, all -> 0x00fc, blocks: (B:28:0x00c6, B:30:0x00e0), top: B:58:0x00c6 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00e0, please report this as an issue */
    /* JADX INFO: renamed from: h */
    public final String m66542h(String str) throws Throwable {
        Exception exc;
        Throwable th2;
        byte[] bArrM66474a;
        byte[] bArrM66533a;
        byte[] bArrM66479a;
        byte[] bArr;
        m66532a(str);
        File fileM66540f = m66540f(str);
        try {
            try {
                if (fileM66540f.isFile()) {
                    bArrM66533a = m66533a(fileM66540f);
                    if (bArrM66533a[0] == 1) {
                        bArrM66479a = AbstractC12083W.m66479a(this.f69115c, Arrays.copyOfRange(bArrM66533a, 1, bArrM66533a.length), str.getBytes(StandardCharsets.US_ASCII));
                    } else {
                        bArrM66474a = new C12081U(this.f69115c + ".rsa21", this.f69113a).m66474a(Arrays.copyOfRange(bArrM66533a, 1, bArrM66533a.length));
                        m66531a(fileM66540f, m66535a(str, bArrM66474a));
                        if (!AbstractC12080T.m66471a(new File(this.f69114b, "watchchat-wa-native-keys"), f69112d, 61, 61)) {
                            new C12081U(this.f69115c + ".rsa21", this.f69113a).m66473a();
                        }
                        bArrM66479a = bArrM66474a;
                    }
                    bArr = bArrM66479a;
                } else {
                    if (new File(fileM66540f.getPath() + ".bak").isFile()) {
                        bArrM66533a = m66533a(fileM66540f);
                        if (bArrM66533a[0] == 1) {
                            bArrM66479a = AbstractC12083W.m66479a(this.f69115c, Arrays.copyOfRange(bArrM66533a, 1, bArrM66533a.length), str.getBytes(StandardCharsets.US_ASCII));
                        } else {
                            bArrM66474a = new C12081U(this.f69115c + ".rsa21", this.f69113a).m66474a(Arrays.copyOfRange(bArrM66533a, 1, bArrM66533a.length));
                            try {
                                m66531a(fileM66540f, m66535a(str, bArrM66474a));
                                if (!AbstractC12080T.m66471a(new File(this.f69114b, "watchchat-wa-native-keys"), f69112d, 61, 61)) {
                                    new C12081U(this.f69115c + ".rsa21", this.f69113a).m66473a();
                                }
                                bArrM66479a = bArrM66474a;
                            } catch (Exception e10) {
                                exc = e10;
                                throw new WaException(WaErrorCode.NOT_READY, "encrypted WhatsApp database key is unavailable; local re-pair may be required", false, 0L, exc);
                            } catch (Throwable th3) {
                                th2 = th3;
                                if (bArrM66474a == null) {
                                    throw th2;
                                }
                                Arrays.fill(bArrM66474a, (byte) 0);
                                throw th2;
                            }
                        }
                        bArr = bArrM66479a;
                    } else {
                        if (new File(new File(this.f69114b, "watchchat-wa-native-poc"), str.concat(".sqlite")).exists()) {
                            throw new IOException("existing database has no encryption key; re-pair required");
                        }
                        bArr = new byte[32];
                        new SecureRandom().nextBytes(bArr);
                        File parentFile = fileM66540f.getParentFile();
                        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                            throw new IOException("cannot create database key directory");
                        }
                        m66531a(fileM66540f, m66535a(str, bArr));
                    }
                }
                if (bArr.length != 32) {
                    throw new IOException("invalid database key size");
                }
                char[] cArr = new char[64];
                char[] charArray = "0123456789abcdef".toCharArray();
                for (int i10 = 0; i10 < bArr.length; i10++) {
                    int i11 = i10 * 2;
                    byte b10 = bArr[i10];
                    cArr[i11] = charArray[(b10 >>> 4) & 15];
                    cArr[i11 + 1] = charArray[b10 & 15];
                }
                String str2 = new String(cArr);
                Arrays.fill(bArr, (byte) 0);
                return str2;
            } catch (Throwable th4) {
                th2 = th4;
                bArrM66474a = null;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66532a(String str) {
        if (str == null || !(str.matches("wa1_[0-9a-f]{64}") || str.matches("[A-Za-z0-9_-]{1,64}"))) {
            C16412h0.m82600a("invalid account slot");
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m66535a(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        byte[] bArrM66480b = AbstractC12083W.m66480b(this.f69115c, bArr, str.getBytes(StandardCharsets.US_ASCII));
        if (bArrM66480b.length != 60) {
            C2923a0.m12816a("invalid wrapped database key size");
            return null;
        }
        byte[] bArr2 = new byte[61];
        bArr2[0] = 1;
        System.arraycopy(bArrM66480b, 0, bArr2, 1, bArrM66480b.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m66533a(File file) throws IOException {
        int i10;
        FileInputStream fileInputStreamOpenRead = new AtomicFile(file).openRead();
        try {
            int i11 = fileInputStreamOpenRead.read();
            int i12 = 1;
            if (i11 == 1) {
                i10 = 61;
            } else {
                i10 = i11 == 2 ? BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED : -1;
            }
            if (i10 < 0) {
                throw new IOException("invalid wrapped database key version");
            }
            byte[] bArr = new byte[i10];
            bArr[0] = (byte) i11;
            while (i12 < i10) {
                int i13 = fileInputStreamOpenRead.read(bArr, i12, i10 - i12);
                if (i13 < 0) {
                    break;
                }
                i12 += i13;
            }
            if (i12 == i10 && fileInputStreamOpenRead.read() == -1) {
                fileInputStreamOpenRead.close();
                return bArr;
            }
            throw new IOException("invalid wrapped database key length");
        } catch (Throwable th2) {
            if (fileInputStreamOpenRead != null) {
                try {
                    fileInputStreamOpenRead.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66531a(File file, byte[] bArr) throws IOException {
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (IOException | RuntimeException e10) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e10;
        }
    }
}
