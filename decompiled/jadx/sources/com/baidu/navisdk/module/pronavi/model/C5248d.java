package com.baidu.navisdk.module.pronavi.model;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5248d {

    /* JADX INFO: renamed from: a */
    public String f25593a;

    /* JADX INFO: renamed from: b */
    public int f25594b;

    /* JADX INFO: renamed from: c */
    public int f25595c;

    /* JADX INFO: renamed from: d */
    public int f25596d;

    /* JADX INFO: renamed from: e */
    public int f25597e;

    /* JADX INFO: renamed from: f */
    public int f25598f;

    /* JADX INFO: renamed from: g */
    public int f25599g;

    /* JADX INFO: renamed from: h */
    public int f25600h;

    /* JADX INFO: renamed from: i */
    public int f25601i;

    /* JADX INFO: renamed from: j */
    public String f25602j;

    /* JADX INFO: renamed from: k */
    public int f25603k;

    /* JADX INFO: renamed from: l */
    public int f25604l;

    /* JADX INFO: renamed from: m */
    public int f25605m;

    /* JADX INFO: renamed from: n */
    public boolean f25606n = false;

    /* JADX INFO: renamed from: o */
    public String f25607o;

    /* JADX INFO: renamed from: p */
    public int f25608p;

    /* JADX INFO: renamed from: a */
    public void m24840a(C5248d c5248d) {
        if (c5248d == null) {
            return;
        }
        this.f25593a = c5248d.f25593a;
        this.f25594b = c5248d.f25594b;
        this.f25595c = c5248d.f25595c;
        this.f25596d = c5248d.f25596d;
        this.f25597e = c5248d.f25597e;
        this.f25598f = c5248d.f25598f;
        this.f25599g = c5248d.f25599g;
        this.f25600h = c5248d.f25600h;
        this.f25601i = c5248d.f25601i;
        this.f25602j = c5248d.f25602j;
        this.f25603k = c5248d.f25603k;
        this.f25604l = c5248d.f25604l;
        this.f25605m = c5248d.f25605m;
        this.f25607o = c5248d.f25607o;
        this.f25608p = c5248d.f25608p;
        this.f25606n = c5248d.f25606n;
    }

    /* JADX INFO: renamed from: b */
    public boolean m24843b(C5248d c5248d) {
        int i10;
        if (c5248d == null || (i10 = c5248d.f25598f) < this.f25596d || i10 > this.f25597e) {
            return false;
        }
        if (c5248d.f25595c == 3) {
            return !TextUtils.isEmpty(c5248d.f25593a) && c5248d.f25593a.equals(this.f25593a);
        }
        return !m24842b();
    }

    /* JADX INFO: renamed from: c */
    public boolean m24844c() {
        int i10 = this.f25597e;
        int i11 = this.f25596d;
        return i10 >= i11 && i10 - i11 < 100000;
    }

    public String toString() {
        return "BNRoadConditionJamModel{eventId='" + this.f25593a + "', eventType=" + this.f25594b + ", jamType=" + this.f25595c + ", beginAddDist=" + this.f25596d + ", endAddDist=" + this.f25597e + ", showAddDist=" + this.f25598f + ", travelTime=" + this.f25599g + ", jamIndex=" + this.f25600h + ", jamVersion=" + this.f25601i + ", routeMD5='" + this.f25602j + "', priority=" + this.f25603k + ", startShapeIndex=" + this.f25604l + ", endShapeIndex=" + this.f25605m + ", isSupportAvoidJam=" + this.f25606n + '}';
    }

    /* JADX INFO: renamed from: b */
    public boolean m24842b() {
        if (this.f25595c == 3) {
            return this.f25600h < 0 || this.f25596d == this.f25597e;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public int m24839a() {
        return this.f25598f;
    }

    /* JADX INFO: renamed from: a */
    public boolean m24841a(int i10) {
        if (m24842b()) {
            return i10 > this.f25598f;
        }
        return i10 > this.f25596d;
    }
}
