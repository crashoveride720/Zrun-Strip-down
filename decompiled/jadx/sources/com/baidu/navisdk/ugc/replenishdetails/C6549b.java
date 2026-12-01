package com.baidu.navisdk.ugc.replenishdetails;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6549b {

    /* JADX INFO: renamed from: a */
    private final int f30780a;

    /* JADX INFO: renamed from: b */
    private final String f30781b;

    /* JADX INFO: renamed from: c */
    private final String f30782c;

    public C6549b(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f30780a = i10;
        this.f30781b = str;
        this.f30782c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m32642a() {
        return this.f30781b;
    }

    /* JADX INFO: renamed from: b */
    public final int m32643b() {
        return this.f30780a;
    }

    /* JADX INFO: renamed from: c */
    public final String m32644c() {
        return this.f30782c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6549b)) {
            return false;
        }
        C6549b c6549b = (C6549b) obj;
        return this.f30780a == c6549b.f30780a && C15526s.m79938b(this.f30781b, c6549b.f30781b) && C15526s.m79938b(this.f30782c, c6549b.f30782c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f30780a) * 31) + this.f30781b.hashCode()) * 31) + this.f30782c.hashCode();
    }

    public String toString() {
        return "BNUgcTalosSupplyDetailParams(id=" + this.f30780a + ", eventId=" + this.f30781b + ", uploadContent=" + this.f30782c + ')';
    }
}
