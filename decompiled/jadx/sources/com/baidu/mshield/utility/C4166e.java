package com.baidu.mshield.utility;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.mshield.utility.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4166e {

    /* JADX INFO: renamed from: a */
    public static final C4166e f20752a = new C4166e();

    /* JADX INFO: renamed from: b */
    public HandlerThread f20753b = new HandlerThread("rp_th", 10);

    /* JADX INFO: renamed from: c */
    public Handler f20754c;

    public C4166e() {
        m18231b();
        this.f20754c = new Handler(this.f20753b.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public static Looper m18230a() {
        return f20752a.f20754c.getLooper();
    }

    /* JADX INFO: renamed from: b */
    public final void m18231b() {
        this.f20753b.start();
    }
}
