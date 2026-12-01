package com.baidu.navisdk.ugc.utils;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6616g {

    /* JADX INFO: renamed from: a */
    private final String f31299a;

    /* JADX INFO: renamed from: b */
    private final String f31300b;

    /* JADX INFO: renamed from: c */
    private final String f31301c;

    public C6616g(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f31299a = str;
        this.f31300b = str2;
        this.f31301c = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m33269a() {
        return this.f31299a;
    }

    /* JADX INFO: renamed from: b */
    public final String m33270b() {
        return this.f31301c;
    }

    /* JADX INFO: renamed from: c */
    public final String m33271c() {
        return this.f31300b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6616g)) {
            return false;
        }
        C6616g c6616g = (C6616g) obj;
        return C15526s.m79938b(this.f31299a, c6616g.f31299a) && C15526s.m79938b(this.f31300b, c6616g.f31300b) && C15526s.m79938b(this.f31301c, c6616g.f31301c);
    }

    public int hashCode() {
        return (((this.f31299a.hashCode() * 31) + this.f31300b.hashCode()) * 31) + this.f31301c.hashCode();
    }

    public String toString() {
        return "UgcInquiryEvent(id=" + this.f31299a + ", type=" + this.f31300b + ", subType=" + this.f31301c + ')';
    }
}
