package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class u24 implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w24 f57759a;

    public u24(w24 w24Var) {
        Objects.requireNonNull(w24Var);
        this.f57759a = w24Var;
    }

    public final void onOpActiveChanged(String str, int i10, String str2, boolean z10) {
        w24 w24Var = this.f57759a;
        synchronized (w24Var) {
            try {
                if (z10) {
                    w24Var.m57238f(System.currentTimeMillis());
                    w24Var.m57241i(true);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (w24Var.m57239g() > 0 && jCurrentTimeMillis >= w24Var.m57239g()) {
                        w24Var.m57240h(jCurrentTimeMillis - w24Var.m57239g());
                    }
                    w24Var.m57241i(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
