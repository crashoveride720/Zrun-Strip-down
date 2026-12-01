package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jm0 extends lm0 {

    /* JADX INFO: renamed from: a */
    public final String f50896a;

    /* JADX INFO: renamed from: b */
    public final int f50897b;

    public jm0(String str, int i10) {
        this.f50896a = str;
        this.f50897b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jm0)) {
            return false;
        }
        jm0 jm0Var = (jm0) obj;
        if (Objects.equals(this.f50896a, jm0Var.f50896a)) {
            if (Integer.valueOf(this.f50897b).equals(Integer.valueOf(jm0Var.f50897b))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.mm0
    /* JADX INFO: renamed from: k */
    public final String mo51404k() {
        return this.f50896a;
    }

    @Override // com.google.android.gms.internal.ads.mm0
    /* JADX INFO: renamed from: p */
    public final int mo51405p() {
        return this.f50897b;
    }
}
