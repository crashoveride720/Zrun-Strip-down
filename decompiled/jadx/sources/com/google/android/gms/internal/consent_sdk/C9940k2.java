package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.k2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9940k2 extends AbstractC9980m2 {
    public C9940k2(C10000n2 c10000n2, CharSequence charSequence, C9861g2 c9861g2) {
        super(c10000n2, charSequence);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9980m2
    /* JADX INFO: renamed from: c */
    public final int mo59169c(int i10) {
        return i10 + 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9980m2
    /* JADX INFO: renamed from: d */
    public final int mo59170d(int i10) {
        CharSequence charSequence = this.f61930c;
        int length = charSequence.length();
        C9901i2.m59117b(i10, length, "index");
        while (i10 < length) {
            if (charSequence.charAt(i10) == ',') {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
