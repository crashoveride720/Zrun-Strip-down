package com.baidu.navisdk.pronavi.logic.func.multimap.params;

import android.view.ViewGroup;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.params.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5779b {

    /* JADX INFO: renamed from: a */
    private final ViewGroup f27758a;

    /* JADX INFO: renamed from: b */
    private final int f27759b;

    /* JADX INFO: renamed from: c */
    private final int f27760c;

    /* JADX INFO: renamed from: d */
    private final int f27761d;

    /* JADX INFO: renamed from: e */
    private final C5780c f27762e;

    public C5779b(ViewGroup viewGroup, int i10, int i11, int i12, C5780c c5780c) {
        viewGroup.getClass();
        c5780c.getClass();
        this.f27758a = viewGroup;
        this.f27759b = i10;
        this.f27760c = i11;
        this.f27761d = i12;
        this.f27762e = c5780c;
    }

    /* JADX INFO: renamed from: a */
    public final int m28202a() {
        return this.f27759b;
    }

    /* JADX INFO: renamed from: b */
    public final C5780c m28203b() {
        return this.f27762e;
    }

    /* JADX INFO: renamed from: c */
    public final ViewGroup m28204c() {
        return this.f27758a;
    }

    /* JADX INFO: renamed from: d */
    public final int m28205d() {
        return this.f27761d;
    }

    /* JADX INFO: renamed from: e */
    public final int m28206e() {
        return this.f27760c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5779b)) {
            return false;
        }
        C5779b c5779b = (C5779b) obj;
        return C15526s.m79938b(this.f27758a, c5779b.f27758a) && this.f27759b == c5779b.f27759b && this.f27760c == c5779b.f27760c && this.f27761d == c5779b.f27761d && C15526s.m79938b(this.f27762e, c5779b.f27762e);
    }

    public int hashCode() {
        return (((((((this.f27758a.hashCode() * 31) + Integer.hashCode(this.f27759b)) * 31) + Integer.hashCode(this.f27760c)) * 31) + Integer.hashCode(this.f27761d)) * 31) + this.f27762e.hashCode();
    }

    public String toString() {
        return "ContainerParams(secondMapViewContainer=" + this.f27758a + ", height=" + this.f27759b + ", width=" + this.f27760c + ", viewAnimHeight=" + this.f27761d + ", radiusParams=" + this.f27762e + ')';
    }
}
