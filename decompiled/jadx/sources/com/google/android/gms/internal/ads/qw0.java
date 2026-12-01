package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import java.util.Map;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class qw0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yw0 f55215a;

    public qw0(yw0 yw0Var) {
        Objects.requireNonNull(yw0Var);
        this.f55215a = yw0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i10 = Integer.parseInt(str);
                yw0 yw0Var = this.f55215a;
                synchronized (yw0Var) {
                    try {
                        if (yw0Var.m58395B1() != i10) {
                            yw0Var.m58396C1(i10);
                            yw0Var.requestLayout();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m908g("Exception occurred while getting webview content height", e10);
            }
        }
    }
}
