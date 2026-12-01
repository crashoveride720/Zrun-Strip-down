package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.Bitmap;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6928b {

    /* JADX INFO: renamed from: h */
    private static long f33525h;

    /* JADX INFO: renamed from: a */
    private long f33526a;

    /* JADX INFO: renamed from: b */
    private int f33527b;

    /* JADX INFO: renamed from: c */
    private String f33528c;

    /* JADX INFO: renamed from: d */
    private long f33529d;

    /* JADX INFO: renamed from: e */
    private long f33530e;

    /* JADX INFO: renamed from: f */
    private int f33531f;

    /* JADX INFO: renamed from: g */
    private Bitmap f33532g;

    /* JADX INFO: renamed from: a */
    public static String m36396a(int i10) {
        if (i10 < 0 || i10 >= 10) {
            return "" + i10;
        }
        return "0" + Integer.toString(i10);
    }

    /* JADX INFO: renamed from: f */
    private long m36397f() {
        String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
        if (currentUUID == null || currentUUID.length() <= 0) {
            return 0L;
        }
        return JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID);
    }

    /* JADX INFO: renamed from: g */
    private String m36398g() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis() - f33525h;
        if (jCurrentTimeMillis <= 0) {
            this.f33526a = 0L;
            return "00:00:00.000";
        }
        int i10 = (int) (jCurrentTimeMillis / 1000);
        int i11 = i10 / 60;
        this.f33526a = i10;
        if (i10 < 60) {
            str = "00:00:" + m36396a(i10);
        } else if (i11 < 60) {
            str = "00:" + m36396a(i11) + SystemInfoUtil.COLON + m36396a(i10 % 60);
        } else {
            int i12 = i11 / 60;
            int i13 = i11 % 60;
            str = m36396a(i12) + SystemInfoUtil.COLON + m36396a(i13) + SystemInfoUtil.COLON + m36396a((i10 - (i12 * 3600)) - (i13 * 60));
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveReminderModel - DestRemind", "timeStr = ".concat(str));
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m36401b() {
        return this.f33532g;
    }

    /* JADX INFO: renamed from: c */
    public void m36402c() {
        this.f33530e = m36397f();
        f33525h = System.currentTimeMillis();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveReminderModel - DestRemind", "naviStarted! mStartNaviTravelDistance = " + this.f33530e);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m36403d() {
        long jM36397f = m36397f();
        this.f33529d = jM36397f - this.f33530e;
        this.f33528c = m36398g();
        long j10 = this.f33529d;
        if (j10 > 0) {
            long j11 = this.f33526a;
            if (j11 > 0) {
                this.f33527b = (int) Math.round(((double) ((j10 * 1.0f) / j11)) * 3.6d);
            }
        }
        int i10 = this.f33527b;
        if (i10 <= 0) {
            i10 = 1;
        }
        this.f33527b = i10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveReminderModel - DestRemind", "notifiViaArrive -> curDesitence = " + jM36397f + ", mAleadyTravelDistance = " + this.f33529d + ", mConsumptionTimeString = " + this.f33528c + ", mAverageSpeed = " + this.f33527b);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m36404e() {
        Bitmap bitmap = this.f33532g;
        if (bitmap != null) {
            if (C4823k.f22765a && !bitmap.isRecycled()) {
                this.f33532g.recycle();
            }
            this.f33532g = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m36399a() {
        return this.f33531f;
    }

    /* JADX INFO: renamed from: a */
    public void m36400a(Bitmap bitmap) {
        this.f33532g = bitmap;
    }
}
