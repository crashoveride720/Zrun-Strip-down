package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class q65 extends Number implements Comparable {

    /* JADX INFO: renamed from: a */
    public final String f54850a;

    public q65(String str) {
        this.f54850a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f54850a.compareTo(((q65) obj).f54850a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f54850a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q65) {
            return this.f54850a.equals(((q65) obj).f54850a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f54850a);
    }

    public final int hashCode() {
        return this.f54850a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f54850a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f54850a);
            }
        } catch (NumberFormatException unused2) {
            return y65.m58150a(this.f54850a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f54850a);
        } catch (NumberFormatException unused) {
            return y65.m58150a(this.f54850a).longValue();
        }
    }

    public final String toString() {
        return this.f54850a;
    }
}
