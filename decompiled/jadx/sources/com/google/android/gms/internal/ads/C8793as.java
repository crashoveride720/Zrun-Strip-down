package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.as */
/* JADX INFO: loaded from: classes4.dex */
public final class C8793as {

    /* JADX INFO: renamed from: c */
    public static final ConditionVariable f42941c = new ConditionVariable();

    /* JADX INFO: renamed from: d */
    public static volatile ol3 f42942d = null;

    /* JADX INFO: renamed from: e */
    public static volatile Random f42943e = null;

    /* JADX INFO: renamed from: a */
    public final C9203lt f42944a;

    /* JADX INFO: renamed from: b */
    public volatile Boolean f42945b;

    public C8793as(C9203lt c9203lt) {
        this.f42944a = c9203lt;
        c9203lt.m52445d().execute(new RunnableC9723zr(this));
    }

    /* JADX INFO: renamed from: d */
    public static final int m46501d() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (f42943e == null) {
                synchronized (C8793as.class) {
                    try {
                        if (f42943e == null) {
                            f42943e = new Random();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return f42943e.nextInt();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m46502a(int i10, int i11, long j10, String str, Exception exc) {
        try {
            f42941c.block();
            if (!this.f42945b.booleanValue() || f42942d == null) {
                return;
            }
            C9645xn c9645xnM47171f0 = C8827bo.m47171f0();
            c9645xnM47171f0.m57900A(this.f42944a.f52176a.getPackageName());
            c9645xnM47171f0.m57901B(j10);
            if (str != null) {
                c9645xnM47171f0.m57904E(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                c9645xnM47171f0.m57902C(stringWriter.toString());
                c9645xnM47171f0.m57903D(exc.getClass().getName());
            }
            nl3 nl3VarM53932a = f42942d.m53932a(((C8827bo) c9645xnM47171f0.m48133v()).m51687e());
            nl3VarM53932a.m53514c(i10);
            if (i11 != -1) {
                nl3VarM53932a.m53513b(i11);
            }
            nl3VarM53932a.m53512a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9203lt m46503b() {
        return this.f42944a;
    }
}
