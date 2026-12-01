package com.baidu.navisdk.model.datastruct;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4902h {

    /* JADX INFO: renamed from: a */
    private final int f23335a;

    /* JADX INFO: renamed from: b */
    private final String f23336b;

    /* JADX INFO: renamed from: c */
    private final String f23337c;

    /* JADX INFO: renamed from: d */
    private final String f23338d;

    /* JADX INFO: renamed from: e */
    private final String f23339e;

    public C4902h(int i10, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f23335a = i10;
        this.f23336b = str;
        this.f23337c = str2;
        this.f23338d = str3;
        this.f23339e = str4;
    }

    /* JADX INFO: renamed from: a */
    public final int m22359a() {
        return this.f23335a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4902h)) {
            return false;
        }
        C4902h c4902h = (C4902h) obj;
        return this.f23335a == c4902h.f23335a && C15526s.m79938b(this.f23336b, c4902h.f23336b) && C15526s.m79938b(this.f23337c, c4902h.f23337c) && C15526s.m79938b(this.f23338d, c4902h.f23338d) && C15526s.m79938b(this.f23339e, c4902h.f23339e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f23335a) * 31) + this.f23336b.hashCode()) * 31) + this.f23337c.hashCode()) * 31) + this.f23338d.hashCode()) * 31) + this.f23339e.hashCode();
    }

    public String toString() {
        return "ChargeRoutePrefer(prefer=" + this.f23335a + ", name=" + this.f23336b + ", abbrName=" + this.f23337c + ", iconSelected=" + this.f23338d + ", iconUnselected=" + this.f23339e + ')';
    }
}
