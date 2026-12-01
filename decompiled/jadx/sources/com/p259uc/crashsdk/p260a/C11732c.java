package com.p259uc.crashsdk.p260a;

import com.baidu.p057b.p058a.C3531m;
import com.qix.library.command.CommandCode;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.uc.crashsdk.a.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11732c {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66481a = true;

    /* JADX INFO: renamed from: b */
    private static String f66482b = "";

    /* JADX INFO: renamed from: a */
    private static boolean m63979a(byte[] bArr, String str, String str2) {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream;
        C11730a.m63965a("Uploading to " + str2);
        OutputStream outputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("------------izQ290kHh6g3Yn2IeyJCoc\r\n");
                sb2.append("Content-Disposition: form-data; name=\"file\";");
                sb2.append(" filename=\"");
                sb2.append(str);
                sb2.append("\"\r\n");
                sb2.append("Content-Type: application/octet-stream\r\n");
                sb2.append("\r\n");
                int length = sb2.length() + 40 + bArr.length;
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=----------izQ290kHh6g3Yn2IeyJCoc");
                httpURLConnection.setRequestProperty("Content-Disposition", "form-data; name=\"file\"; filename=" + str);
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(length));
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                try {
                    outputStream2.write(sb2.toString().getBytes());
                    outputStream2.write(bArr);
                    outputStream2.write("\r\n------------izQ290kHh6g3Yn2IeyJCoc--\r\n".getBytes());
                    int responseCode = httpURLConnection.getResponseCode();
                    C11730a.m63966a("crashsdk", "Response code: " + responseCode);
                    if (responseCode != 200) {
                        C11736g.m64016a(outputStream2);
                        C11736g.m64016a((Closeable) null);
                        C11736g.m64016a((Closeable) null);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused) {
                        }
                        return false;
                    }
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr2 = new byte[1024];
                        byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                        while (true) {
                            try {
                                int i10 = inputStream.read(bArr2);
                                if (i10 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i10);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray == null) {
                            C11736g.m64016a(outputStream2);
                            C11736g.m64016a(inputStream);
                            C11736g.m64016a(byteArrayOutputStream);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused2) {
                            }
                            return false;
                        }
                        C11730a.m63966a("crashsdk", "Log upload response: " + new String(byteArray));
                        C11736g.m64016a(outputStream2);
                        C11736g.m64016a(inputStream);
                        C11736g.m64016a(byteArrayOutputStream);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused3) {
                        }
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    byteArrayOutputStream = null;
                }
                outputStream = outputStream2;
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            httpURLConnection = null;
            byteArrayOutputStream = null;
        }
        try {
            C11736g.m64027b(th);
            return false;
        } finally {
            C11736g.m64016a(outputStream);
            C11736g.m64016a(inputStream);
            C11736g.m64016a(byteArrayOutputStream);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused4) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m63987b(File file, String str, String str2) throws Throwable {
        try {
            byte[] bArrM63981a = m63981a(file);
            if (bArrM63981a != null && bArrM63981a.length != 0) {
                return m63979a(bArrM63981a, str, str2);
            }
            return false;
        } catch (Exception e10) {
            C11736g.m64018a(e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m63988b(byte[] bArr, byte[] bArr2) {
        return m63986a(bArr, bArr2, true, true);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m63985a(byte[] bArr, byte[] bArr2, boolean z10) {
        return m63986a(bArr, bArr2, z10, true);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m63986a(byte[] bArr, byte[] bArr2, boolean z10, boolean z11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(z10 ? 1 : 2, secretKeySpec, ivParameterSpec);
        if (!z10) {
            return cipher.doFinal(bArr);
        }
        if (!z11) {
            bArr = m63983a(bArr);
        }
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m63983a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 16];
        int length = bArr.length;
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        bArr2[2] = (byte) ((length >> 16) & 255);
        bArr2[3] = (byte) ((length >> 24) & 255);
        for (int i10 = 4; i10 < 16; i10++) {
            bArr2[i10] = 0;
        }
        System.arraycopy(bArr, 0, bArr2, 16, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m63980a() {
        return new byte[]{48, 25, 6, CommandCode.COMMAND_RET_UA_DATA};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX INFO: renamed from: a */
    public static byte[] m63982a(String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        ?? outputStream;
        ?? byteArrayOutputStream;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    if (httpURLConnection.getResponseCode() != 200) {
                        C11736g.m64016a((Closeable) outputStream);
                        C11736g.m64016a((Closeable) null);
                        C11736g.m64016a((Closeable) null);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused) {
                        }
                        return null;
                    }
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr2 = new byte[1024];
                        byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                        while (true) {
                            try {
                                int i10 = inputStream.read(bArr2);
                                if (i10 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i10);
                            } catch (Throwable unused2) {
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        C11736g.m64016a((Closeable) outputStream);
                        C11736g.m64016a(inputStream);
                        C11736g.m64016a((Closeable) byteArrayOutputStream);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused3) {
                        }
                        return byteArray;
                    } catch (Throwable unused4) {
                        byteArrayOutputStream = 0;
                    }
                } catch (Throwable unused5) {
                    inputStream = null;
                    byteArrayOutputStream = 0;
                }
            } catch (Throwable unused6) {
                inputStream = null;
                outputStream = inputStream;
                byteArrayOutputStream = outputStream;
            }
        } catch (Throwable unused7) {
            httpURLConnection = null;
            inputStream = null;
        }
        C11736g.m64016a((Closeable) outputStream);
        C11736g.m64016a(inputStream);
        C11736g.m64016a((Closeable) byteArrayOutputStream);
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused8) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m63977a(byte[] bArr, int i10, byte[] bArr2) {
        if (!f66481a && bArr2.length != 4) {
            C3531m.m15300a();
            return;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            bArr[i11 + i10] = bArr2[i11];
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m63981a(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr;
        BufferedInputStream bufferedInputStream = null;
        byte[] bArr2 = null;
        bufferedInputStream = null;
        bufferedInputStream = null;
        bufferedInputStream = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            try {
                int length = (int) file.length();
                fileInputStream = new FileInputStream(file);
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(fileInputStream);
                    try {
                        bArr2 = new byte[length];
                        int i10 = 0;
                        while (i10 < length) {
                            int i11 = bufferedInputStream2.read(bArr2, i10, length - i10);
                            if (-1 == i11) {
                                break;
                            }
                            i10 += i11;
                        }
                        C11736g.m64016a(bufferedInputStream2);
                        C11736g.m64016a(fileInputStream);
                        return bArr2;
                    } catch (Exception e10) {
                        e = e10;
                        byte[] bArr3 = bArr2;
                        bufferedInputStream = bufferedInputStream2;
                        bArr = bArr3;
                        C11736g.m64027b(e);
                        C11736g.m64016a(bufferedInputStream);
                        C11736g.m64016a(fileInputStream);
                        return bArr;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    bArr = null;
                }
            } catch (Exception e12) {
                e = e12;
                bArr = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        C11736g.m64016a(bufferedInputStream);
        C11736g.m64016a(fileInputStream);
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63978a(File file, String str, String str2) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (m63987b(file, str, str2)) {
                return true;
            }
            C11730a.m63966a("crashsdk", "upload try again: " + str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m63984a(byte[] bArr, byte[] bArr2) {
        return m63986a(bArr, bArr2, true, false);
    }
}
