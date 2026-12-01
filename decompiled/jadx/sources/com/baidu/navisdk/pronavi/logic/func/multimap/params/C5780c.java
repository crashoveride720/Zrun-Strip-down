package com.baidu.navisdk.pronavi.logic.func.multimap.params;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.params.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5780c {

    /* JADX INFO: renamed from: a */
    private final int f27763a;

    /* JADX INFO: renamed from: b */
    private final int f27764b;

    public /* synthetic */ C5780c(int i10, int i11, int i12, C15509j c15509j) {
        this(i10, (i12 & 2) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    public final int m28207a() {
        return this.f27764b;
    }

    /* JADX INFO: renamed from: b */
    public final int m28208b() {
        return this.f27763a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5780c)) {
            return false;
        }
        C5780c c5780c = (C5780c) obj;
        return this.f27763a == c5780c.f27763a && this.f27764b == c5780c.f27764b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f27763a) * 31) + Integer.hashCode(this.f27764b);
    }

    public String toString() {
        return "D2MapRadiusParams(portRadius=" + this.f27763a + ", landPortRadius=" + this.f27764b + ')';
    }

    public C5780c(int i10, int i11) {
        this.f27763a = i10;
        this.f27764b = i11;
    }
}
