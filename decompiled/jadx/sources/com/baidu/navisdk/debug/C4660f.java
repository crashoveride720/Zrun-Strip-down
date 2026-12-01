package com.baidu.navisdk.debug;

import com.baidu.navisdk.util.common.LogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4660f {
    /* JADX INFO: renamed from: a */
    public static void m20950a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            LogUtil.m37974e("LogZipUtils", "copyStream : outputStream or inputStream is null");
            return;
        }
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        if (!(outputStream instanceof BufferedOutputStream)) {
            outputStream = new BufferedOutputStream(outputStream);
        }
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20949a(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        try {
            zipOutputStream.setLevel(6);
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                zipOutputStream.putNextEntry(new ZipEntry(str));
                m20950a(bufferedInputStream, zipOutputStream);
                m20948a(bufferedInputStream);
            } catch (Throwable th2) {
                th = th2;
                m20948a(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ZipOutputStream m20947a(File file) throws FileNotFoundException {
        return new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
    }

    /* JADX INFO: renamed from: a */
    public static void m20948a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                LogUtil.m37974e("LogZipUtils", "closeQuietly closeable failed");
                return;
            }
        }
        LogUtil.m37974e("LogZipUtils", "closeQuietly closeable is null");
    }
}
