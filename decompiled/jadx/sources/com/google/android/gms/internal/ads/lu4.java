package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class lu4 extends ou4 {

    /* JADX INFO: renamed from: a */
    public final mu4 f52236a;

    /* JADX INFO: renamed from: b */
    public final c65 f52237b;

    public lu4(mu4 mu4Var, c65 c65Var) {
        this.f52236a = mu4Var;
        this.f52237b = c65Var;
    }

    /* JADX INFO: renamed from: c */
    public static lu4 m52471c(mu4 mu4Var, c65 c65Var) throws GeneralSecurityException {
        if (mu4Var.m53148c() == c65Var.m47661d()) {
            return new lu4(mu4Var, c65Var);
        }
        C3558d.m15416a("Key size mismatch");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f52236a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final c65 m52472d() {
        return this.f52237b;
    }
}
