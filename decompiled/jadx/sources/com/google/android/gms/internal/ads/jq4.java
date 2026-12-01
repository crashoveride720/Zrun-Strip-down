package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class jq4 {

    /* JADX INFO: renamed from: a */
    public HashMap f50940a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final kq4 m51463a() {
        if (this.f50940a == null) {
            C18248r0.m88772a("cannot call build() twice");
            return null;
        }
        kq4 kq4Var = new kq4(Collections.unmodifiableMap(this.f50940a), null);
        this.f50940a = null;
        return kq4Var;
    }
}
