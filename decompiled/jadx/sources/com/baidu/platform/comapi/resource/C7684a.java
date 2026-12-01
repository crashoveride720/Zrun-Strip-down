package com.baidu.platform.comapi.resource;

import com.baidu.p055ar.C2923a0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.baidu.platform.comapi.resource.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7684a {
    /* JADX INFO: renamed from: a */
    public static void m40948a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        if (inputStream == null || outputStream == null || bArr == null) {
            C2923a0.m12816a("copyStream : outputStream or inputStream is null");
            return;
        }
        try {
            if (!(inputStream instanceof BufferedInputStream)) {
                inputStream = new BufferedInputStream(inputStream);
            }
            if (!(outputStream instanceof BufferedOutputStream)) {
                outputStream = new BufferedOutputStream(outputStream);
            }
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } finally {
            m40947a(inputStream);
            m40947a(outputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40947a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }
}
