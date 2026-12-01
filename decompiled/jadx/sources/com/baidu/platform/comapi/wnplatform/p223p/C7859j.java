package com.baidu.platform.comapi.wnplatform.p223p;

import android.annotation.SuppressLint;
import android.os.Vibrator;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7859j {

    /* JADX INFO: renamed from: a */
    private Vibrator f38273a;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.j$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static C7859j f38274a = new C7859j();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private boolean m42346a() {
        Vibrator vibrator = this.f38273a;
        return vibrator != null && vibrator.hasVibrator();
    }

    /* JADX INFO: renamed from: b */
    public static C7859j m42347b() {
        return b.f38274a;
    }

    /* JADX INFO: renamed from: c */
    public void m42348c() {
        Vibrator vibrator;
        try {
            this.f38273a = (Vibrator) C7866a.m42391a().getSystemService("vibrator");
            if (m42346a() && (vibrator = this.f38273a) != null) {
                vibrator.vibrate(500L);
            }
        } catch (Exception unused) {
        }
    }

    private C7859j() {
    }
}
