package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7731c {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo41375a();
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.c$c */
    public interface c extends d, b {
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo41374a(long j10, long j11);
    }

    /* JADX INFO: renamed from: a */
    public static void m41392a(InputStream inputStream, OutputStream outputStream, long j10, c cVar) throws IOException {
        byte[] bArr = new byte[1024];
        long j11 = 0;
        do {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            }
            outputStream.write(bArr, 0, i10);
            j11 += (long) i10;
            if (cVar != null) {
                cVar.mo41374a(j11, j10);
            }
        } while (!cVar.mo41375a());
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.c$a */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f37502a;

        public a(d dVar) {
            this.f37502a = dVar;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7731c.d
        /* JADX INFO: renamed from: a */
        public void mo41374a(long j10, long j11) {
            d dVar = this.f37502a;
            if (dVar != null) {
                dVar.mo41374a(j10, j11);
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e.C7731c.b
        /* JADX INFO: renamed from: a */
        public boolean mo41375a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41389a(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStreamM41385d;
        try {
            fileOutputStreamM41385d = C7729a.m41385d(file);
            try {
                m41391a(inputStream, fileOutputStreamM41385d);
                m41388a(fileOutputStreamM41385d);
            } catch (Throwable th2) {
                th = th2;
                m41388a(fileOutputStreamM41385d);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamM41385d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41390a(InputStream inputStream, File file, long j10, d dVar) throws Throwable {
        FileOutputStream fileOutputStreamM41385d;
        try {
            fileOutputStreamM41385d = C7729a.m41385d(file);
            try {
                m41393a(inputStream, fileOutputStreamM41385d, j10, dVar);
                m41388a(fileOutputStreamM41385d);
            } catch (Throwable th2) {
                th = th2;
                m41388a(fileOutputStreamM41385d);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamM41385d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41393a(InputStream inputStream, OutputStream outputStream, long j10, d dVar) throws IOException {
        m41392a(inputStream, outputStream, j10, (c) new a(dVar));
    }

    /* JADX INFO: renamed from: a */
    public static void m41391a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41388a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
