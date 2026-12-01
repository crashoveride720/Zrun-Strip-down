package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2783i {

    /* JADX INFO: renamed from: a */
    public final String f13385a;

    /* JADX INFO: renamed from: b */
    public final String f13386b;

    /* JADX INFO: renamed from: c */
    public final boolean f13387c;

    public C2783i(String str, String str2, boolean z10) {
        str.getClass();
        str2.getClass();
        this.f13385a = str;
        this.f13386b = str2;
        this.f13387c = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12260a() {
        return this.f13387c;
    }

    /* JADX INFO: renamed from: b */
    public final String m12261b() {
        return this.f13385a;
    }

    /* JADX INFO: renamed from: c */
    public final String m12262c() {
        return this.f13386b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2783i)) {
            return false;
        }
        C2783i c2783i = (C2783i) obj;
        return C15526s.m79938b(this.f13385a, c2783i.f13385a) && C15526s.m79938b(this.f13386b, c2783i.f13386b) && this.f13387c == c2783i.f13387c;
    }

    public int hashCode() {
        return (((this.f13385a.hashCode() * 31) + this.f13386b.hashCode()) * 31) + Boolean.hashCode(this.f13387c);
    }

    public String toString() {
        return "ContactProfileRow(nickName=" + this.f13385a + ", remark=" + this.f13386b + ", hasRemark=" + this.f13387c + ")";
    }
}
