package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class sr4 {

    /* JADX INFO: renamed from: a */
    public final Class f56562a;

    /* JADX INFO: renamed from: b */
    public final Class f56563b;

    public /* synthetic */ sr4(Class cls, Class cls2, byte[] bArr) {
        this.f56562a = cls;
        this.f56563b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) obj;
        return sr4Var.f56562a.equals(this.f56562a) && sr4Var.f56563b.equals(this.f56563b);
    }

    public final int hashCode() {
        return Objects.hash(this.f56562a, this.f56563b);
    }

    public final String toString() {
        Class cls = this.f56563b;
        String simpleName = this.f56562a.getSimpleName();
        String simpleName2 = cls.getSimpleName();
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 22 + simpleName2.length());
        sb2.append(simpleName);
        sb2.append(" with primitive type: ");
        sb2.append(simpleName2);
        return sb2.toString();
    }
}
