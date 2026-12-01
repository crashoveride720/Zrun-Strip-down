package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ul3 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final int f58004a;

    public ul3(int i10) {
        this.f58004a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ul3) && this.f58004a == ((ul3) obj).f58004a;
    }

    public final int hashCode() {
        return this.f58004a;
    }

    public final String toString() {
        int i10 = this.f58004a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 19);
        sb2.append("Mp4AlternateGroup: ");
        sb2.append(i10);
        return sb2.toString();
    }
}
