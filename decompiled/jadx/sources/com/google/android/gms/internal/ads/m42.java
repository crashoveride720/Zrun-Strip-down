package com.google.android.gms.internal.ads;

import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class m42 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ x42 f52421a;

    public m42(x42 x42Var) {
        Objects.requireNonNull(x42Var);
        this.f52421a = x42Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        synchronized (this) {
            x42 x42Var = this.f52421a;
            x42Var.m57712n(true);
            x42Var.m57711m("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (C19070s.m92449o().mo89627a() - x42Var.m57713o()));
            x42Var.m57714p().m54792d(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            x42 x42Var = this.f52421a;
            x42Var.m57712n(true);
            x42Var.m57711m("com.google.android.gms.ads.MobileAds", true, "", (int) (C19070s.m92449o().mo89627a() - x42Var.m57713o()));
            x42Var.m57715q().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.l42
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f51823a.f52421a.m57710l(str);
                }
            });
        }
    }
}
