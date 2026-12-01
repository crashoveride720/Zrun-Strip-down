package com.baidu.navisdk.pronavi.p154ui.lightfeedback;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6218a {

    /* JADX INFO: renamed from: a */
    private final String f28940a;

    /* JADX INFO: renamed from: b */
    private final String f28941b;

    public /* synthetic */ C6218a(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m30347a() {
        return this.f28941b;
    }

    /* JADX INFO: renamed from: b */
    public final String m30348b() {
        return this.f28940a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6218a)) {
            return false;
        }
        C6218a c6218a = (C6218a) obj;
        return C15526s.m79938b(this.f28940a, c6218a.f28940a) && C15526s.m79938b(this.f28941b, c6218a.f28941b);
    }

    public int hashCode() {
        return (this.f28940a.hashCode() * 31) + this.f28941b.hashCode();
    }

    public String toString() {
        return "ButtonModel(text=" + this.f28940a + ", data=" + this.f28941b + ')';
    }

    public C6218a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f28940a = str;
        this.f28941b = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6218a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
