package com.google.android.gms.internal.ads;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public final class up4 extends Number {

    /* JADX INFO: renamed from: a */
    public final String f58040a;

    public up4(String str) {
        this.f58040a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f58040a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof up4) {
            return this.f58040a.equals(((up4) obj).f58040a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f58040a);
    }

    public final int hashCode() {
        return this.f58040a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f58040a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f58040a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f58040a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f58040a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f58040a).longValue();
        }
    }

    public final String toString() {
        return this.f58040a;
    }
}
