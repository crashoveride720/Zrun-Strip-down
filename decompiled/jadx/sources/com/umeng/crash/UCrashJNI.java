package com.umeng.crash;

import android.app.ActivityManager;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
class UCrashJNI {
    private static String getValue(int i10) {
        C12010i c12010iM65956a = C12010i.m65956a();
        if (i10 == 1) {
            return C12014m.m66004i();
        }
        if (i10 == 100) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c12010iM65956a.f68625d = jCurrentTimeMillis;
            c12010iM65956a.f68624c = C12012k.m65967a(jCurrentTimeMillis, "_jni.log");
            return C12004c.m65944a().f68577c + File.separator + c12010iM65956a.f68624c;
        }
        if (i10 == 101) {
            return C12014m.m65987a("jni", c12010iM65956a.f68625d, c12010iM65956a.f68624c);
        }
        if (i10 != 200) {
            return i10 == 201 ? C12014m.m65987a("anr", c12010iM65956a.f68625d, c12010iM65956a.f68624c) : "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        c12010iM65956a.f68625d = jCurrentTimeMillis2;
        c12010iM65956a.f68624c = C12012k.m65967a(jCurrentTimeMillis2, "_anr.log");
        return C12004c.m65944a().f68577c + File.separator + c12010iM65956a.f68624c;
    }

    public static native int init(String str, boolean z10);

    private static void onAnr(String str) {
        C12010i.m65956a();
        UCrash.m65937a().mo65954c("UCrash.Native", "onAnr time: " + new Date() + " path:" + str);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            C12007f.b bVar = C12010i.m65956a().f68622a;
            if (bVar == null) {
                UCrash.m65937a().mo65955d("UCrash.Native", "onAnr config null.");
                C12012k.m65968a((Closeable) null);
                return;
            }
            C12007f.a aVar = bVar.f68603a;
            if (aVar == null) {
                UCrash.m65937a().mo65955d("UCrash.Native", "onAnr callback null.");
                C12012k.m65968a((Closeable) null);
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str, true));
            try {
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m65986a(C12014m.m66007l()));
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m66008m());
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
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m66005j());
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m65999e());
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, C12014m.m66006k());
                if (bVar.f68618p) {
                    C12012k.m65969a((OutputStream) bufferedOutputStream2);
                    C12012k.m65970a(bufferedOutputStream2, C12014m.m65994c());
                }
                aVar.mo65938a("anr", bufferedOutputStream2);
                C12010i.m65957a(str, (OutputStream) bufferedOutputStream2, false);
                String str2 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nANR Time: %s\n\nANR Info:\n", C12004c.m65944a().f68580f, C12014m.m66007l(), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date()));
                C12012k.m65969a((OutputStream) bufferedOutputStream2);
                C12012k.m65970a(bufferedOutputStream2, str2);
                bufferedOutputStream2.flush();
                C12010i.m65956a().getClass();
                ActivityManager.ProcessErrorStateInfo processErrorStateInfoM65984a = C12014m.m65984a();
                C12012k.m65970a(bufferedOutputStream2, processErrorStateInfoM65984a != null ? processErrorStateInfoM65984a.longMsg : "(get failed)");
                bufferedOutputStream2.flush();
                C12010i.m65957a(str, (OutputStream) bufferedOutputStream2, true);
                aVar.mo65939a("anr", str);
                C12012k.m65968a((Closeable) bufferedOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                try {
                    UCrash.m65937a().mo65952a("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
                } finally {
                    C12012k.m65968a((Closeable) bufferedOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static void onAnrSignal() {
        C12010i.m65956a();
        C12010i.m65959b();
    }

    private static void onCrash(String str, boolean z10, String str2) {
        C12010i.m65956a();
        C12010i.m65958a(str, z10, str2);
    }

    public static native void onJavaCrashed();

    public static native int registerAnr(boolean z10);

    public static native int registerNative(boolean z10);
}
