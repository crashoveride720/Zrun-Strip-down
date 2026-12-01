package com.baidu.navisdk.yellowtipdata.model.data;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7492a {

    /* JADX INFO: renamed from: a */
    private final int f35944a;

    /* JADX INFO: renamed from: b */
    private final String f35945b;

    /* JADX INFO: renamed from: c */
    private final String f35946c;

    public C7492a(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f35944a = i10;
        this.f35945b = str;
        this.f35946c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final int m39617a() {
        return this.f35944a;
    }

    /* JADX INFO: renamed from: b */
    public final String m39618b() {
        return this.f35946c;
    }

    /* JADX INFO: renamed from: c */
    public final String m39619c() {
        return this.f35945b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7492a)) {
            return false;
        }
        C7492a c7492a = (C7492a) obj;
        return this.f35944a == c7492a.f35944a && C15526s.m79938b(this.f35945b, c7492a.f35945b) && C15526s.m79938b(this.f35946c, c7492a.f35946c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f35944a) * 31) + this.f35945b.hashCode()) * 31) + this.f35946c.hashCode();
    }

    public String toString() {
        return "ClickAction(key=" + this.f35944a + ", value=" + this.f35945b + ", text=" + this.f35946c + ')';
    }
}
