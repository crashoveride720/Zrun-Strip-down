package com.umeng.crash;

import android.os.Process;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.crash.d */
/* JADX INFO: loaded from: classes5.dex */
final class C12005d implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c */
    private static final C12005d f68594c = new C12005d();

    /* JADX INFO: renamed from: a */
    C12007f.b f68595a;

    /* JADX INFO: renamed from: b */
    Thread.UncaughtExceptionHandler f68596b;

    private C12005d() {
    }

    /* JADX INFO: renamed from: a */
    public static C12005d m65947a() {
        return f68594c;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        UCrash.m65937a().mo65954c("UCrash.Java", "uncaughtException time: " + new Date());
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f68596b;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            C12007f.b bVar = this.f68595a;
            if (bVar == null) {
                UCrash.m65937a().mo65955d("UCrash.Java", "config null.");
            } else {
                C12007f.a aVar = bVar.f68603a;
                if (aVar == null) {
                    UCrash.m65937a().mo65955d("UCrash.Java", "callback null.");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    BufferedOutputStream bufferedOutputStream = null;
                    try {
                        C12010i c12010iM65956a = C12010i.m65956a();
                        if (c12010iM65956a.f68623b && c12010iM65956a.f68622a.f68614l) {
                            try {
                                UCrashJNI.onJavaCrashed();
                            } catch (Throwable th3) {
                                UCrash.m65937a().mo65952a("UCrash.Native", "notifyJavaCrashed failed", th3);
                            }
                        }
                        C12004c c12004cM65944a = C12004c.m65944a();
                        String strM65967a = C12012k.m65967a(jCurrentTimeMillis, "_java.log");
                        File file = new File(c12004cM65944a.f68577c, strM65967a);
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, false));
                        try {
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m65987a("java", jCurrentTimeMillis, strM65967a));
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66004i());
                            String str = c12004cM65944a.f68580f;
                            StringWriter stringWriter = new StringWriter();
                            th2.printStackTrace(new PrintWriter(stringWriter));
                            String str2 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nBack traces starts.\n%sBack traces ends.\n", str, thread.getName(), stringWriter);
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, str2);
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66001f());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66003h());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m65999e());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66002g());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m65989a(this.f68595a.f68607e));
                            if (this.f68595a.f68607e) {
                                C12012k.m65970a(bufferedOutputStream2, C12014m.m65993b(thread.getName()));
                            }
                            if (this.f68595a.f68608f) {
                                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                                C12012k.m65970a(bufferedOutputStream2, C12014m.m65994c());
                            }
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66005j());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66006k());
                            C12012k.m65969a((OutputStream) bufferedOutputStream2);
                            C12012k.m65970a(bufferedOutputStream2, C12014m.m66008m());
                            if (this.f68595a.f68606d) {
                                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                                C12012k.m65970a(bufferedOutputStream2, C12014m.m65991b());
                            }
                            aVar.mo65938a("java", bufferedOutputStream2);
                            bufferedOutputStream2.flush();
                            aVar.mo65939a("java", file.getPath());
                            C12012k.m65968a((Closeable) bufferedOutputStream2);
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedOutputStream = bufferedOutputStream2;
                            try {
                                UCrash.m65937a().mo65952a("UCrash.Java", "java crash failed", th);
                                C12012k.m65968a((Closeable) bufferedOutputStream);
                            } catch (Throwable th5) {
                                C12012k.m65968a((Closeable) bufferedOutputStream);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
            }
        } catch (Throwable th7) {
            UCrash.m65937a().mo65952a("UCrash.Java", "handleException failed", th7);
        }
        C12007f.b bVar2 = this.f68595a;
        if (bVar2 == null || !bVar2.f68605c) {
            C12006e.m65948a().m65949b();
            Process.killProcess(Process.myPid());
            System.exit(10);
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f68596b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th2);
            }
        }
    }
}
