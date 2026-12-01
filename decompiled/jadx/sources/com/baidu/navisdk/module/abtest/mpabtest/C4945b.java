package com.baidu.navisdk.module.abtest.mpabtest;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.mpabtest.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4945b {

    /* JADX INFO: renamed from: a */
    private final String f23712a;

    /* JADX INFO: renamed from: b */
    private final Object f23713b;

    public C4945b(String str, Object obj) {
        str.getClass();
        obj.getClass();
        this.f23712a = str;
        this.f23713b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final String m22649a() {
        return this.f23712a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m22650b() {
        return this.f23713b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4945b)) {
            return false;
        }
        C4945b c4945b = (C4945b) obj;
        return C15526s.m79938b(this.f23712a, c4945b.f23712a) && C15526s.m79938b(this.f23713b, c4945b.f23713b);
    }

    public int hashCode() {
        return (this.f23712a.hashCode() * 31) + this.f23713b.hashCode();
    }

    public String toString() {
        return "MpAbItem(id=" + this.f23712a + ", value=" + this.f23713b + ')';
    }
}
