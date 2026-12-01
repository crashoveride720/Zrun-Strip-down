package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C6843h {

    /* JADX INFO: renamed from: a */
    private final int f32507a;

    /* JADX INFO: renamed from: b */
    private final int f32508b;

    public C6843h(int i10, int i11) {
        this.f32507a = i10;
        this.f32508b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m35086a() {
        return this.f32508b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6843h)) {
            return false;
        }
        C6843h c6843h = (C6843h) obj;
        return this.f32507a == c6843h.f32507a && this.f32508b == c6843h.f32508b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f32507a) * 31) + Integer.hashCode(this.f32508b);
    }

    public String toString() {
        return "RGHMStateBean(from=" + this.f32507a + ", to=" + this.f32508b + ')';
    }
}
