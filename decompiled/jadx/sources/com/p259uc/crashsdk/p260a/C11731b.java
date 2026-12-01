package com.p259uc.crashsdk.p260a;

import com.baidu.location.BDLocation;
import com.jieli.jl_rcsp.constant.Command;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.uc.crashsdk.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C11731b {

    /* JADX INFO: renamed from: a */
    private static final int[] f66478a = {WebSocketProtocol.PAYLOAD_SHORT, 147, 115, Command.CMD_PHONE_NUMBER_PLAY_MODE, 101, 198, 215, 134};

    /* JADX INFO: renamed from: b */
    private static final int[] f66479b = {125, 185, 233, 226, 129, 142, 151, 176};

    /* JADX INFO: renamed from: c */
    private static final int[] f66480c = {238, 185, 233, 179, 129, 142, 151, BDLocation.TypeServerError};

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = com.p259uc.crashsdk.p260a.C11736g.m64036e(r0);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m63973a(String str, String str2, boolean z10) {
        byte[] bArrM64036e;
        String str3;
        boolean z11;
        String strConcat;
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z12;
        if (z10 && !C11736g.m64023a(str)) {
            File file = new File(str);
            if (file.exists() && file.length() <= 3145728 && bArrM64036e != null && bArrM64036e.length > 0) {
                boolean z13 = true;
                if (z10) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(bArrM64036e);
                                byteArrayOutputStream.flush();
                                C11736g.m64016a(byteArrayOutputStream);
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    C11736g.m64018a(th2);
                                    C11736g.m64016a(byteArrayOutputStream);
                                } catch (Throwable th4) {
                                    C11736g.m64016a(byteArrayOutputStream);
                                    C11736g.m64016a(gZIPOutputStream);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            gZIPOutputStream = null;
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        gZIPOutputStream = null;
                        th2 = th6;
                        byteArrayOutputStream = null;
                    }
                    C11736g.m64016a(gZIPOutputStream);
                    try {
                        bArrM64036e = byteArrayOutputStream.toByteArray();
                        z12 = true;
                    } catch (Throwable th7) {
                        C11736g.m64018a(th7);
                        z12 = false;
                    }
                    if (z12 && bArrM64036e != null && bArrM64036e.length > 0) {
                        str3 = str + str2;
                        z11 = true;
                    }
                } else {
                    str3 = str;
                    z11 = false;
                }
                if (z11) {
                    if (str3.equals(file.getName())) {
                        strConcat = str3.concat(".tmp");
                    } else {
                        strConcat = str3;
                        z13 = false;
                    }
                    File file2 = new File(strConcat);
                    if (C11736g.m64022a(file2, bArrM64036e)) {
                        if (z13) {
                            file.delete();
                            file2.renameTo(file);
                        }
                        return str3;
                    }
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m63976b(byte[] bArr, int[] iArr) {
        if (bArr != null && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            try {
                byte[] bArr2 = new byte[length + 2];
                byte b10 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    byte b11 = bArr[i10];
                    bArr2[i10] = (byte) (iArr[i10 % 8] ^ b11);
                    b10 = (byte) (b10 ^ b11);
                }
                bArr2[length] = (byte) (iArr[0] ^ b10);
                bArr2[length + 1] = (byte) (iArr[1] ^ b10);
                return bArr2;
            } catch (Exception e10) {
                C11736g.m64018a(e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m63972a(String str) throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream3.read(bArr);
                C11736g.m64016a(fileInputStream3);
                byte[] bArrM63975a = m63975a(bArr, f66478a);
                if (bArrM63975a == null || bArrM63975a.length <= 0) {
                    C11736g.m64016a((Closeable) null);
                    return null;
                }
                int length = bArrM63975a.length - 1;
                String str2 = bArrM63975a[length] == 10 ? new String(bArrM63975a, 0, length) : new String(bArrM63975a);
                C11736g.m64016a((Closeable) null);
                return str2;
            } catch (Exception e10) {
                fileInputStream = fileInputStream3;
                e = e10;
                try {
                    C11736g.m64018a(e);
                    C11736g.m64016a(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C11736g.m64016a(fileInputStream2);
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream2 = fileInputStream3;
                th = th3;
                C11736g.m64016a(fileInputStream2);
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m63975a(byte[] bArr, int[] iArr) {
        if (bArr.length >= 2 && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            int i10 = length - 2;
            try {
                byte[] bArr2 = new byte[i10];
                byte b10 = 0;
                for (int i11 = 0; i11 < i10; i11++) {
                    byte b11 = (byte) (bArr[i11] ^ iArr[i11 % 8]);
                    bArr2[i11] = b11;
                    b10 = (byte) (b10 ^ b11);
                }
                if (bArr[i10] == ((byte) ((iArr[0] ^ b10) & 255)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b10) & 255))) {
                    return bArr2;
                }
                return null;
            } catch (Exception e10) {
                C11736g.m64018a(e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63974a(String str, String str2) {
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return false;
        }
        byte[] bArrM63976b = m63976b(str2.getBytes(), f66478a);
        if (bArrM63976b == null) {
            C11736g.m64016a(fileOutputStream);
            return false;
        }
        try {
            fileOutputStream.write(bArrM63976b);
            C11736g.m64016a(fileOutputStream);
            return true;
        } catch (Throwable th3) {
            try {
                C11736g.m64018a(th3);
                return false;
            } finally {
                C11736g.m64016a(fileOutputStream);
            }
        }
    }
}
