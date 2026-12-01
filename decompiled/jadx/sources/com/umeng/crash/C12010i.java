package com.umeng.crash;

import android.os.Handler;
import android.os.Looper;
import com.umeng.analytics.pro.C11880q;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Date;

/* JADX INFO: renamed from: com.umeng.crash.i */
/* JADX INFO: loaded from: classes5.dex */
final class C12010i {

    /* JADX INFO: renamed from: e */
    private static final C12010i f68621e = new C12010i();

    /* JADX INFO: renamed from: a */
    C12007f.b f68622a;

    /* JADX INFO: renamed from: b */
    boolean f68623b;

    /* JADX INFO: renamed from: c */
    String f68624c;

    /* JADX INFO: renamed from: d */
    long f68625d;

    /* JADX INFO: renamed from: f */
    private final long f68626f = 25000;

    private C12010i() {
    }

    /* JADX INFO: renamed from: a */
    public static void m65958a(String str, boolean z10, String str2) {
        Throwable th2;
        UCrash.m65937a().mo65954c("UCrash.Native", "onCrash time: " + new Date());
        C12007f.b bVar = f68621e.f68622a;
        if (bVar == null) {
            UCrash.m65937a().mo65955d("UCrash.Native", "onCrash config null.");
            return;
        }
        C12007f.a aVar = bVar.f68603a;
        if (aVar == null) {
            UCrash.m65937a().mo65955d("UCrash.Native", "onCrash callback null.");
            return;
        }
        BufferedOutputStream bufferedOutputStream = null;
        if (z10) {
            try {
                str2 = C12014m.m66007l();
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    UCrash.m65937a().mo65952a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th2);
                } finally {
                    C12012k.m65968a((Closeable) bufferedOutputStream);
                }
            }
        }
        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str, true));
        try {
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m65986a(str2));
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66008m());
            if (bVar.f68612j) {
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, "dumping all threads:\n");
                C12012k.m65970a(bufferedOutputStream2, C12014m.m65993b(str2));
            }
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66001f());
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66003h());
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66002g());
            if (bVar.f68611i) {
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m65991b());
            }
            if (bVar.f68613k) {
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m65994c());
            }
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66005j());
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m65999e());
            C12012k.m65969a((OutputStream) bufferedOutputStream2);
            C12012k.m65970a(bufferedOutputStream2, C12014m.m66006k());
            aVar.mo65938a("jni", bufferedOutputStream2);
            bufferedOutputStream2.flush();
            aVar.mo65939a("jni", str);
            if (!bVar.f68610h) {
                C12006e.m65948a().m65949b();
            }
            C12012k.m65968a((Closeable) bufferedOutputStream2);
        } catch (Throwable th4) {
            th2 = th4;
            bufferedOutputStream = bufferedOutputStream2;
            UCrash.m65937a().mo65952a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m65959b() {
        UCrash.m65937a().mo65954c("UCrash.Native", "onAnrSignal time: " + new Date());
        new Handler(Looper.getMainLooper()).sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m65960a(C12007f.b bVar) {
        if (bVar == null) {
            return -2;
        }
        try {
            System.loadLibrary("ucrash");
            this.f68622a = bVar;
            try {
                int iInit = UCrashJNI.init(C12004c.m65944a().f68584j, C12009h.f68620a);
                if (iInit != 0) {
                    UCrash.m65937a().mo65955d("UCrash.Native", "init failed code: ".concat(String.valueOf(iInit)));
                    return -4;
                }
                if (bVar.f68609g && UCrashJNI.registerNative(bVar.f68610h) != 0) {
                    return -5;
                }
                if (bVar.f68614l && UCrashJNI.registerAnr(bVar.f68615m) != 0) {
                    return -6;
                }
                this.f68623b = true;
                return 0;
            } catch (Throwable unused) {
                return -100;
            }
        } catch (Throwable unused2) {
            return -3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C12010i m65956a() {
        return f68621e;
    }

    /* JADX INFO: renamed from: a */
    public static void m65957a(String str, OutputStream outputStream, boolean z10) throws Throwable {
        boolean z11;
        FileInputStream fileInputStream;
        Throwable th2;
        File file = new File(str + ".traces.hk");
        if (!file.exists() || file.length() <= 0) {
            z11 = false;
        } else {
            UCrash.m65937a().mo65953b("UCrash.Native", "anr traces hk exists");
            z11 = true;
        }
        File file2 = new File(str + ".traces.dp");
        if (file2.exists() && file2.length() > 0) {
            UCrash.m65937a().mo65953b("UCrash.Native", "anr traces dp exists");
            if (z11) {
                file2.delete();
            } else {
                file = file2;
            }
        }
        if (!file.exists()) {
            if (z10) {
                UCrash.m65937a().mo65953b("UCrash.Native", "anr traces not exists");
                return;
            }
            return;
        }
        C12012k.m65969a(outputStream);
        C12012k.m65970a(outputStream, "anr traces:\n");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[C11880q.a.f67711u];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 != -1) {
                        outputStream.write(bArr, 0, i10);
                    } else {
                        outputStream.flush();
                        C12012k.m65968a(fileInputStream);
                        file.delete();
                        return;
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                C12012k.m65968a(fileInputStream);
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th2 = th4;
        }
    }
}
