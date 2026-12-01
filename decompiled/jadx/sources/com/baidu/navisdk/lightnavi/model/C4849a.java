package com.baidu.navisdk.lightnavi.model;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4849a {

    /* JADX INFO: renamed from: a */
    private int f22859a;

    /* JADX INFO: renamed from: b */
    private int f22860b;

    /* JADX INFO: renamed from: c */
    private int[] f22861c = new int[2];

    /* JADX INFO: renamed from: d */
    private int[] f22862d = new int[2];

    /* JADX INFO: renamed from: e */
    private int[] f22863e = new int[3];

    /* JADX INFO: renamed from: f */
    private String[] f22864f = new String[2];

    /* JADX INFO: renamed from: g */
    private String[] f22865g = new String[2];

    /* JADX INFO: renamed from: h */
    private int f22866h;

    /* JADX INFO: renamed from: i */
    private int f22867i;

    /* JADX INFO: renamed from: j */
    private int f22868j;

    /* JADX INFO: renamed from: a */
    public static C4849a m21902a(Bundle bundle) {
        C4849a c4849a = new C4849a();
        if (bundle.containsKey("remainDis")) {
            c4849a.m21903a(bundle.getInt("remainDis"));
        }
        if (bundle.containsKey("remainTime")) {
            c4849a.m21907b(bundle.getInt("remainTime"));
        }
        if (bundle.containsKey("remaining_traffic_lights")) {
            c4849a.m21910c(bundle.getIntArray("remaining_traffic_lights"));
        }
        if (bundle.containsKey("auxiliary_remaining_distance")) {
            c4849a.m21904a(bundle.getIntArray("auxiliary_remaining_distance"));
        }
        if (bundle.containsKey("auxiliary_remaining_time")) {
            c4849a.m21908b(bundle.getIntArray("auxiliary_remaining_time"));
        }
        if (bundle.containsKey("auxiliary_label")) {
            c4849a.m21905a(bundle.getStringArray("auxiliary_label"));
        }
        bundle.containsKey("auxiliary_toll_info");
        return c4849a;
    }

    /* JADX INFO: renamed from: b */
    public void m21908b(int[] iArr) {
        this.f22861c = iArr;
    }

    /* JADX INFO: renamed from: c */
    public int[] m21911c() {
        return this.f22861c;
    }

    /* JADX INFO: renamed from: d */
    public int m21912d() {
        return this.f22859a;
    }

    /* JADX INFO: renamed from: e */
    public int m21913e() {
        return this.f22860b;
    }

    /* JADX INFO: renamed from: f */
    public int[] m21914f() {
        return this.f22863e;
    }

    /* JADX INFO: renamed from: g */
    public int m21915g() {
        int i10 = 1;
        for (int i11 = 0; i11 < 2; i11++) {
            if (this.f22862d[i11] > 0) {
                i10++;
            }
        }
        return i10;
    }

    public String toString() {
        return "RouteTabInfo{mCurrentRouteRemainingDistance=" + this.f22859a + ", mCurrentRouteRemainingTime=" + this.f22860b + ", mAuxiliaryRemainingTimeArr=" + Arrays.toString(this.f22861c) + ", mAuxiliaryRemainingDistanceArr=" + Arrays.toString(this.f22862d) + ", mRemainingrafficTLightsArr=" + Arrays.toString(this.f22863e) + ", mAuxLabelInfoArr=" + Arrays.toString(this.f22864f) + ", mAuxTollInfoArr=" + Arrays.toString(this.f22865g) + ", mCurRealRouteIndex=" + this.f22866h + ", mRouteHideBitNum=" + this.f22867i + ", mRemainRouteCount=" + this.f22868j + '}';
    }

    /* JADX INFO: renamed from: b */
    public int[] m21909b() {
        return this.f22862d;
    }

    /* JADX INFO: renamed from: c */
    public void m21910c(int[] iArr) {
        this.f22863e = iArr;
    }

    /* JADX INFO: renamed from: b */
    public void m21907b(int i10) {
        this.f22860b = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m21904a(int[] iArr) {
        this.f22862d = iArr;
    }

    /* JADX INFO: renamed from: a */
    public void m21903a(int i10) {
        this.f22859a = i10;
    }

    /* JADX INFO: renamed from: a */
    public String[] m21906a() {
        return this.f22864f;
    }

    /* JADX INFO: renamed from: a */
    public void m21905a(String[] strArr) {
        this.f22864f = strArr;
    }
}
