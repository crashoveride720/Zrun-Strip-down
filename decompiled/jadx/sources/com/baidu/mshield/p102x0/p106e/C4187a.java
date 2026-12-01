package com.baidu.mshield.p102x0.p106e;

import android.text.TextUtils;
import com.baidu.mshield.p102x0.p104d.C4179d;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.baidu.mshield.x0.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4187a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public static C4187a f20800a = new C4187a();

    /* JADX INFO: renamed from: b */
    public Thread.UncaughtExceptionHandler f20801b;

    /* JADX INFO: renamed from: c */
    public boolean f20802c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4188b f20803d;

    /* JADX INFO: renamed from: a */
    public synchronized void m18323a(InterfaceC4188b interfaceC4188b) {
        this.f20803d = interfaceC4188b;
        if (interfaceC4188b == null) {
            return;
        }
        if (interfaceC4188b.mo18302a()) {
            if (this.f20802c) {
                return;
            }
            this.f20802c = true;
            this.f20801b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m18324b() {
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20801b;
            if (uncaughtExceptionHandler != null) {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                this.f20801b = null;
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        try {
            String strM18322a = m18322a(th2);
            if (!TextUtils.isEmpty(strM18322a) && (strM18322a.contains("mshield") || strM18322a.contains("WebViewProvider") || strM18322a.contains("createWebView"))) {
                InterfaceC4188b interfaceC4188b = this.f20803d;
                if (interfaceC4188b != null) {
                    interfaceC4188b.mo18301a(strM18322a);
                }
            }
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20801b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4187a m18321a() {
        return f20800a;
    }

    /* JADX INFO: renamed from: a */
    public final String m18322a(Throwable th2) {
        PrintWriter printWriter;
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th2.printStackTrace(printWriter);
                String string = stringWriter.toString();
                printWriter.close();
                return string;
            } catch (Throwable unused) {
                if (printWriter == null) {
                    return "";
                }
                printWriter.close();
                return "";
            }
        } catch (Throwable unused2) {
            printWriter = null;
        }
    }
}
