package com.baidu.navisdk.pronavi.p139hd;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5627c {

    /* JADX INFO: renamed from: a */
    private final boolean f27273a;

    /* JADX INFO: renamed from: b */
    private boolean f27274b;

    /* JADX INFO: renamed from: c */
    private boolean f27275c;

    /* JADX INFO: renamed from: d */
    private boolean f27276d;

    /* JADX INFO: renamed from: e */
    private boolean f27277e;

    /* JADX INFO: renamed from: f */
    private boolean f27278f;

    /* JADX INFO: renamed from: g */
    private boolean f27279g;

    /* JADX INFO: renamed from: h */
    private boolean f27280h;

    public C5627c(boolean z10) {
        this.f27273a = z10;
        this.f27274b = true;
        this.f27280h = true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m27445a() {
        return this.f27273a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27447b() {
        return this.f27277e;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27449c() {
        return this.f27278f;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m27451d() {
        return this.f27279g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m27453e() {
        return this.f27280h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5627c) && this.f27273a == ((C5627c) obj).f27273a;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m27455f() {
        return this.f27275c;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m27457g() {
        return this.f27276d;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m27459h() {
        return this.f27274b;
    }

    public int hashCode() {
        boolean z10 = this.f27273a;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m27460i(boolean z10) {
        this.f27280h = z10;
    }

    /* JADX INFO: renamed from: j */
    public final void m27461j(boolean z10) {
        this.f27275c = z10;
    }

    /* JADX INFO: renamed from: k */
    public final void m27462k(boolean z10) {
        this.f27276d = z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m27463l(boolean z10) {
        this.f27274b = z10;
    }

    /* JADX INFO: renamed from: m */
    public final void m27464m(boolean z10) {
    }

    public String toString() {
        return "RGHDMapConfig(isEnableGesture=" + this.f27273a + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m27444a(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public final void m27446b(boolean z10) {
    }

    /* JADX INFO: renamed from: c */
    public final void m27448c(boolean z10) {
    }

    /* JADX INFO: renamed from: d */
    public final void m27450d(boolean z10) {
    }

    /* JADX INFO: renamed from: e */
    public final void m27452e(boolean z10) {
    }

    /* JADX INFO: renamed from: f */
    public final void m27454f(boolean z10) {
        this.f27277e = z10;
    }

    /* JADX INFO: renamed from: g */
    public final void m27456g(boolean z10) {
        this.f27278f = z10;
    }

    /* JADX INFO: renamed from: h */
    public final void m27458h(boolean z10) {
        this.f27279g = z10;
    }

    public C5627c() {
        this(false, 1, null);
    }

    public /* synthetic */ C5627c(boolean z10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
