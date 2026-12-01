package com.baidu.navisdk.preset.model;

import com.baidu.navisdk.framework.message.bean.AbstractC4755c;

/* JADX INFO: renamed from: com.baidu.navisdk.preset.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5420a extends AbstractC4755c {

    /* JADX INFO: renamed from: b */
    public long f26451b;

    /* JADX INFO: renamed from: c */
    public double f26452c;

    /* JADX INFO: renamed from: d */
    public double f26453d;

    /* JADX INFO: renamed from: e */
    public double f26454e;

    /* JADX INFO: renamed from: f */
    public double f26455f;

    /* JADX INFO: renamed from: g */
    public float f26456g;

    /* JADX INFO: renamed from: h */
    public int f26457h;

    /* JADX INFO: renamed from: i */
    public int f26458i;

    /* JADX INFO: renamed from: j */
    public boolean f26459j;

    /* JADX INFO: renamed from: k */
    public boolean f26460k;

    /* JADX INFO: renamed from: l */
    public boolean f26461l;

    public C5420a(long j10, double d10, double d11, double d12, double d13, float f10, int i10, int i11, boolean z10, boolean z11, boolean z12) {
        super(-1);
        this.f26451b = j10;
        this.f26452c = d10;
        this.f26453d = d11;
        this.f26454e = d12;
        this.f26455f = d13;
        this.f26456g = f10;
        this.f26457h = i10;
        this.f26458i = i11;
        this.f26459j = z10;
        this.f26460k = z11;
        this.f26461l = z12;
    }

    public String toString() {
        return "timetag:" + this.f26451b + " lots:" + this.f26452c + " lats:" + this.f26453d + " lotm:" + this.f26454e + " latm:" + this.f26455f + " mDh:" + this.f26456g + " roadlevel:" + this.f26457h + " oneway:" + this.f26458i + " isIntersection:" + this.f26459j + " rerouted:" + this.f26460k + " reliable:" + this.f26461l;
    }
}
