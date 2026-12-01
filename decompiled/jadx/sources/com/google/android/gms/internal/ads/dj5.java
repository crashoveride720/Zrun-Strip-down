package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class dj5 {

    /* JADX INFO: renamed from: a */
    public final String f45996a;

    /* JADX INFO: renamed from: b */
    public final lv5 f45997b;

    /* JADX INFO: renamed from: c */
    public final lv5 f45998c;

    /* JADX INFO: renamed from: d */
    public final int f45999d;

    /* JADX INFO: renamed from: e */
    public final int f46000e;

    public dj5(String str, lv5 lv5Var, lv5 lv5Var2, int i10, int i11) {
        boolean z10;
        if (i10 != 0) {
            z10 = false;
            if (i11 == 0) {
                i11 = 0;
                z10 = true;
            }
        } else {
            z10 = true;
        }
        g64.m49630a(z10);
        g64.m49630a(true ^ TextUtils.isEmpty(str));
        this.f45996a = str;
        this.f45997b = lv5Var;
        lv5Var2.getClass();
        this.f45998c = lv5Var2;
        this.f45999d = i10;
        this.f46000e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dj5.class == obj.getClass()) {
            dj5 dj5Var = (dj5) obj;
            if (this.f45999d == dj5Var.f45999d && this.f46000e == dj5Var.f46000e && this.f45996a.equals(dj5Var.f45996a) && this.f45997b.equals(dj5Var.f45997b) && this.f45998c.equals(dj5Var.f45998c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f45999d + 527) * 31) + this.f46000e) * 31) + this.f45996a.hashCode()) * 31) + this.f45997b.hashCode()) * 31) + this.f45998c.hashCode();
    }
}
