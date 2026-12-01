package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9554v7 implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final long f58365a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9629x7 f58366b;

    public C9554v7(C9629x7 c9629x7, long j10) {
        Objects.requireNonNull(c9629x7);
        this.f58366b = c9629x7;
        this.f58365a = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C9629x7 c9629x7 = this.f58366b;
        C8846c7 c8846c7M46063g = c9629x7.m57745b()[0].m46063g(j10);
        for (int i10 = 1; i10 < c9629x7.m57745b().length; i10++) {
            C8846c7 c8846c7M46063g2 = c9629x7.m57745b()[i10].m46063g(j10);
            if (c8846c7M46063g2.f45161a.f47381b < c8846c7M46063g.f45161a.f47381b) {
                c8846c7M46063g = c8846c7M46063g2;
            }
        }
        return c8846c7M46063g;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f58365a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
