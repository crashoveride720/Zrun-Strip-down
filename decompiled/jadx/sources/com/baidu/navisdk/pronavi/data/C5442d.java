package com.baidu.navisdk.pronavi.data;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5442d {

    /* JADX INFO: renamed from: a */
    private int f26512a;

    /* JADX INFO: renamed from: c */
    private int f26514c;

    /* JADX INFO: renamed from: e */
    private int f26516e;

    /* JADX INFO: renamed from: b */
    private String f26513b = "";

    /* JADX INFO: renamed from: d */
    private String f26515d = "";

    /* JADX INFO: renamed from: f */
    private String f26517f = "";

    /* JADX INFO: renamed from: g */
    private String f26518g = "";

    /* JADX INFO: renamed from: a */
    public final void m26259a(String str) {
        str.getClass();
        this.f26515d = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26262b(String str) {
        str.getClass();
        this.f26513b = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m26265c(String str) {
        str.getClass();
        this.f26517f = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m26267d(String str) {
        str.getClass();
        this.f26518g = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m26268e() {
        return this.f26517f;
    }

    /* JADX INFO: renamed from: f */
    public final String m26269f() {
        return this.f26518g;
    }

    /* JADX INFO: renamed from: g */
    public final int m26270g() {
        return this.f26516e;
    }

    public String toString() {
        return super.toString() + " remainDistance = " + this.f26512a + ", remianTime = " + this.f26513b + ", remainTarfficLightNum = " + this.f26514c + ", label = " + this.f26515d + ", tollInfo = " + this.f26516e + ", routeId = " + this.f26517f + ", routeMrsl = " + this.f26518g;
    }

    /* JADX INFO: renamed from: a */
    public final String m26257a() {
        return this.f26515d;
    }

    /* JADX INFO: renamed from: b */
    public final int m26260b() {
        return this.f26512a;
    }

    /* JADX INFO: renamed from: c */
    public final void m26264c(int i10) {
        this.f26516e = i10;
    }

    /* JADX INFO: renamed from: d */
    public final String m26266d() {
        return this.f26513b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26258a(int i10) {
        this.f26512a = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26261b(int i10) {
        this.f26514c = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m26263c() {
        return this.f26514c;
    }
}
