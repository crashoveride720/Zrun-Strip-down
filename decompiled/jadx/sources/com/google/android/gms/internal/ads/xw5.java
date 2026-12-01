package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class xw5 {

    /* JADX INFO: renamed from: a */
    public final String f59948a;

    /* JADX INFO: renamed from: b */
    public final boolean f59949b;

    /* JADX INFO: renamed from: c */
    public final boolean f59950c;

    public xw5(String str, boolean z10, boolean z11) {
        this.f59948a = str;
        this.f59949b = z10;
        this.f59950c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == xw5.class) {
            xw5 xw5Var = (xw5) obj;
            if (TextUtils.equals(this.f59948a, xw5Var.f59948a) && this.f59949b == xw5Var.f59949b && this.f59950c == xw5Var.f59950c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f59948a.hashCode() + 31) * 31) + (true != this.f59949b ? 1237 : 1231)) * 31) + (true != this.f59950c ? 1237 : 1231);
    }
}
