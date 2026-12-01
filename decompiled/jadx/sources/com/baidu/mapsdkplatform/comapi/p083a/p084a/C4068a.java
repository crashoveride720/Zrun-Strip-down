package com.baidu.mapsdkplatform.comapi.p083a.p084a;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4068a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private static int f20238a = 10240;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f20239b = false;

    /* JADX INFO: renamed from: c */
    private String f20240c;

    /* JADX INFO: renamed from: d */
    private Thread.UncaughtExceptionHandler f20241d;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C4068a f20242a = new C4068a();
    }

    private C4068a() {
        this.f20240c = "";
        this.f20241d = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* JADX INFO: renamed from: a */
    private void m17472a(Throwable th2) {
        String str;
        if (th2 == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            Throwable cause = th2.getCause();
            if (cause != null) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            String string = stringWriter.toString();
            if (string.isEmpty()) {
                return;
            }
            int length = string.length();
            int i10 = f20238a;
            if (length > i10) {
                string = string.substring(0, i10);
            }
            if (string.contains("BDMapSDKException")) {
                return;
            }
            if ((string.contains("com.baidu.platform") || string.contains("com.baidu.mapsdkplatform") || string.contains("com.baidu.baidunavis") || string.contains("com.baidu.navisdk") || string.contains("com.baidu.navcore")) && (str = this.f20240c) != null && !str.isEmpty()) {
                C4069b.m17484c().m17490a(this.f20240c + (System.currentTimeMillis() / 1000) + ".txt", string);
            }
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        if (f20239b) {
            return;
        }
        f20239b = true;
        m17472a(th2);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20241d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17473a(String str) {
        this.f20240c = str;
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof C4068a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: renamed from: a */
    public static C4068a m17471a() {
        return b.f20242a;
    }
}
