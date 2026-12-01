package com.baidu.p055ar;

import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.ar.ko */
/* JADX INFO: loaded from: classes.dex */
public class C3273ko {
    /* JADX INFO: renamed from: a */
    public static String m14499a(InputStream inputStream, String str) throws IOException {
        if (inputStream == null) {
            C16412h0.m82600a("stream may not be null.");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            str = System.getProperty("file.encoding", DataUtil.UTF8);
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, str);
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[4096];
        while (true) {
            int i10 = inputStreamReader.read(cArr);
            if (i10 <= 0) {
                break;
            }
            stringWriter.write(cArr, 0, i10);
        }
        String string = stringWriter.toString();
        inputStreamReader.close();
        stringWriter.close();
        return (DataUtil.UTF8.equalsIgnoreCase(str) && string.startsWith("\ufeff")) ? string.substring(1) : string;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m14498a(InputStream inputStream) {
        return m14499a(inputStream, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m14500a(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStreamM14486g;
        try {
            fileOutputStreamM14486g = C3271km.m14486g(file);
            try {
                m14501a(inputStream, fileOutputStreamM14486g);
                closeQuietly(fileOutputStreamM14486g);
            } catch (Throwable th2) {
                th = th2;
                closeQuietly(fileOutputStreamM14486g);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamM14486g = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14501a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }
}
