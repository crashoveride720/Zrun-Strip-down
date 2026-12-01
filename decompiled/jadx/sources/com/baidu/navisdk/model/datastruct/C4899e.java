package com.baidu.navisdk.model.datastruct;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4899e {

    /* JADX INFO: renamed from: a */
    private final String f23325a;

    /* JADX INFO: renamed from: b */
    private final float f23326b;

    /* JADX INFO: renamed from: c */
    private final float f23327c;

    public C4899e(String str, float f10, float f11) {
        str.getClass();
        this.f23325a = str;
        this.f23326b = f10;
        this.f23327c = f11;
    }

    /* JADX INFO: renamed from: a */
    public final float m22354a() {
        return this.f23327c;
    }

    /* JADX INFO: renamed from: b */
    public final float m22355b() {
        return this.f23326b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4899e)) {
            return false;
        }
        C4899e c4899e = (C4899e) obj;
        return C15526s.m79938b(this.f23325a, c4899e.f23325a) && C15526s.m79938b(Float.valueOf(this.f23326b), Float.valueOf(c4899e.f23326b)) && C15526s.m79938b(Float.valueOf(this.f23327c), Float.valueOf(c4899e.f23327c));
    }

    public int hashCode() {
        return (((this.f23325a.hashCode() * 31) + Float.hashCode(this.f23326b)) * 31) + Float.hashCode(this.f23327c);
    }

    public String toString() {
        return "BNWidgetZoomFactor(groupTag=" + this.f23325a + ", portZoomFactor=" + this.f23326b + ", landZoomFactor=" + this.f23327c + ')';
    }
}
