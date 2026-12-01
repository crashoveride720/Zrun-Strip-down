package com.baidu.p055ar;

import android.content.Context;
import android.os.Vibrator;

/* JADX INFO: renamed from: com.baidu.ar.ad */
/* JADX INFO: loaded from: classes.dex */
public class C2927ad {

    /* JADX INFO: renamed from: fQ */
    private static C2927ad f13951fQ;

    /* JADX INFO: renamed from: fP */
    long[] f13952fP = {800, 60, 400, 60};

    /* JADX INFO: renamed from: fR */
    private Vibrator f13953fR;

    private C2927ad(Context context) {
        this.f13953fR = (Vibrator) context.getSystemService("vibrator");
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C2927ad m12863b(Context context) {
        try {
            if (f13951fQ == null) {
                f13951fQ = new C2927ad(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13951fQ;
    }

    /* JADX INFO: renamed from: a */
    public void m12865a(long[] jArr) {
        this.f13953fR.vibrate(jArr, -1);
    }

    /* JADX INFO: renamed from: a */
    public void m12864a(long j10) {
        this.f13953fR.vibrate(j10);
    }
}
