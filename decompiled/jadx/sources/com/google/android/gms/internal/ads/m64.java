package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class m64 extends e64 {

    /* JADX INFO: renamed from: a */
    public final Object f52465a;

    public m64(Object obj) {
        this.f52465a = obj;
    }

    @Override // com.google.android.gms.internal.ads.e64
    /* JADX INFO: renamed from: a */
    public final Object mo48573a(Object obj) {
        return this.f52465a;
    }

    @Override // com.google.android.gms.internal.ads.e64
    /* JADX INFO: renamed from: b */
    public final e64 mo48574b(x54 x54Var) {
        Object objApply = x54Var.apply(this.f52465a);
        g64.m49639j(objApply, "the Function passed to Optional.transform() must not return null.");
        return new m64(objApply);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m64) {
            return this.f52465a.equals(((m64) obj).f52465a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f52465a.hashCode() + 1502476572;
    }

    public final String toString() {
        String string = this.f52465a.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}
