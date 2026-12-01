package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10000n2 {

    /* JADX INFO: renamed from: a */
    public final C9920j2 f61972a;

    public C10000n2(C9920j2 c9920j2) {
        C9861g2 c9861g2 = C9840f2.f61755b;
        this.f61972a = c9920j2;
    }

    /* JADX INFO: renamed from: a */
    public static C10000n2 m59213a(char c10) {
        return new C10000n2(new C9920j2(new C9798d2(',')));
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ Iterator m59214c(C10000n2 c10000n2, CharSequence charSequence) {
        return new C9940k2(c10000n2, charSequence, c10000n2.f61972a.f61866a);
    }

    /* JADX INFO: renamed from: b */
    public final Iterable m59215b(CharSequence charSequence) {
        return new C9960l2(this, charSequence);
    }
}
