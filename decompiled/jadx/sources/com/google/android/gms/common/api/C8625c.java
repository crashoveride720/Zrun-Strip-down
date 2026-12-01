package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import p516oe.C16777b;
import p743y0.C20363a;

/* JADX INFO: renamed from: com.google.android.gms.common.api.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8625c extends Exception {

    /* JADX INFO: renamed from: a */
    public final C20363a<C16777b<?>, ConnectionResult> f42209a;

    public C8625c(C20363a<C16777b<?>, ConnectionResult> c20363a) {
        this.f42209a = c20363a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (C16777b<?> c16777b : this.f42209a.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) C8690k.m45797i(this.f42209a.get(c16777b));
            z10 &= !connectionResult.isSuccess();
            String strM84005b = c16777b.m84005b();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM84005b).length() + 2 + strValueOf.length());
            sb2.append(strM84005b);
            sb2.append(": ");
            sb2.append(strValueOf);
            arrayList.add(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        if (z10) {
            sb3.append("None of the queried APIs are available. ");
        } else {
            sb3.append("Some of the queried APIs are unavailable. ");
        }
        sb3.append(TextUtils.join("; ", arrayList));
        return sb3.toString();
    }
}
